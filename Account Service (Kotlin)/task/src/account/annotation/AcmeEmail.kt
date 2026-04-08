package account.annotation

import jakarta.validation.Constraint
import jakarta.validation.Payload
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Pattern
import kotlin.reflect.KClass

/**
 * Аннотация для проверки корректности почты
 */
@MustBeDocumented
@Constraint(validatedBy = [])
@Target(AnnotationTarget.FIELD, AnnotationTarget.VALUE_PARAMETER)
@Retention(AnnotationRetention.RUNTIME)
@NotBlank
@Pattern(
    regexp = "^[A-Za-z0-9._%+-]+@acme.com$",
    message = "Invalid email format"
)
annotation class AcmeEmail(
    val message: String = "Invalid email",

    val groups: Array<KClass<*>> = [],

    val payload: Array<KClass<out Payload>> = []
)
