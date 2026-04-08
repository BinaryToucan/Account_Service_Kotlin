package account.auth.password

import account.annotation.NotCompromisedPassword
import com.fasterxml.jackson.annotation.JsonProperty
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size


/**
 * Запрос на новый пароль
 */
data class ChangePasswordRequest(

    @field:NotBlank(message = "Please enter your password")
    @field:Size(min = 12, message = "Password length must be 12 chars minimum!")
    @field:JsonProperty("new_password")
    @field:NotCompromisedPassword
    val newPassword: String
)