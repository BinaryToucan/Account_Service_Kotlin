package account.exception

/**
 * Роль не найдена
 */
class RoleNotFoundException() :
    AppException(ErrorCode.ROLE_NOT_FOUND)

class AdminCombinedException() :
    AppException(ErrorCode.ADMIN_COMBINED)

class AdminRemoveException() :
    AppException(ErrorCode.ADMIN_CANT_REMOVE)

class MissingRoleException() :
    AppException(ErrorCode.MISSING_ROLE)

class LastRoleRemoveException() :
    AppException(ErrorCode.LAST_ROLE_REMOVE)