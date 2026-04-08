package account.user.admin

/**
 * Общий ответ на административные запросы
 */
data class AdminResponse (
    val user: String,
    val status: String
)
