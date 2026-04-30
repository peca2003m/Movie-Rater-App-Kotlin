package com.movierater.service

import org.springframework.mail.SimpleMailMessage
import org.springframework.mail.javamail.JavaMailSender
import org.springframework.stereotype.Service
import java.util.UUID

@Service
class EmailService(
    private val mailSender: JavaMailSender
) {

    fun sendRegistrationEmail(to: String, token: UUID) {
        val message = SimpleMailMessage()
        message.setTo(to)
        message.subject = "Complete your Registration"
        message.text = "Click the link to complete registration: http://localhost:3000/register?token=$token"
        mailSender.send(message)
    }
}