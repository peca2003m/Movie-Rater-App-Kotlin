package com.movierater.controller

import com.movierater.dto.UserResponse
import com.movierater.service.UserService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.web.bind.annotation.*

@Tag(name = "User Controller", description = "Controller for user")
@RestController
@RequestMapping("/users")
class UserController(
    private val userService: UserService
) {

    @Operation(summary = "Get logged in user")
    @GetMapping("/me")
    fun getLoggedInUser(): UserResponse = userService.getLoggedInUser()
}