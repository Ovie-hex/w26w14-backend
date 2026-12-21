package kr.ac.kumoh.s20231055.w26w14_backend.domain.think.repository

import kr.ac.kumoh.s20231055.w26w14_backend.domain.think.entity.Junkthink
import org.springframework.context.annotation.Profile
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.UUID

interface SpringDataJunkThinkRepository : JpaRepository<Junkthink, UUID> {
    fun findByIdAndUserId(id: UUID, userId: UUID): Junkthink?
    fun findAllByUserIdOrderByCreatedAtDesc(userId: UUID): List<Junkthink>
    fun deleteByIdAndUserId(id: UUID, userId: UUID): Long
}

@Repository
@Profile("h2", "supabase")
class JpaJunkthinkRepository(
    private val jpaRepository: SpringDataJunkThinkRepository
) : JunkthinkRepository {

    override fun save(think: Junkthink): Junkthink =
        jpaRepository.save(think)

    override fun findByIdAndUserId(id: UUID, userId: UUID): Junkthink? =
        jpaRepository.findByIdAndUserId(id, userId)

    override fun findAllByUserId(userId: UUID): List<Junkthink> =
        jpaRepository.findAllByUserIdOrderByCreatedAtDesc(userId)

    override fun deleteByIdAndUserId(id: UUID, userId: UUID): Boolean =
        jpaRepository.deleteByIdAndUserId(id, userId) > 0
}