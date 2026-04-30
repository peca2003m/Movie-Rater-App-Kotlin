package com.movierater.service

import com.movierater.dto.UserCreateRequest
import com.movierater.dto.UserPreRegisterRequest
import com.movierater.dto.UserResponse
import com.movierater.entity.RegistrationEntity
import com.movierater.entity.UserEntity
import com.movierater.exception.ApiException
import com.movierater.repo.RegistrationRepository
import com.movierater.repo.UserRepository
import org.springframework.http.HttpStatus
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service
import java.util.UUID

@Service
class UserService(
    private val userRepository: UserRepository,
    private val passwordEncoder: PasswordEncoder,
    private val registrationRepository: RegistrationRepository,
    private val emailService: EmailService
) {

    fun createNewUser(request: UserCreateRequest): UserEntity {
        val registration = registrationRepository.findByToken(request.token)
            .orElseThrow { ApiException(HttpStatus.BAD_REQUEST, "Invalid or expired token!") }

        val email = registration.email

        if (userRepository.findByUsername(email).isPresent) {
            registrationRepository.delete(registration)
            throw ApiException(HttpStatus.BAD_REQUEST, "User already registered!")
        }

        val user = UserEntity(
            id = null,
            firstName = request.firstName,
            lastName = request.lastName,
            username = email,
            password = passwordEncoder.encode(request.password)
        )

        val savedUser = userRepository.save(user)
        registrationRepository.delete(registration)
        return savedUser
    }

    fun getLoggedInUser(): UserResponse {
        val userEntity = getLoggedInUserEntity()
        return UserResponse(userEntity.firstName, userEntity.lastName, userEntity.username)
    }

    fun getLoggedInUserEntity(): UserEntity {
        val authentication = SecurityContextHolder.getContext().authentication

        if (authentication == null || !authentication.isAuthenticated) {
            throw ApiException(HttpStatus.UNAUTHORIZED, "Unauthorized")
        }

        return userRepository.findByUsername(authentication.name)
            .orElseThrow { ApiException(HttpStatus.UNAUTHORIZED, "Unauthorized") }
    }

    fun preRegister(request: UserPreRegisterRequest) {
        val email = request.email

        if (userRepository.findByUsername(email).isPresent) {
            throw ApiException(HttpStatus.BAD_REQUEST, "User with this email is already registered!")
        }

        val token = registrationRepository.findById(email)
            .map { it.token }
            .orElseGet {
                val newToken = UUID.randomUUID()
                registrationRepository.save(RegistrationEntity(email, newToken))
                newToken
            }

        emailService.sendRegistrationEmail(email, token)
    }
}