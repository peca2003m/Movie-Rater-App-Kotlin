package com.movierater.repo

import com.movierater.entity.RegistrationEntity
import org.springframework.data.repository.CrudRepository
import org.springframework.stereotype.Repository
import java.util.Optional
import java.util.UUID

@Repository
interface RegistrationRepository : CrudRepository<RegistrationEntity, String> {

    fun findByToken(token: UUID): Optional<RegistrationEntity>
}