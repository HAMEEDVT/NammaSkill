package com.nammaskill.app.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [UserEntity::class, CourseEntity::class, ApplicationEntity::class, InterestedCandidateEntity::class, NotificationEntity::class], version = 7, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun courseDao(): CourseDao
    abstract fun applicationDao(): ApplicationDao
    abstract fun interestDao(): InterestDao
    abstract fun notificationDao(): NotificationDao
}
