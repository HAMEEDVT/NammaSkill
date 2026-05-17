package com.nammaskill.app.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "notifications")
data class NotificationEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val notificationId: String,
    val title: String,
    val message: String,
    val courseName: String?,
    val district: String?,
    val notificationType: String, // NEW_BATCH, APPLICATION_UPDATE, etc.
    val timestamp: Long,
    val isRead: Boolean = false
)
