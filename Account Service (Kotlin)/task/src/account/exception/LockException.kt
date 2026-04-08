package account.exception

/** Юзер заблокирован для запросов */
class UserLockedException : AppException(ErrorCode.USER_LOCKED)

/** Администратор не может быть заблокирован */
class AdminLockException: AppException(ErrorCode.ADMIN_CANT_LOCKED)