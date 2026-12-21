package kr.ac.kumoh.s20231055.w26w14_backend.domain.think.service

import kr.ac.kumoh.s20231055.w26w14_backend.domain.think.dto.CreateJunkthinkRequest
import kr.ac.kumoh.s20231055.w26w14_backend.domain.think.dto.JunkthinkResponse
import kr.ac.kumoh.s20231055.w26w14_backend.domain.think.dto.UpdateJunkthinkRequest
import kr.ac.kumoh.s20231055.w26w14_backend.domain.think.repository.JunkthinkRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.NoSuchElementException
import java.util.UUID

@Service
@Transactional(readOnly = true)
class JunkthinkService (
    private val thinkRepository: JunkthinkRepository
) {
    @Transactional
    fun createThink(userId: UUID, request: CreateJunkthinkRequest): JunkthinkResponse {
        val saved = thinkRepository.save(request.toEntity(userId))
        return JunkthinkResponse.from(saved)
    }

    fun getThink(userId: UUID, id: UUID): JunkthinkResponse {
        val think = thinkRepository.findByIdAndUserId(id, userId)
            ?: throw NoSuchElementException("해당 ID의 생각을 찾을 수 없습니다: $id")
        return JunkthinkResponse.from(think)
    }

    fun getAllThinks(userId: UUID): List<JunkthinkResponse> =
        thinkRepository.findAllByUserId(userId).map(JunkthinkResponse::from)

    @Transactional
    fun updateThink(userId: UUID, id: UUID,request: UpdateJunkthinkRequest): JunkthinkResponse {
        val existing = thinkRepository.findByIdAndUserId(id, userId)
            ?: throw NoSuchElementException("해당 ID의 생각을 찾을 수 없습니다: $id")

        existing.title = request.title
        existing.thinkname = request.thinkname
        existing.rate = request.rate
        existing.descriptionText = request.descriptionText
        existing.imageUrl = request.imageUrl

        return JunkthinkResponse.from(thinkRepository.save(existing))
    }

    @Transactional
    fun deleteThink(userId: UUID, id: UUID) {
        if (!thinkRepository.deleteByIdAndUserId(id, userId)) {
            throw NoSuchElementException("삭제할 곡을 찾을 수 없습니다: $id")
        }
    }
}