package com.movierater.dto

import jakarta.validation.Valid
import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank

data class UserPreRegisterRequest(

    @Email(message = "Please enter a valid email address")
    @NotBlank(message = "Email is required")
    val email: String

)