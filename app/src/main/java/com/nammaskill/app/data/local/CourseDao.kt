package com.nammaskill.app.data.local

import androidx.room.*
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface CourseDao {
    // Collect courses as a Flow for Jetpack Compose UI to react instantly
    @Query("SELECT * FROM courses")
    fun getAllCourses(): Flow<List<CourseEntity>>

    // Filter courses locally
    @Query("SELECT * FROM courses WHERE category = :category")
    fun getCoursesByCategory(category: String): Flow<List<CourseEntity>>

    // Cache remote courses into the local database
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(courses: List<CourseEntity>)

    // Wipe out the local db if the user logs out or needs a fresh refresh
    @Query("DELETE FROM courses")
    suspend fun clearAll()

    @Query("UPDATE courses SET isSaved = :isSaved WHERE id = :courseId")
    suspend fun toggleSaveCourse(courseId: Int, isSaved: Boolean)

    @Query("SELECT * FROM courses WHERE isSaved = 1")
    fun getSavedCourses(): Flow<List<CourseEntity>>
}