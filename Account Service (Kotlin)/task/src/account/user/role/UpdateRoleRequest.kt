package account.user.role

import account.annotation.AcmeEmail
import com.fasterxml.jackson.annotation.JsonProperty
import jakarta.validation.constraints.NotBlank


data class UpdateRoleRequest(

    @field:AcmeEmail
    val user: String,

    @field:NotBlank
    val role: String,

    @field:JsonProperty("operation")
    val operationRole: OperationRole
)

enum class OperationRole {
    GRANT,
    REMOVE
}