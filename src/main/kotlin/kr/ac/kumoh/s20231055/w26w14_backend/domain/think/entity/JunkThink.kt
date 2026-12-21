package kr.ac.kumoh.s20231055.w26w14_backend.domain.think.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.OffsetDateTime
import java.util.UUID

@Entity
@Table(name = "thinks2")
class Junkthink(
    @Id
    val id: UUID = UUID.randomUUID(),
    val createdAt: OffsetDateTime = OffsetDateTime.now(),
    val userId: UUID,
    var title: String,
    var thinkname: String,
    var rate: Int,

    @Column(columnDefinition = "TEXT")
    var descriptionText: String,

    @Column(columnDefinition = "TEXT")
    var imageUrl: String
)