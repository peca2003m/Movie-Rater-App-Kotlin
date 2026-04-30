package com.movierater.repo

import com.movierater.entity.MovieEntity
import com.movierater.entity.ReviewEntity
import com.movierater.entity.UserEntity
import jakarta.transaction.Transactional
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Modifying
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository
import java.util.Optional

@Repository
interface ReviewRepository : JpaRepository<ReviewEntity, Int> {

    @Query("SELECT r FROM ReviewEntity r WHERE r.movie = :movie AND r.user = :user")
    fun findByMovieAndUser(
        @Param("movie") movie: MovieEntity,
        @Param("user") user: UserEntity
    ): Optional<ReviewEntity>

    @Query("SELECT r FROM ReviewEntity r WHERE r.user = :user")
    fun findByUser(@Param("user") user: UserEntity): List<ReviewEntity>

    @Query(value = "select avg(rating) from review where movie_id = :movieId", nativeQuery = true)
    fun getAvgRating(@Param("movieId") movieId: Int): Double?

    @Query("SELECT r FROM ReviewEntity r WHERE r.movie = :movie ORDER BY r.createdAt DESC")
    fun findByMovieOrderByCreatedAtDesc(@Param("movie") movie: MovieEntity): List<ReviewEntity>

    @Transactional
    @Modifying
    @Query("DELETE FROM ReviewEntity r WHERE r.movie = :movie AND r.user = :user")
    fun deleteByimdbIdAndUser(
        @Param("movie") movie: MovieEntity,
        @Param("user") user: UserEntity
    ): Int
}