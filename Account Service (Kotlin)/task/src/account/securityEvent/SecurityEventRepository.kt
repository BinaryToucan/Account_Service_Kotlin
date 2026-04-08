package account.securityEvent

import org.springframework.data.jpa.repository.JpaRepository

interface SecurityEventRepository: JpaRepository<SecurityEvent, Long>  {
}