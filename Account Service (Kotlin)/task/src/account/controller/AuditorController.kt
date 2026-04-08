package account.controller

import account.securityEvent.SecurityEvent
import account.service.SecurityEventService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/security")
class AuditorController(
    private val securityEventService: SecurityEventService
) {

    @GetMapping(value = ["/events", "/events/"])
    fun getAllLog(): ResponseEntity<List<SecurityEvent>> {
        println(securityEventService.getAllLog())
        return ResponseEntity.ok(securityEventService.getAllLog())
    }
}