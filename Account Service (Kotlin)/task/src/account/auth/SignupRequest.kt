package account.auth

import account.annotation.AcmeEmail
import account.annotation.NotCompromisedPassword
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Pattern

data class SignupRequest(
    @field:NotBlank
    val name: String,

    @field:NotBlank
    val lastname: String,

    @field:AcmeEmail
    val email: String,

    @field:NotBlank
    @field:NotCompromisedPassword
    val password: String
){
    val lowercaseEmail = email.lowercase()
}
