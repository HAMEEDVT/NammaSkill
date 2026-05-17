package com.nammaskill.app.data.remote.dto

data class CourseDto(
    val id: Int,
    val title: String,
    val description: String,
    val category: String,
    val duration: String,
    val eligibility: String,
    val district: String,
    val seats: Int,
    val image_url: String?,
    val center_name: String?,
    val is_job_guaranteed: Boolean = false
)
