package account.controller

import account.exception.UserNotFoundException
import account.user.empl.toResponse
import account.service.PaymentService
import account.service.UserService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.security.access.prepost.PreAuthorize
import org.springframework.security.core.Authentication
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import java.time.YearMonth

@RestController
@RequestMapping("/api/empl")
class EmplController(
    private val userService: UserService,
    private val paymentService: PaymentService
) {

    /**
     * Получение сведений зарплат за определенный месяц
     * @param period - год + месяц (например, "2025-01")
     */
    @GetMapping("/payment/{period}")
    fun payment(auth: Authentication, @RequestParam period: YearMonth): ResponseEntity<Any> {
        val email = auth.name

        val user = userService.findByEmail(email)
            ?: throw UserNotFoundException()

        val payment = paymentService.findByEmployeeAndPeriod(user, period)
        return ResponseEntity(payment?.toResponse(), HttpStatus.OK)
    }

    /**
     * Получение сведений о всех зарплатах юзера
     */
    @GetMapping("/payment")
    fun payments(auth: Authentication): ResponseEntity<Any> {
        val email = auth.name

        val user = userService.findByEmail(email)
            ?: throw UserNotFoundException()

        val payments = paymentService.findByEmployee(user)
        return ResponseEntity(payments.map { payment -> payment.toResponse() }, HttpStatus.OK)
    }
}