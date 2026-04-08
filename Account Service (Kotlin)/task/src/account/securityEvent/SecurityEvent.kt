package account.securityEvent

import com.fasterxml.jackson.annotation.JsonProperty
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.Id
import java.time.LocalDateTime

@Entity
class SecurityEvent(
    @Id @GeneratedValue
    val id: Long = 0,

    val date: LocalDateTime = LocalDateTime.now(),

    val action: String,

    val subject: String,

    @field:JsonProperty("object")
    val objectAction: String,

    val path: String
)


enum class SecurityEventType {
    CREATE_USER,
    CHANGE_PASSWORD,
    ACCESS_DENIED,
    LOGIN_FAILED,
    GRANT_ROLE,
    REMOVE_ROLE,
    LOCK_USER,
    UNLOCK_USER,
    DELETE_USER,
    BRUTE_FORCE
}
