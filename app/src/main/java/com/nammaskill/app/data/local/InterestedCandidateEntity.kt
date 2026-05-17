package com.nammaskill.app.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "interest_pings")
data class InterestedCandidateEntity(
    @PrimaryKey(autoGenerate = true) val requestId: Int = 0,
    val userName: String,
    val phoneNumber: String,
    val email: String,
    val district: String,
    val qualification: String,
    val courseName: String,
    val skillCenter: String,
    val requestDate: Long, // Timestamp
    val status: String = "Pending Callback",
    val trainerMessage: String? = null
)
