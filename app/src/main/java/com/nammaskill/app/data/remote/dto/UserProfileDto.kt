package com.nammaskill.app.data.remote.dto

data class UserProfileDto(
    val name: String,
    val email: String,
    val phone: String,
    val district: String,
    val qualification: String,
    val collegeName: String = "",
    val passingYear: String = "",
    val percentage: String = "",
    val skillInterest: String,
    val completedCourses: Int,
    val applications: Int,
    val profileImage: String? = null
)
