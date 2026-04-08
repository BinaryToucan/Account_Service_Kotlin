package account.handler

import account.exception.AppException
import account.exception.ExceptionResponse
import account.exception.UserExistException
import jakarta.servlet.http.HttpServletRequest
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.http.converter.HttpMessageNotReadableException
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

@RestControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(AppException::class)
    fun handleAppException(
        ex: AppException,
        request: HttpServletRequest
    ): ResponseEntity<ExceptionResponse> {

        val body = ExceptionResponse(
            timestamp = LocalDateTime.now().format(DateTimeFormatter.ISO_DATE_TIME),
            status = ex.errorCode.status.value(),
            error = ex.errorCode.status.reasonPhrase,
            message = ex.errorCode.message,
            path = request.requestURI
        )

        return ResponseEntity.status(ex.errorCode.status).body(body)
    }

    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun handleValidationException(
        ex: MethodArgumentNotValidException,
        request: HttpServletRequest
    ): ResponseEntity<ExceptionResponse> {

        val errorMessage = ex.bindingResult.fieldErrors
            .joinToString(", ") {
                when(it.code) {
                    "NotBlank" -> "Empty ${it.field} field!"
                    else -> it.defaultMessage
                }.toString()
            }

        val body = ExceptionResponse(
            timestamp = LocalDateTime.now().format(DateTimeFormatter.ISO_DATE_TIME),
            status = HttpStatus.BAD_REQUEST.value(),
            error = "Bad Request",
            message = errorMessage,
            path = request.requestURI
        )

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body)
    }

    @ExceptionHandler(HttpMessageNotReadableException::class)
    fun handleMissingField(
        ex: HttpMessageNotReadableException,
        request: HttpServletRequest
    ): ResponseEntity<ExceptionResponse> {

        //println(ex.mostSpecificCause)

        val body = ExceptionResponse(
            timestamp = LocalDateTime.now().format(DateTimeFormatter.ISO_DATE_TIME),
            status = HttpStatus.BAD_REQUEST.value(),
            error = "Bad Request",
            message = "Request body is invalid or missing required fields",
            path = request.requestURI
        )

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body)
    }

    @ExceptionHandler(IllegalStateException::class)
    fun handleIllegalState(
        ex: IllegalStateException,
        request: HttpServletRequest
    ): ResponseEntity<ExceptionResponse> {

        val errorMessage = ex.message ?: "IllegalState"

        val body = ExceptionResponse(
            timestamp = LocalDateTime.now().format(DateTimeFormatter.ISO_DATE_TIME),
            status = HttpStatus.BAD_REQUEST.value(),
            error = "Bad Request",
            message = errorMessage,
            path = request.requestURI
        )

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body)
    }

}