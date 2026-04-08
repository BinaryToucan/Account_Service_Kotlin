package account.auth.password

/**
 * Ответ на изменение пароля
 */
data class ChangePasswordResponse(
    val email: String,
    val status: String = ""
)