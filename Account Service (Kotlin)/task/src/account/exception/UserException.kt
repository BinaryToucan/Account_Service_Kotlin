package account.exception

/**
 * Исключение при создании уже существующего юзера
 */
class UserExistException: AppException(ErrorCode.USER_EXIST)

/**
 * Исключение, если юзер не найден
 */
class UserNotFoundException() : AppException(ErrorCode.USER_NOT_FOUND)

/**
 * Пустая почта
 */
class InvalidEmailException: AppException(ErrorCode.INVALID_EMAIL)
