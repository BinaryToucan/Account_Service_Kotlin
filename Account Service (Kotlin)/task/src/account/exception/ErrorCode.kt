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
    USER_LOCKED("User account is locked", HttpStatus.FORBIDDEN),
    UNAUTHORIZED("Unauthorized", HttpStatus.UNAUTHORIZED),
    SAME_PASSWORD("The passwords must be different!", HttpStatus.BAD_REQUEST),

    // -------------------- USER EXCEPTION -------------------- //
    USER_NOT_FOUND("User not found!", HttpStatus.NOT_FOUND),
    USER_EXIST("User exist!", HttpStatus.BAD_REQUEST),
    INVALID_EMAIL("Invalid email", HttpStatus.BAD_REQUEST),

    // -------------------- ROLE EXCEPTION -------------------- //
    ROLE_NOT_FOUND("Role not found!", HttpStatus.NOT_FOUND),

    // -------------------- EMPL AND PAYMENT EXCEPTION -------------------- //
    EMPL_NOT_FOUND("Employee not found", HttpStatus.NOT_FOUND),
    PAYMENT_EXIST("Payment for this employee and period already exists", HttpStatus.BAD_REQUEST),
}
