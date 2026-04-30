package com.movierater.dto

import java.util.UUID

data class UserCreateRequest(

    val token: UUID,

    val firstName: String,

    val lastName: String,

    val password: String

)