package kr.ac.kumoh.s20231055.w26w14_backend.domain.think.dto

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.Max
import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotBlank
import kr.ac.kumoh.s20231055.w26w14_backend.domain.think.entity.Junkthink
import java.time.OffsetDateTime
import java.util.UUID

@Schema(description = "생각 작성 요청")
data class CreateJunkthinkRequest(
    @field:NotBlank(message = "생각 제목은 꼭 작성해주세요")
    @field:Schema(description = "생각 제목", example = "대한민국의 미래")
    val title: String,

    @field:NotBlank(message = "생각의 유형은 필수 입니다")
    @field:Schema(description = "생각의 유형", example = "정치/외교")
    val thinkname: String,

    @field:Min(1) @field:Max(5)
    @field:Schema(description = "고민하는 정도 (1~5)", example = "4")
    val rate: Int,

    @field:NotBlank(message = "설명은 필수 입니다")
    @field:Schema(description = "설명", example = "아직도 집값이 내릴것이라는 생각을 하지 못한다.")
    val descriptionText: String,

    @field:NotBlank(message = "이미지 링크는 필수 입니다")
    @field:Schema(description = "이미지 링크", example = "https://i.postimg.cc/KvqHhYch/image.png")
    val imageUrl: String
) {
    fun toEntity(userId: UUID) = Junkthink(
        userId = userId,
        title = title,
        thinkname = thinkname,
        rate = rate,
        descriptionText = descriptionText,
        imageUrl = imageUrl
    )
}

@Schema(description = "생각 수정 요청")
data class UpdateJunkthinkRequest(
    @field:NotBlank
    @field:Schema(example = "대한민국의 미래")
    val title: String,

    @field:NotBlank
    @field:Schema(example = "정치/외교")
    val thinkname: String,

    @field:Min(1) @field:Max(5)
    @field:Schema(example = "3")
    val rate: Int,

    @field:NotBlank
    @field:Schema(example = "아직도 집값이 내릴것이라는 생각을 하지 못한다.")
    val descriptionText: String,

    @field:NotBlank
    @field:Schema(example = "https://i.postimg.cc/KvqHhYch/image.png")
    val imageUrl: String
)

@Schema(description = "생각 수정 응답")
data class JunkthinkResponse(
    val id: UUID,
    val createdAt: OffsetDateTime,
    val userId: UUID,
    val title: String,
    val thinkname: String,
    val rate: Int,
    val descriptionText: String,
    val imageUrl: String
) {
    companion object {
        fun from(think: Junkthink) = JunkthinkResponse(
            id = think.id,
            createdAt = think.createdAt,
            userId = think.userId,
            title = think.title,
            thinkname = think.thinkname,
            rate = think.rate,
            descriptionText = think.descriptionText,
            imageUrl = think.imageUrl
        )
    }
}
