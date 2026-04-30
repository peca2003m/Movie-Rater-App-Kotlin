package com.movierater.service

import com.movierater.dto.UserReview
import org.springframework.messaging.simp.SimpMessagingTemplate
import org.springframework.stereotype.Component

@Component
class StompService(
    private val messagingTemplate: SimpMessagingTemplate
) {

    fun sendNotification(imdbId: String, review: UserReview) {
        messagingTemplate.convertAndSend("/topic/$imdbId", review)
    }
}