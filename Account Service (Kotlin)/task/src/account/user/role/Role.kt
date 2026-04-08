package account.user.role

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table

@Entity
@Table(name = "roles")
data class Role (

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(unique = true, nullable = false)
    val name: String,
)

enum class RoleName {
    ADMINISTRATOR,
    USER,
    ACCOUNTANT,
    AUDITOR
}

enum class RoleGroup {
    ADMINISTRATOR,
    BUSINESS,
    SECURITY
}
