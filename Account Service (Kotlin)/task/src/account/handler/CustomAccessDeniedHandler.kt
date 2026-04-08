package account.handler

import account.service.SecurityEventService
import account.securityEvent.SecurityEventType
import account.exception.ExceptionResponse
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.springframework.security.access.AccessDeniedException
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.security.web.access.AccessDeniedHandler
import org.springframework.stereotype.Component
import java.time.LocalDateTime

@Component
class CustomAccessDeniedHandler(
    private val securityEventService: SecurityEventService
) : AccessDeniedHandler {

    override fun handle(
        request: HttpServletRequest,
        response: HttpServletResponse,
        ex: AccessDeniedException
    ) {
        val auth = SecurityContextHolder.getContext().authentication
        val username = auth?.name ?: "Anonymous"

        securityEventService.log(
            SecurityEventType.ACCESS_DENIED,
            username,
            request.requestURI,
            request.requestURI
        )

        response.status = HttpServletResponse.SC_FORBIDDEN
        response.contentType = "application/json"
        val exceptionResponse = ExceptionResponse(
            timestamp = LocalDateTime.now().toString(),
            status = 403,
            error = "Forbidden",
            message = "Access Denied!",
            path = request.requestURI
        )
        val objectMapper = com.fasterxml.jackson.databind.ObjectMapper()
        response.writer.write(objectMapper.writeValueAsString(exceptionResponse))
    }
}