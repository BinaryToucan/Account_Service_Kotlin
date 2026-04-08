package account.user.empl

import account.payment.Payment
import java.time.format.DateTimeFormatter
import java.util.Locale

data class EmployeeResponse (
    val name: String,
    val lastname: String,
    val period: String,
    val salary: String
)

val formatter: DateTimeFormatter? = DateTimeFormatter.ofPattern("MMMM-yyyy", Locale.ENGLISH)

fun Payment.toResponse() = EmployeeResponse(
    name = employee.name,
    lastname = employee.lastname,
    period = period.format(formatter),
    salary = formatSalary(salary)
)

fun formatSalary(amount: Long): String {
    val dollars = amount / 100
    val cents = amount % 100
    return "$dollars dollar(s) $cents cent(s)"
}
