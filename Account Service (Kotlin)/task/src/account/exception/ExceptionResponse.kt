package account.exception

/**
 * Общий ответ запросов при возникновении исключения
 */
data class ExceptionResponse(
    val timestamp: String,
    val status: Int,
    val error: String,
    val message: String,
    val path: String
)