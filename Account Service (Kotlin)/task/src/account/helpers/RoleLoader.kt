package account.helpers

import account.user.role.Role
import account.user.role.RoleName
import account.user.role.RoleRepository
import org.springframework.boot.CommandLineRunner
import org.springframework.stereotype.Component

/**
 * Загружаем роли в бд перед запуском приложения
 */
@Component
class RoleLoader(
    private val roleRepository: RoleRepository
) : CommandLineRunner {

    override fun run(vararg args: String?) {
        RoleName.entries.forEach { roleName ->
            createRoleIfNotExists(roleName)
        }
    }

    /**
     * Если нет роли в бд - добавляем
     */
    private fun createRoleIfNotExists(role: RoleName) {
        if (roleRepository.findByName(role.name) == null) {
            roleRepository.save(Role(name = role.name))
        }
    }
}