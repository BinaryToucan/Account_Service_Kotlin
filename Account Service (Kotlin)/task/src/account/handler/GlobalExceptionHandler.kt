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
}