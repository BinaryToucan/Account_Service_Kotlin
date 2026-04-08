package account.config

import account.config.point.RestAuthenticationEntryPoint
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
import org.springframework.transaction.TransactionDefinition.withDefaults

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
class Config(
    private val restAuthenticationEntryPoint: RestAuthenticationEntryPoint,
    private val customAuthFailurePoint: CustomAuthFailurePoint,
    private val customAccessDeniedHandler: CustomAccessDeniedHandler
) {

    @Bean
    @Order(1) // самый высокий приоритет
    fun h2ConsoleSecurity(http: HttpSecurity): SecurityFilterChain {
        http {
            securityMatcher("/h2-console/**") // применяется только к H2
            authorizeHttpRequests {
                authorize(anyRequest, permitAll)
            }
            headers { frameOptions { disable() } } // для iframe
            csrf { disable() } // отключаем CSRF для консоли
            sessionManagement { sessionCreationPolicy = SessionCreationPolicy.IF_REQUIRED }
        }
        return http.build()
    }

    @Bean
    @Order(2)
    fun adminSecurityFilterChain(http: HttpSecurity): SecurityFilterChain {
        http{
            securityMatcher("/api/admin/**")
            authorizeHttpRequests {
                authorize(anyRequest, hasRole("ADMINISTRATOR"))
            }
            // Enable HTTP Basic authentication
            httpBasic {
                withDefaults()
            }
            headers {
                frameOptions{
                    disable()
                }
            }
            // Disable CSRF protection for simplicity in this example
            // (consider security implications in a real application)
            csrf {
                disable()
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
    @Order(3)
    fun businessSecurityFilterChain(http: HttpSecurity): SecurityFilterChain {
        http{
            securityMatcher("/api/acct/**")
            authorizeHttpRequests {
                authorize(anyRequest, hasRole(RoleName.ACCOUNTANT.name))
            }
            // Enable HTTP Basic authentication
            httpBasic {
                withDefaults()
            }
            headers {
                frameOptions{
                    disable()
                }
            }
            // Disable CSRF protection for simplicity in this example
            // (consider security implications in a real application)
            csrf {
                disable()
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
    @Order(3)
    fun auditorSecurityFilterChain(http: HttpSecurity): SecurityFilterChain {
        http{
            securityMatcher("/api/security/**")
            authorizeHttpRequests {
                authorize(anyRequest, hasRole(RoleName.AUDITOR.name))
            }
            // Enable HTTP Basic authentication
            httpBasic {
                withDefaults()
            }
            headers {
                frameOptions{
                    disable()
                }
            }
            // Disable CSRF protection for simplicity in this example
            // (consider security implications in a real application)
            csrf {
                disable()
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
    open fun defaultSecurityFilterChain(http: HttpSecurity): SecurityFilterChain {
        http {
            authorizeHttpRequests {
                authorize("/actuator/shutdown", permitAll)
                authorize("/api/auth/changepass", authenticated)
                authorize("/api/auth/**", permitAll)
                authorize("/api/empl/**", hasAnyRole(RoleName.ACCOUNTANT.name, RoleName.USER.name))
                authorize(anyRequest, authenticated)
            }
            // Enable HTTP Basic authentication
            httpBasic {
                withDefaults()
            }
            headers {
                frameOptions{
                    disable()
                }
            }
            // Disable CSRF protection for simplicity in this example
            // (consider security implications in a real application)
            csrf {
                disable()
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