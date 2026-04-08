package account.payment

import com.fasterxml.jackson.annotation.JsonFormat
import com.fasterxml.jackson.annotation.JsonProperty
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.PositiveOrZero
import java.time.YearMonth

/**
 * Запрос на добавление записи по зарплате
 */
data class PaymentRequest(

    @field:NotBlank
    @field:JsonProperty("employee")
    val email: String,

    /**
     * Период - 1 месяц, при добавлении не может повторяться у одного и того же юзера
     */
    @field:JsonFormat(pattern = "MM-yyyy")
    val period: YearMonth,

    @field:PositiveOrZero
    val salary: Long,
)

/**
 * Ответ на запрос
 */
data class PaymentResponse(
    val status: String,
)