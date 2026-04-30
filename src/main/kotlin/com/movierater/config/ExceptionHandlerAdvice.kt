package com.movierater.config

import com.movierater.exception.ApiException
import org.springdoc.api.ErrorMessage
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.validation.BindException
import org.springframework.validation.FieldError
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ControllerAdvice
import org.springframework.web.bind.annotation.ExceptionHandler

@ControllerAdvice
class ExceptionHandlerAdvice {

    @ExceptionHandler(ApiException::class)
    fun handleException(apiException: ApiException): ResponseEntity<ErrorMessage> =
        ResponseEntity(ErrorMessage(apiException.message), apiException.status)

    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun handleValidationErrors(ex: MethodArgumentNotValidException): ResponseEntity<Map<String, String>> {
        val message = ex.bindingResult
            .fieldErrors
            .stream()
            .findFirst()
            .map(FieldError::getDefaultMessage)
            .orElse("Validation error")

        return ResponseEntity.badRequest().body(mapOf("message" to message))
    }

    @ExceptionHandler(BindException::class)
    fun handleException(e: BindException): ResponseEntity<ErrorMessage> =
        ResponseEntity(ErrorMessage(e.message?.substring(0, 34)), HttpStatus.BAD_REQUEST)
}