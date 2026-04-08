package account.payment

import account.user.User
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.time.YearMonth

@Repository
interface PaymentRepository : JpaRepository<Payment, Long> {
    fun findByEmployeeAndPeriod(employee: User, period: YearMonth): Payment?

    fun findByEmployeeOrderByPeriodDesc(employee: User): List<Payment>
}