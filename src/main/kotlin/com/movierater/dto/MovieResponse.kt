package com.movierater.dto

data class MovieResponse(

    val imdbId : String,

    val title : String,

    val imageUrl : String,

    val review : String,

    val rating : Int,


)