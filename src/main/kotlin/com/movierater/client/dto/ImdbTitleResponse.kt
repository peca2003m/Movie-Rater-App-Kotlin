package com.movierater

data class ImdbTitleResponse(

    val id: String,

    val primaryTitle: String,

    val startYear: Int,

    val plot: String,

    val primaryImage: ImdbPrimaryImage,

)