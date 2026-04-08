package account.exception

/** Ошибка авторизации */
class UnauthorizedException : AppException(ErrorCode.UNAUTHORIZED)

/** Юзер заблокирован для запросов */
class UserLockedException : AppException(ErrorCode.USER_LOCKED)

/**
 * Старый и новый пароли одинаковые
 */
class SamePasswordException: AppException(ErrorCode.SAME_PASSWORD)

