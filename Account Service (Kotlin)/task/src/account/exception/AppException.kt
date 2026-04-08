package account.exception

/**
 * Общий класс для исключений
 */
open class AppException(
    val errorCode: ErrorCode
) : RuntimeException(errorCode.message)