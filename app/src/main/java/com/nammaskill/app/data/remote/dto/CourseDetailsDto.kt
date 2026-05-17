package com.nammaskill.app.data.remote.dto

data class CourseDetailsDto(
    val id: Int,
    val title: String,
    val category: String,
    val duration: String,
    val eligibility: String,
    val fees: String = "Free",
    val district: String,
    val skillCenter: String,
    val centerAddress: String = "Main Road, Industrial Area",
    val language: String = "Kannada, English",
    val batchTiming: String = "10 AM - 4 PM",
    val startDate: String = "1st June 2026",
    val lastDateToApply: String = "25th May 2026",
    val description: String,
    val seats: Int,
    val jobGuaranteed: Boolean,
    val trainer: String,
    val trainerExp: String = "10+ Years",
    val trainerQual: String = "Master Technician",
    val trainerImage: String? = null,
    val studentsTrained: Int = 1200,
    val placementRate: String = "92%",
    val avgSalary: String = "₹18,000 - ₹25,000",
    val skills: List<String> = listOf("Safety", "Tools", "Troubleshooting", "Repair"),
    val reviews: List<ReviewDto> = emptyList(),
    val similarCourses: List<CourseDto> = emptyList()
)

data class ReviewDto(
    val id: Int,
    val userName: String,
    val rating: Float,
    val comment: String,
    val userImage: String? = null
)
