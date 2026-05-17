package com.nammaskill.app.data.remote.dto

data class InterestRequestDto(
    val name: String,
    val phone: String,
    val email: String,
    val course: String,
    val district: String,
    val qualification: String,
    val skillCenter: String
)

data class InterestResponseDto(
    val success: Boolean,
    val message: String
)
