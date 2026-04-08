package account.controller

import account.service.AuthService
import account.auth.SignupRequest
import account.auth.password.ChangePasswordRequest
import account.auth.password.ChangePasswordResponse
import account.user.UserDTO
import jakarta.validation.Valid
import org.springframework.http.ResponseEntity
import org.springframework.security.core.Authentication
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/auth")
class AuthController(
    private val authService: AuthService,
){
    @PostMapping("/signup")
    fun signup(@Valid @RequestBody request: SignupRequest): ResponseEntity<UserDTO> {

        val saveUser = authService.registerUser(request)

        return ResponseEntity.ok(saveUser)
    }

    @PostMapping("/changepass")
    fun changepass(auth: Authentication, @Valid @RequestBody request: ChangePasswordRequest): ResponseEntity<ChangePasswordResponse> {
        authService.changePassword(auth.name, request)

        return ResponseEntity.ok(ChangePasswordResponse(auth.name, "The password has been updated successfully"))
    }
}