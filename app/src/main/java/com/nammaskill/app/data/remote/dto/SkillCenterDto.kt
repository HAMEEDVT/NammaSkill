package com.nammaskill.app.data.remote.dto

data class SkillCenterDto(
    val id: Int,
    val name: String,
    val district: String,
    val address: String,
    val latitude: Double,
    val longitude: Double,
    val contact: String,
    val courses: List<String>,
    val rating: Float = 4.5f,
    val workingHours: String = "9:00 AM - 6:00 PM"
)
