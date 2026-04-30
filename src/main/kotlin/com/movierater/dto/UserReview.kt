package com.movierater.dto

import java.time.LocalDateTime

data class UserReview(

    val username : String,

    val review: String,

    val createdAt: LocalDateTime,

    val rating: Int?

)