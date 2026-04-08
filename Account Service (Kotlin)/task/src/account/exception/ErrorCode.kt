package account.exception

import org.springframework.http.HttpStatus

/**
 * Связка сообщения ошибки и статуса ответа
 */
enum class ErrorCode(
    val message: String,
    val status: HttpStatus
) {
    // -------------------- AUTH EXCEPTION -------------------- //
    UNAUTHORIZED("Unauthorized", HttpStatus.UNAUTHORIZED),
    SAME_PASSWORD("The passwords must be different!", HttpStatus.BAD_REQUEST),

    // -------------------- LOCK EXCEPTION -------------------- //
    USER_LOCKED("User account is locked", HttpStatus.FORBIDDEN),
    ADMIN_CANT_LOCKED("Can't lock the ADMINISTRATOR!", HttpStatus.NOT_FOUND),

    // -------------------- USER EXCEPTION -------------------- //
    USER_NOT_FOUND("User not found!", HttpStatus.NOT_FOUND),
    USER_EXIST("User exist!", HttpStatus.BAD_REQUEST),
    INVALID_EMAIL("Invalid email", HttpStatus.BAD_REQUEST),

    // -------------------- ROLE EXCEPTION -------------------- //
    ROLE_NOT_FOUND("Role not found!", HttpStatus.NOT_FOUND),
    ADMIN_COMBINED("The user cannot combine administrative and business roles!", HttpStatus.BAD_REQUEST),
    ADMIN_CANT_REMOVE("Can't remove ADMINISTRATOR role!", HttpStatus.BAD_REQUEST),
    MISSING_ROLE("The user does not have a role!", HttpStatus.BAD_REQUEST),
    LAST_ROLE_REMOVE("The user must have at least one role!", HttpStatus.BAD_REQUEST),

    // -------------------- EMPL AND PAYMENT EXCEPTION -------------------- //
    EMPL_NOT_FOUND("Employee not found", HttpStatus.NOT_FOUND),
    PAYMENT_EXIST("Payment for this employee and period already exists", HttpStatus.BAD_REQUEST),
}
