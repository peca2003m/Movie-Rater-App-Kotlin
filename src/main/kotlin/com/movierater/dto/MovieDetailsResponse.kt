package com.movierater.dto

data class MovieDetailsResponse(

    val imdbId: String,

    val title: String,

    val imageUrl: String,

    val averageRating: Double?,

    val reviews: List<UserReview>,

    val description: String

)