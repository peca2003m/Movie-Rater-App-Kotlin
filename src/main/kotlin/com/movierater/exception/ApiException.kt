package com.movierater.exception

import org.springframework.http.HttpStatus

data class ApiException(

    val status: HttpStatus,
    override val message: String

): RuntimeException(message)