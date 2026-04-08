package account.helpers.extensions

import account.exception.InvalidEmailException

/**
 * Валидация почты
 */
fun String?.requireValidEmail(): String =
    this?.trim()?.lowercase()
        ?: throw InvalidEmailException()