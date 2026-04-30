package com.movierater.service

import com.movierater.ImdbClient
import com.movierater.dto.*
import com.movierater.entity.MovieEntity
import com.movierater.entity.ReviewEntity
import com.movierater.exception.ApiException
import com.movierater.repo.MovieRepository
import com.movierater.repo.ReviewRepository
import jakarta.transaction.Transactional
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.ui.Model
import java.time.LocalDateTime

@Service
class MovieService(
    private val imdbClient: ImdbClient,
    private val userService: UserService,
    private val reviewRepository: ReviewRepository,
    private val movieRepository: MovieRepository,
    private val stompService: StompService
) {

    fun searchMovies(query: String): List<SearchMovieResponse> =
        imdbClient.searchMovies(query, 5).titles.map { title ->
            SearchMovieResponse(
                imageUrl = title.primaryImage.url,
                year = title.startYear,
                title = title.originalTitle,
                imdbId = title.id
            )
        }

    fun addMovieToCollection(imdbId: String) {
        val movieEntity = getOrCreateMovieByImdbId(imdbId)
        val reviewEntity = ReviewEntity().apply {
            user = userService.getLoggedInUserEntity()
            movie = movieEntity
            createdAt = LocalDateTime.now()
        }
        reviewRepository.save(reviewEntity)
    }

    private fun getOrCreateMovieByImdbId(imdbId: String): MovieEntity =
        movieRepository.findByImdbId(imdbId).orElseGet { addMovieToDb(imdbId) }

    private fun addMovieToDb(imdbId: String): MovieEntity {
        val response = imdbClient.getMovieById(imdbId)
        val movieEntity = MovieEntity().apply {
            this.imdbId = imdbId
            title = response.primaryTitle
            imageUrl = response.primaryImage.url
            description = response.plot
            year = response.startYear
        }
        return movieRepository.save(movieEntity)
    }

    @Transactional
    fun rateMovie(imdbId: String, @Valid request: RateMovieRequest): MovieResponse {
        val movieEntity = getOrCreateMovieByImdbId(imdbId)
        val userEntity = userService.getLoggedInUserEntity()

        val reviewEntity = reviewRepository.findByMovieAndUser(movieEntity, userEntity)
            .orElseThrow { ApiException(HttpStatus.NOT_FOUND, "Movie with id $imdbId not found for this user") }

        reviewEntity.rating = request.rating
        reviewEntity.reviewText = request.review
        reviewEntity.createdAt = LocalDateTime.now()

        val savedEntity = reviewRepository.save(reviewEntity)
        stompService.sendNotification(
            imdbId,
            UserReview(userEntity.username, savedEntity.reviewText, savedEntity.createdAt, reviewEntity.rating)
        )

        return MovieResponse(
            imdbId = imdbId,
            imageUrl = movieEntity.imageUrl,
            title = movieEntity.title,
            review = savedEntity.reviewText,
            rating = savedEntity.rating ?: 0
        )
    }

    fun getAllMoviesForUser(): List<MovieResponse> =
        reviewRepository.findByUser(userService.getLoggedInUserEntity()).map { entity ->
            MovieResponse(
                imdbId = entity.movie?.imdbId ?: "",
                imageUrl = entity.movie?.imageUrl ?: "",
                title = entity.movie?.title ?: "",
                rating = entity.rating ?: 0,
                review = entity.reviewText
            )
        }

    fun deleteReviewForUser(imdbId: String): List<MovieResponse> {
        val movieEntity = getOrCreateMovieByImdbId(imdbId)
        reviewRepository.deleteByimdbIdAndUser(movieEntity, userService.getLoggedInUserEntity())
        return getAllMoviesForUser()
    }

    fun getMovieDetails(imdbId: String): MovieDetailsResponse {
        val movieEntity = getOrCreateMovieByImdbId(imdbId)
        val avgRating = reviewRepository.getAvgRating(movieEntity.id!!)

        val userReviews = reviewRepository.findByMovieOrderByCreatedAtDesc(movieEntity)
            .filter { it.reviewText != null }
            .map { UserReview(it.user?.username ?: "", it.reviewText, it.createdAt, it.rating) }

        return MovieDetailsResponse(
            imdbId = movieEntity.imdbId,
            title = movieEntity.title,
            description = movieEntity.description,
            averageRating = avgRating,
            reviews = userReviews,
            imageUrl = movieEntity.imageUrl
        )
    }

    fun customizeMoviePage(model: Model, imdbId: String) {
        val response: MovieDetailsResponse = getMovieDetails(imdbId)
        model.addAttribute("title", response.title);
        model.addAttribute("rating", response.averageRating);
        model.addAttribute("desc", response.description);
        model.addAttribute("hasReviews", !response.reviews.isEmpty());
        model.addAttribute("reviews", response.reviews);
        model.addAttribute("posterUrl", response.imageUrl);
    }


}