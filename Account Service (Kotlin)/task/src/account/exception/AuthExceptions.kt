package account.exception

/** Ошибка авторизации */
class UnauthorizedException : AppException(ErrorCode.UNAUTHORIZED)

/** Старый и новый пароли одинаковые */
class SamePasswordException: AppException(ErrorCode.SAME_PASSWORD)


