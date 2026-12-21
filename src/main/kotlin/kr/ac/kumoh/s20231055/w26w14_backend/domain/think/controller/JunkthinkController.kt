package kr.ac.kumoh.s20231055.w26w14_backend.domain.think.controller

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import kr.ac.kumoh.s20231055.w26w14_backend.domain.think.dto.CreateJunkthinkRequest
import kr.ac.kumoh.s20231055.w26w14_backend.domain.think.dto.JunkthinkResponse
import kr.ac.kumoh.s20231055.w26w14_backend.domain.think.dto.UpdateJunkthinkRequest
import kr.ac.kumoh.s20231055.w26w14_backend.domain.think.service.JunkthinkService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.security.oauth2.jwt.Jwt
import org.springframework.web.bind.annotation.*
import java.util.*

@Tag(name = "thinks", description = "생각 관리 API")
@RestController
@RequestMapping("/api/v1/thinks")
class JunkthinkController(
    private val thinkService: JunkthinkService
) {
    @Operation(summary = "생각 등록")
    @PostMapping
    fun createThink(
        @AuthenticationPrincipal jwt: Jwt,
        @Valid @RequestBody request: CreateJunkthinkRequest
    ): ResponseEntity<JunkthinkResponse> {
        val userId = UUID.fromString(jwt.subject)
        return ResponseEntity.status(HttpStatus.CREATED).body(thinkService.createThink(userId, request))
    }


    @Operation(summary = "생각 조회")
    @GetMapping("/{id}")
    fun getThink(
        @AuthenticationPrincipal jwt: Jwt,
        @PathVariable id: UUID
    ): ResponseEntity<JunkthinkResponse> {
        val userId = UUID.fromString(jwt.subject)
        return ResponseEntity.ok(thinkService.getThink(userId, id))
    }


    @Operation(summary = "전체 조회")
    @GetMapping
    fun getAllThinks(
        @AuthenticationPrincipal jwt: Jwt,
    ): ResponseEntity<List<JunkthinkResponse>> {
        val userId = UUID.fromString(jwt.subject)
        return ResponseEntity.ok(thinkService.getAllThinks(userId))
    }


    @Operation(summary = "생각 수정")
    @PutMapping("/{id}")
    fun updateThink(
        @AuthenticationPrincipal jwt: Jwt,
        @PathVariable id: UUID,
        @Valid @RequestBody request: UpdateJunkthinkRequest
    ): ResponseEntity<JunkthinkResponse> {
        val userId = UUID.fromString(jwt.subject)
        return ResponseEntity.ok(thinkService.updateThink(userId, id, request))
    }


    @Operation(summary = "생각 삭제")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun deleteThink(
        @AuthenticationPrincipal jwt: Jwt,
        @PathVariable id: UUID
    ) {
        val userId = UUID.fromString(jwt.subject)
        thinkService.deleteThink(userId, id)
    }
}