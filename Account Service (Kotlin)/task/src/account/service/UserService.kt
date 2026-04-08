package account.service

import account.user.User
import account.user.UserDTO
import account.user.UserRepository
import account.user.toDto
import org.springframework.stereotype.Service

@Service
class UserService(
    private val userRepository: UserRepository
) {

    fun findByEmail(email: String): User? =
        userRepository.findByEmail(email)

    fun findByEmailIgnoreCase(email: String): User? =
        userRepository.findByEmailIgnoreCase(email)

    fun save(user: User): User =
        userRepository.save(user)

    fun findAllToDto(): List<UserDTO> =
        userRepository.findAll().map { user -> user.toDto() }

    fun existsByEmail(email: String): Boolean =
        userRepository.existsByEmail(email)

    fun count(): Long = userRepository.count()

    fun delete(user: User) = userRepository.delete(user)
}