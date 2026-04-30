package com.movierater.entity

import org.springframework.data.annotation.Id
import org.springframework.data.redis.core.RedisHash
import org.springframework.data.redis.core.index.Indexed
import java.util.UUID

@RedisHash(value = "registration", timeToLive = 3600)
data class RegistrationEntity(

    @Id
    val email: String,

    @Indexed
    val token: UUID

)