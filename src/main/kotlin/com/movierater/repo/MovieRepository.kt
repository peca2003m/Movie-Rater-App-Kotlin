package com.movierater.repo

import com.movierater.entity.MovieEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository
import java.util.Optional

@Repository
interface MovieRepository : JpaRepository<MovieEntity, Int> {

    @Query("SELECT m FROM MovieEntity m WHERE m.imdbId = :imdbId")
    fun findByImdbId(@Param("imdbId") imdbId: String): Optional<MovieEntity>
}