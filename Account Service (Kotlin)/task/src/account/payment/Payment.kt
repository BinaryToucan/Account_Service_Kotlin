package account.payment

import account.user.User
import jakarta.persistence.*
import java.time.YearMonth

@Entity
@Table(
    name = "payments",
    uniqueConstraints = [UniqueConstraint(columnNames = ["employee_id", "period"])]
)
data class Payment (

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id", nullable = false)
    val employee: User,

    @Column(nullable = false)
    val period: YearMonth,

    @Column(nullable = false)
    var salary: Long,
)