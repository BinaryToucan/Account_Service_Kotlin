package account.service

import account.exception.EmplNotFoundException
import account.exception.PaymentExistException
import account.payment.Payment
import account.payment.PaymentRepository
import account.payment.PaymentRequest
import account.user.User
import account.service.UserService
import jakarta.transaction.Transactional
import org.springframework.dao.DataIntegrityViolationException
import org.springframework.stereotype.Service
import java.time.YearMonth

/**
 * Сервис работы с зарплатами
 */
@Service
class PaymentService(
    private val paymentRepository: PaymentRepository,
    private val userService: UserService
) {

    /**
     * Создаем новую запись о зарплате
     */
    fun createPaymentInternal(paymentRequest: PaymentRequest) {

        val user = userService.findByEmail(paymentRequest.email) ?:
            throw EmplNotFoundException()

        val payment = Payment(
            employee = user,
            salary = paymentRequest.salary,
            period = paymentRequest.period,
        )

        // Если зарплата за данный месяц уже существует - ошибка
        try {
            paymentRepository.save(payment)
        } catch (ex: DataIntegrityViolationException) {
            throw PaymentExistException()
        }
    }

    /**
     * Создаем новые записи о зарплате (если что-то пошло не так - откатываем все)
     */
    @Transactional
    fun createPayments(payments: List<PaymentRequest>) = payments.forEach { payment ->
            createPaymentInternal(payment)
        }

    /**
     * Обновление записи
     */
    fun upsertPayment(request: PaymentRequest) {
        val user = userService.findByEmail(request.email)
            ?: throw RuntimeException("User not found")

        val payment = paymentRepository
            .findByEmployeeAndPeriod(user, request.period)
            ?.apply { salary = request.salary }
            ?: Payment(
                employee = user,
                period = request.period,
                salary = request.salary
            )

        paymentRepository.save(payment)
    }

    fun findByEmployee(user: User): List<Payment> =
        paymentRepository.findByEmployeeOrderByPeriodDesc(user)

    fun findByEmployeeAndPeriod(user: User, period: YearMonth): Payment? =
        paymentRepository.findByEmployeeAndPeriod(user, period)
}