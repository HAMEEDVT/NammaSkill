package com.nammaskill.app.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "courses")
data class CourseEntity(
    @PrimaryKey val id: Int,
    val title: String,
    val description: String,
    val category: String,
    val duration: String,
    val eligibility: String,
    val district: String,
    val seats: Int,
    val imageUrl: String?,
    val centerName: String?,
    val isSaved: Boolean = false
)
