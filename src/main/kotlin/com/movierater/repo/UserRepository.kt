package com.movierater.repo

import com.movierater.entity.UserEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository
import java.util.Optional

@Repository
interface UserRepository : JpaRepository<UserEntity, Int> {

    @Query("SELECT u FROM UserEntity u WHERE u.username = :username")
    fun findByUsername(@Param("username") username: String): Optional<UserEntity>
}