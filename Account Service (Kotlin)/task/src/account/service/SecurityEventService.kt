package account.service

import account.securityEvent.SecurityEvent
import account.securityEvent.SecurityEventRepository
import account.securityEvent.SecurityEventType
import org.springframework.stereotype.Service

@Service
class SecurityEventService(
    private val repository: SecurityEventRepository
) {
    /**
     * Логирование событий
     */
    fun log(
        action: SecurityEventType,
        subject: String,
        objectValue: String,
        path: String
    ) {
        val event = SecurityEvent(
            action = action.name,
            subject = subject,
            objectAction = objectValue,
            path = path
        )
        repository.save(event)
    }

    fun getAllLog() = repository.findAll()
}