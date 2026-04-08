package account.config.point

import account.service.SecurityEventService
import account.securityEvent.SecurityEventType
import account.service.UserService
import account.exception.ExceptionResponse
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.springframework.security.core.AuthenticationException
import org.springframework.security.web.AuthenticationEntryPoint
import org.springframework.stereotype.Component
import java.time.LocalDateTime
import java.util.Base64

@Component
class CustomAuthFailurePoint(
    private val securityEventService: SecurityEventService,
    private val userService: UserService
) : AuthenticationEntryPoint {

    private val unknownUser = "Unknown"

    override fun commence(
        request: HttpServletRequest,
        response: HttpServletResponse,
        authException: AuthenticationException?
    ) {

        val header = request.getHeader("Authorization")
        val username = extractUsername(header) ?: unknownUser

        val path = request.getAttribute("jakarta.servlet.error.request_uri") as String?
            ?: request.requestURI

        val user = userService.findByEmail(username)

        if (user != null && !user.accountNonLocked) {
            // отдельная логика для заблокированного пользователя
            response.status = HttpServletResponse.SC_UNAUTHORIZED
            response.contentType = "application/json"
            val exceptionResponse = ExceptionResponse(
                timestamp = LocalDateTime.now().toString(),
                status = 401,
                error = "Unauthorized",
                message = "User account is locked",
                path = path
            )
            val objectMapper = com.fasterxml.jackson.databind.ObjectMapper()
            response.writer.write(objectMapper.writeValueAsString(exceptionResponse))
            return
        }

        if(username != unknownUser) {
            securityEventService.log(
                action = SecurityEventType.LOGIN_FAILED,
                subject = username,
                objectValue = path,
                path = path
            )
        }

        if (user != null) {

            user.failedAttempts++

            if(user.failedAttempts > 5 && user.accountNonLocked){
                user.accountNonLocked = false

                securityEventService.log(
                    action = SecurityEventType.BRUTE_FORCE,
                    subject = username,
                    objectValue = path,
                    path = path
                )

                securityEventService.log(
                    action = SecurityEventType.LOCK_USER,
                    subject = user.email,
                    objectValue = "Lock user ${user.email}",
                    path = "/api/admin/user/access"
                )
            }
            userService.save(user)

        }

        response.status = HttpServletResponse.SC_UNAUTHORIZED
        response.contentType = "application/json"
        val exceptionResponse = ExceptionResponse(
            timestamp = LocalDateTime.now().toString(),
            status = 401,
            error = "Unauthorized",
            message = "Unauthorized!",
            path = request.requestURI
        )
        val objectMapper = com.fasterxml.jackson.databind.ObjectMapper()
        response.writer.write(objectMapper.writeValueAsString(exceptionResponse))
    }

    /**
     * Вытаскиваем почту юзера из заголовка (авторизация через basic)
     */
    private fun extractUsername(header: String?): String? {
        if (header == null || !header.startsWith("Basic ")) return null

        val base64Credentials = header.substringAfter("Basic ").trim()
        val decoded = String(Base64.getDecoder().decode(base64Credentials))

        return decoded.substringBefore(":")
    }

    private fun sendError(
        response: HttpServletResponse,
        status: Int,
        message: String,
        path: String
    ) {
        response.status = status
        response.contentType = "application/json"

        val errorResponse = ExceptionResponse(
            timestamp = LocalDateTime.now().toString(),
            status = status,
            error = "Unauthorized",
            message = message,
            path = path
        )

        val objectMapper = com.fasterxml.jackson.databind.ObjectMapper()
        response.writer.write(objectMapper.writeValueAsString(errorResponse))
    }

}