package account.exception

/**
 * Роль не найдена
 */
class RoleNotFoundException() :
    AppException(ErrorCode.ROLE_NOT_FOUND)