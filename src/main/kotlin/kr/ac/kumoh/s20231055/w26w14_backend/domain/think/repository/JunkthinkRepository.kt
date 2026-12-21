package kr.ac.kumoh.s20231055.w26w14_backend.domain.think.repository

import kr.ac.kumoh.s20231055.w26w14_backend.domain.think.entity.Junkthink
import java.util.UUID

interface JunkthinkRepository {
    fun save(think: Junkthink): Junkthink
    fun findByIdAndUserId(id: UUID, userId: UUID): Junkthink?
    fun findAllByUserId(userId: UUID): List<Junkthink>
    fun deleteByIdAndUserId(id: UUID, userId: UUID): Boolean
}