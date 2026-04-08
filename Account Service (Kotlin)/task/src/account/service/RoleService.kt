package account.service

import account.user.role.Role
import account.user.role.RoleRepository
import org.springframework.stereotype.Service

@Service
class RoleService(
    private val roleRepository: RoleRepository
) {
    fun findByName(name: String): Role? =
        roleRepository.findByName(name)
}