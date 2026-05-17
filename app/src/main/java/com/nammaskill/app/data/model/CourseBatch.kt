package com.nammaskill.app.data.model

import com.google.firebase.Timestamp

data class CourseBatch(
    val batchId: String = "",
    val courseName: String = "",
    val category: String = "",
    val district: String = "",
    val skillCenterName: String = "",
    val trainerName: String = "",
    val duration: String = "",
    val eligibility: String = "",
    val seatsAvailable: Int = 0,
    val totalSeats: Int = 0,
    val batchStartDate: String = "",
    val lastDateToApply: String = "",
    val batchTiming: String = "",
    val fees: String = "",
    val language: String = "",
    val jobGuaranteed: Boolean = false,
    val placementPercentage: String = "",
    val imageUrl: String = "",
    val description: String = "",
    val createdAt: Timestamp = Timestamp.now()
)
