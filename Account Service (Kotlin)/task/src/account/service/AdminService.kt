package account.service

import account.exception.AdminCombinedException
import account.exception.AdminLockException
import account.exception.AdminRemoveException
import account.exception.LastRoleRemoveException
import account.exception.MissingRoleException
import account.exception.UserNotFoundException
import account.helpers.extensions.requireValidEmail
import account.securityEvent.SecurityEventType
import account.user.UserDTO
import account.user.admin.AccessRequest
import account.user.admin.AccessResponse
import account.user.admin.OperationAccess
import account.exception.RoleNotFoundException
import account.user.role.OperationRole
import account.user.role.RoleName
import account.user.toDto
import org.springframework.stereotype.Service

@Service
class AdminService(
    private val userService: UserService,
    private val roleService: RoleService,
    private val securityEventService: SecurityEventService
) {

    /**
     * Изменение ролей юзера в зависимости от типа операции
     */
    fun updateRole(operationRole: OperationRole, email:
        String, roleName: String, adminEmail: String): UserDTO {

        val user = when(operationRole){
            OperationRole.GRANT -> addRole(email, roleName, adminEmail)
            OperationRole.REMOVE -> removeRole(email, roleName, adminEmail)
        }

        return user
    }

    /**
     * Добавляем роль юзеру
     */
    fun addRole(email: String, roleName: String, adminEmail: String): UserDTO {

        val validEmail = email.requireValidEmail()

        val user = userService.findByEmail(validEmail)
            ?: throw UserNotFoundException()

        val role = roleService.findByName(roleName)
            ?: throw RoleNotFoundException()

        if((role.name == RoleName.ADMINISTRATOR.name && user.roles.any { role -> role.name in arrayOf(RoleName.ACCOUNTANT.name, RoleName.USER.name, RoleName.AUDITOR.name) })
            || (role.name in arrayOf(RoleName.ACCOUNTANT.name, RoleName.USER.name, RoleName.AUDITOR.name) && user.roles.any { role -> role.name == RoleName.ADMINISTRATOR.name })) {
            throw AdminCombinedException()
        }

        user.roles.add(role)

        userService.save(user)

        securityEventService.log(
            action = SecurityEventType.GRANT_ROLE,
            subject = adminEmail, // или admin, если создаёт админ
            objectValue = "Grant role ${role.name} to ${user.email}",
            path = "/api/admin/user/role"
        )

        return user.toDto()
    }

    /**
     * Удаляем роль у юзера
     */
    fun removeRole(email: String, roleName: String, adminEmail: String): UserDTO {

        val validEmail = email.requireValidEmail()

        val user = userService.findByEmail(validEmail)
            ?: throw UserNotFoundException()

        val role = roleService.findByName(roleName)
            ?: throw RoleNotFoundException()

        if(role.name == RoleName.ADMINISTRATOR.name){
            throw AdminRemoveException()
        }

        // Если нет роли для удаления
        if(!user.roles.any{roleUser -> roleUser.name == role.name }){
            throw MissingRoleException()
        }

        if(user.roles.count() == 1){
            throw LastRoleRemoveException()
        }

        user.roles.remove(role)

        userService.save(user)

        securityEventService.log(
            action = SecurityEventType.REMOVE_ROLE,
            subject = adminEmail, // или admin, если создаёт админ
            objectValue = "Remove role ${role.name} from ${user.email}",
            path = "/api/admin/user/role"
        )

        return user.toDto()
    }

    /**
     * Удаление юзера
     */
    fun deleteUser(email: String?, adminEmail: String){
        val validateEmail = email.requireValidEmail()

        val user = userService.findByEmail(validateEmail)
            ?: throw UserNotFoundException()

        if (user.roles.any{ it.name == RoleName.ADMINISTRATOR.name }) {
            throw AdminRemoveException()
        }

        securityEventService.log(
            action = SecurityEventType.DELETE_USER,
            subject = adminEmail, // или admin, если создаёт админ
            objectValue = user.email,
            path = "/api/admin/user"
        )

        userService.delete(user)
    }

    /**
     * Изменение доступа юзера
     */
    fun accessUser(accessRequest: AccessRequest, adminEmail: String): AccessResponse {

        val validEmail = accessRequest.user.requireValidEmail()

        val user = userService.findByEmail(validEmail)
            ?: throw UserNotFoundException()

        if(user.roles.any{ it.name == RoleName.ADMINISTRATOR.name }) throw AdminLockException()

        when(accessRequest.operation){
            OperationAccess.LOCK -> {
                user.accountNonLocked = false

                securityEventService.log(
                    action = SecurityEventType.LOCK_USER,
                    subject = user.email,
                    objectValue = "Lock user ${user.email}",
                    path = "/api/admin/user/access"
                )

                return AccessResponse(
                    "User ${user.email} locked!"
                )

            }
            OperationAccess.UNLOCK -> {
                user.accountNonLocked = true
                user.failedAttempts = 0

                securityEventService.log(
                    action = SecurityEventType.UNLOCK_USER,
                    subject = adminEmail,
                    objectValue = "Unlock user ${user.email}",
                    path = "/api/admin/user/access"
                )

                return AccessResponse(
                    "User ${user.email} unlocked!"
                )
            }
            else -> throw IllegalStateException("Unknown operation")
        }
    }
}