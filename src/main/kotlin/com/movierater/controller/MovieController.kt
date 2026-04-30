package com.movierater.controller

import com.movierater.dto.*
import com.movierater.service.MovieService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.Parameter
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import org.springframework.validation.annotation.Validated
import org.springframework.web.bind.annotation.*

@Tag(name = "User Movie Controller", description = "Controller for managing movies of logged in user")
@RestController
@RequestMapping("/movies")
@Validated
class MovieController(
    private val movieService: MovieService
) {

    @Operation(summary = "Search for a movie on imdb")
    @GetMapping("/search")
    fun searchMovies(@RequestParam query: String): List<SearchMovieResponse> =
        movieService.searchMovies(query)

    @Operation(summary = "Add movie to user collection")
    @PostMapping("/{imdbId}")
    fun addMovieToCollection(@PathVariable imdbId: String) =
        movieService.addMovieToCollection(imdbId)

    @Operation(summary = "Rate movie")
    @PutMapping("/{imdbId}")
    fun rateMovie(
        @Parameter(description = "ID from imdb") @PathVariable imdbId: String,
        @RequestBody @Valid request: RateMovieRequest
    ): MovieResponse = movieService.rateMovie(imdbId, request)

    @Operation(summary = "See all user movies")
    @GetMapping
    fun getAllMovies(): List<MovieResponse> =
        movieService.getAllMoviesForUser()

    @Operation(summary = "Movie Details")
    @GetMapping("/{imdbId}")
    fun getMovieDetails(
        @Parameter(description = "ID from imdb") @PathVariable imdbId: String
    ): MovieDetailsResponse = movieService.getMovieDetails(imdbId)

    @DeleteMapping("/{imdbId}")
    fun deleteReviewForUser(@PathVariable imdbId: String): List<MovieResponse> =
        movieService.deleteReviewForUser(imdbId)
}