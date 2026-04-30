package com.movierater.dto

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.Max
import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull

data class RateMovieRequest(

    @NotBlank
    @Schema(description = "Review text for a movie. Must not be blank", example = "Movie is great!")
    val review : String,

    @Min(1)
    @Max(10)
    @NotNull
    @Schema(description = "Rating for a movie, must be 1-10", example = "10")
    val rating: Int


)