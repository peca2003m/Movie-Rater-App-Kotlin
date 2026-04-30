package com.movierater.dto

data class SearchMovieResponse(

    val imdbId : String,

    val title : String,

    val year : Int,

    val imageUrl: String

)