package account.service

import account.auth.SignupRequest
import account.auth.password.ChangePasswordRequest
import account.exception.SamePasswordException
import account.exception.UserExistException
import account.exception.UserNotFoundException
import account.service.SecurityEventService
import account.securityEvent.SecurityEventType
import account.user.User
import account.user.UserDTO
import account.service.UserService
import account.user.role.Role
import account.user.role.RoleName
import account.service.RoleService
import account.user.toDto
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service

@Service
class AuthService(
    private val userService: UserService,
    private val passwordEncoder: PasswordEncoder,
    private val securityEventService: SecurityEventService,
    private val roleService: RoleService,
) {

    fun changePassword(username: String, request: ChangePasswordRequest) {
        val user = userService.findByEmail(username)
            ?: throw UserNotFoundException()

        val oldPassword = user.password
        val newPassword = request.newPassword

        if(passwordEncoder.matches(newPassword, oldPassword)){
            throw SamePasswordException()
        }

        // Хеширование и сохранение
        user.password = passwordEncoder.encode(newPassword)
        userService.save(user)

        securityEventService.log(
            action = SecurityEventType.CHANGE_PASSWORD,
            subject = user.email,
            objectValue = user.email,
            path = "/api/auth/changepass"
        )
    }

    fun registerUser(request: SignupRequest): UserDTO {
        if(userService.existsByEmail(request.lowercaseEmail)){
            throw UserExistException()
        }

        val roles: Set<Role> = if (userService.count() == 0L) {
            // Если БД пуста — первый пользователь становится админом
            setOf(roleService.findByName(RoleName.ADMINISTRATOR.name)!!)
        } else {
            setOf(roleService.findByName(RoleName.USER.name)!!)
        }

        val user = User(
            name = request.name,
            lastname = request.lastname,
            email = request.lowercaseEmail,
            password = passwordEncoder.encode(request.password),
            roles = roles as MutableSet<Role>
        )

        val saveUser = userService.save(user)

        securityEventService.log(
            action = SecurityEventType.CREATE_USER,
            subject = "Anonymous", // или admin, если создаёт админ
            objectValue = user.email,
            path = "/api/auth/signup"
        )

        return saveUser.toDto();
    }
}