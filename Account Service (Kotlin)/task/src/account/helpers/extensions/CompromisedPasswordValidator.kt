package account.helpers.extensions

import account.annotation.NotCompromisedPassword
import jakarta.validation.ConstraintValidator
import jakarta.validation.ConstraintValidatorContext

class CompromisedPasswordValidator: ConstraintValidator<NotCompromisedPassword, String> {

    /**
     * Список паролей, которые были скомпрометированы
     */
    private val blacklist = setOf(
        "PasswordForJanuary", "PasswordForFebruary", "PasswordForMarch", "PasswordForApril",
        "PasswordForMay", "PasswordForJune", "PasswordForJuly", "PasswordForAugust",
        "PasswordForSeptember", "PasswordForOctober", "PasswordForNovember", "PasswordForDecember"
    )

    override fun isValid(password: String?, context: ConstraintValidatorContext?): Boolean {
        if (password.isNullOrEmpty()) return true // При отсутствии пароля должна падать другая ошибка
        return !blacklist.contains(password)
    }
}