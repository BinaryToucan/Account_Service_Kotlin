package account.annotation

import account.helpers.extensions.CompromisedPasswordValidator
import jakarta.validation.Constraint
import jakarta.validation.Payload
import kotlin.reflect.KClass

@Target(AnnotationTarget.FIELD, AnnotationTarget.PROPERTY_GETTER)
@Retention(AnnotationRetention.RUNTIME)
@Constraint(validatedBy = [CompromisedPasswordValidator::class])
annotation class NotCompromisedPassword(
    val message: String = "The password is in the hacker's database!",
    val groups: Array<KClass<*>> = [],
    val payload: Array<KClass<out Payload>> = []
)