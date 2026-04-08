package account.user

import account.user.role.Role
import org.springframework.data.jpa.repository.JpaRepository

interface UserRepository: JpaRepository<User, Long> {

    fun existsByEmail(email: String): Boolean

    fun findByEmail(email: String): User?

    fun findByEmailIgnoreCase(email: String): User?

    fun deleteByEmailIgnoreCase(email: String): Long
}