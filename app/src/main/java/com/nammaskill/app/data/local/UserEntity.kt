package com.nammaskill.app.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val email: String,
    val phone: String,
    val district: String,
    val password: String = "",
    val otp: String? = null,
    val isLoggedIn: Boolean = false,
    val qualification: String = "",
    val collegeName: String = "",
    val passingYear: String = "",
    val percentage: String = "",
    val skillInterest: String = "",
    val completedCourses: Int = 0,
    val applications: Int = 0,
    val profileImage: String? = null
)
