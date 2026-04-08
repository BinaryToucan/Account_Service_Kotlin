package account.config

import account.config.point.CustomAuthFailurePoint
import account.handler.CustomAccessDeniedHandler
import account.user.role.RoleName
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.core.annotation.Order
import org.springframework.security.authentication.AuthenticationEventPublisher
import org.springframework.security.authentication.DefaultAuthenticationEventPublisher
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity
import org.springframework.security.config.annotation.web.invoke
import org.springframework.security.config.http.SessionCreationPolicy
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.security.web.SecurityFilterChain

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
class Config(
    private val customAuthFailurePoint: CustomAuthFailurePoint,
    private val customAccessDeniedHandler: CustomAccessDeniedHandler
) {

    @Bean
    @Order(1)
    fun h2ConsoleSecurity(http: HttpSecurity): SecurityFilterChain {
        http {
            securityMatcher("/h2-console/**")
            authorizeHttpRequests {
                authorize(anyRequest, permitAll)
            }
            headers { frameOptions { disable() } }
            csrf { disable() }
        }
        return http.build()
    }

    @Bean
    fun securityFilterChain(http: HttpSecurity): SecurityFilterChain {
        http {
            authorizeHttpRequests {

                // --- PUBLIC ---
                authorize("/actuator/shutdown", permitAll)

                // --- AUTHENTICATED ---
                authorize("/api/auth/**", permitAll)
                authorize("/api/auth/changepass", authenticated)

                // --- ROLE BASED ---
                authorize("/api/admin/**", hasRole("ADMINISTRATOR"))
                authorize("/api/acct/**", hasRole(RoleName.ACCOUNTANT.name))
                authorize("/api/security/**", hasRole(RoleName.AUDITOR.name))
                authorize("/api/empl/**", hasAnyRole(
                    RoleName.ACCOUNTANT.name,
                    RoleName.USER.name
                ))

                // --- DEFAULT ---
                authorize(anyRequest, authenticated)
            }

            httpBasic { }

            csrf { disable() }

            headers {
                frameOptions { disable() }
            }

            sessionManagement {
                sessionCreationPolicy = SessionCreationPolicy.STATELESS
            }

            exceptionHandling {
                accessDeniedHandler = customAccessDeniedHandler
                authenticationEntryPoint = customAuthFailurePoint
            }
        }

        return http.build()
    }



    @Bean
    fun authenticationEventPublisher(): AuthenticationEventPublisher {
        return DefaultAuthenticationEventPublisher()
    }


    @Bean
    fun passwordEncoder(): PasswordEncoder {
        return BCryptPasswordEncoder(13)
    }

}