package account.user.admin

import account.annotation.AcmeEmail

/**
 * Доступные операции
 */
enum class OperationAccess {
    LOCK,
    UNLOCK
}

/**
 * Запрос на обновление ролей юзера
 */
data class AccessRequest(

    @field:AcmeEmail
    val user: String,

    val operation: OperationAccess
)

/**
 * Ответ на изменение ролей
 */
data class AccessResponse(val status: String)