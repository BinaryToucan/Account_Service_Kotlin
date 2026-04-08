package account.user

/**
 * Класс для приведения юзера на вывод
 */
data class UserDTO (
    val id : Long? = null,
    val name: String,
    val lastname: String,
    val email: String,
    val roles: List<String>,
)

fun User.toDto(): UserDTO {
    return UserDTO(
        id = this.id,
        name = this.name,
        lastname = this.lastname,
        email = this.email,
        roles = this.roles.map { "ROLE_${it.name}" }.sorted() // роли выводятся в алфавитном порядке
    )
}
