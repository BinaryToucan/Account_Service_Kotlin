package account.controller

import account.payment.PaymentRequest
import account.payment.PaymentResponse
import account.service.PaymentService
import jakarta.validation.Valid
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("api/acct/")
class PaymentController(
    private val paymentService: PaymentService
) {

    @PostMapping("/payments")
    fun createPayments(@Valid @RequestBody request: List<PaymentRequest>): ResponseEntity<PaymentResponse> {
        paymentService.createPayments(request)

        return ResponseEntity.ok(PaymentResponse("Added successfully!"))
    }

    @PutMapping("/payments")
    fun updatePayment(@Valid @RequestBody request: PaymentRequest): ResponseEntity<PaymentResponse> {
        paymentService.upsertPayment(request)

        return ResponseEntity.ok(PaymentResponse("Updated successfully!"))
    }
}