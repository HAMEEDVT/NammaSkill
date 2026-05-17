package com.nammaskill.app.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.nammaskill.app.data.remote.dto.ApplicationDto

@Entity(tableName = "applications")
data class ApplicationEntity(
    @PrimaryKey val id: Int,
    val applicationId: String,
    val courseTitle: String,
    val district: String,
    val skillCenter: String,
    val duration: String,
    val appliedDate: String,
    val status: String,
    val courseImageUrl: String?
)

fun ApplicationEntity.toDto() = ApplicationDto(
    id = id,
    applicationId = applicationId,
    courseTitle = courseTitle,
    district = district,
    skillCenter = skillCenter,
    duration = duration,
    appliedDate = appliedDate,
    status = status,
    courseImageUrl = courseImageUrl
)

fun ApplicationDto.toEntity() = ApplicationEntity(
    id = id,
    applicationId = applicationId,
    courseTitle = courseTitle,
    district = district,
    skillCenter = skillCenter,
    duration = duration,
    appliedDate = appliedDate,
    status = status,
    courseImageUrl = courseImageUrl
)
