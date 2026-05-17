package com.nammaskill.app.data.remote.dto

data class ApplicationDto(
    val id: Int,
    val applicationId: String,
    val courseTitle: String,
    val district: String,
    val skillCenter: String,
    val duration: String,
    val appliedDate: String,
    val status: String,
    val courseImageUrl: String? = null,
    val batchStartDate: String? = "2026-06-01",
    val centerAddress: String? = "Industrial Area, Belagavi",
    val contactNumber: String? = "+91 9876543210",
    val attendanceProgress: Float = 0f,
    val certificateStatus: String = "Not Issued",
    val timeline: List<TimelineStepDto> = emptyList(),
    val submittedDocuments: List<String> = listOf("Aadhaar Card", "SSLC Marks Card")
)

data class TimelineStepDto(
    val title: String,
    val date: String,
    val isCompleted: Boolean
)
