package com.movierater.controller

import com.movierater.dto.RegisterResponse
import com.movierater.dto.UserCreateRequest
import com.movierater.dto.UserPreRegisterRequest
import com.movierater.service.UserService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@Tag(name = "User Register Controller", description = "Controller for registering a new user")
@RestController
@RequestMapping("/auth")
class RegisterController(
    private val userService: UserService
) {

    @PostMapping("/pre-register")
    fun preRegisterUser(@Valid @RequestBody request: UserPreRegisterRequest): ResponseEntity<String> {
        userService.preRegister(request)
        return ResponseEntity.ok("Email sent successfully")
    }

    @Operation(summary = "Register", description = "Put register credentials")
    @PostMapping("/register")
    fun registerUser(@RequestBody request: UserCreateRequest): ResponseEntity<RegisterResponse> {
        return try {
            userService.createNewUser(request)
            ResponseEntity.ok(RegisterResponse("Registered successfully. Welcome, ${request.firstName} ${request.lastName}"))
        } catch (e: Exception) {
            ResponseEntity.badRequest().body(RegisterResponse(e.message ?: "Error"))
        }
    }
}