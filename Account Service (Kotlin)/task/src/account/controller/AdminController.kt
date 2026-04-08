package account.controller

import account.user.UserDTO
import account.service.UserService
import account.user.admin.AccessRequest
import account.user.admin.AdminResponse
import account.service.AdminService
import account.user.role.OperationRole
import account.user.role.UpdateRoleRequest
import account.user.toDto
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.security.access.prepost.PreAuthorize
import org.springframework.security.core.Authentication
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/admin")
class AdminController(
    private val userService: UserService,
    private val adminService: AdminService,
) {

    @PutMapping("/user/role")
    fun addRole(auth: Authentication, @Valid @RequestBody request: UpdateRoleRequest): ResponseEntity<UserDTO> {
        val user = adminService.updateRole(request.operationRole,request.user,
            request.role, auth.name)

        return ResponseEntity.ok(user)
    }

    @DeleteMapping(value = ["/user", "/user/", "/user/{email}"])
    fun deleteUser(auth: Authentication, @PathVariable(required = false) email: String?): ResponseEntity<Any> {
        adminService.deleteUser(email, auth.name)

        return ResponseEntity(AdminResponse(email!!, "Deleted successfully!"), HttpStatus.OK)
    }

    @GetMapping(value = ["/user", "/user/"])
    fun getAllUsers(): ResponseEntity<List<UserDTO>> {
        val users = userService.findAllToDto()

        return ResponseEntity.ok(users)
    }

    @PutMapping(value = ["/user/access", "/user/access/"])
    fun accessUser(auth: Authentication, @Valid @RequestBody request: AccessRequest): ResponseEntity<Any> {

        val response = adminService.accessUser(request, auth.name)

        return ResponseEntity.ok(response)
    }
}