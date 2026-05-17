package com.nammaskill.app.data.repository

import com.nammaskill.app.data.local.UserDao
import com.nammaskill.app.data.local.UserEntity
import com.nammaskill.app.data.remote.api.ProfileApi
import com.nammaskill.app.data.remote.dto.UserProfileDto
import javax.inject.Inject

class ProfileRepository @Inject constructor(
    private val api: ProfileApi,
    private val userDao: UserDao
) {
    suspend fun getProfile(): Result<UserEntity> {
        return try {
            val loggedInUser = userDao.getLoggedInUser() 
            if (loggedInUser == null) return Result.failure(Exception("Not logged in"))
            
            // Try to refresh from remote
            val dto = api.getProfile()
            val updatedUser = loggedInUser.copy(
                name = dto.name,
                email = dto.email,
                phone = dto.phone,
                district = dto.district,
                qualification = dto.qualification,
                collegeName = dto.collegeName,
                passingYear = dto.passingYear,
                percentage = dto.percentage,
                skillInterest = dto.skillInterest,
                completedCourses = dto.completedCourses,
                applications = dto.applications,
                profileImage = dto.profileImage
            )
            userDao.insertUser(updatedUser)
            Result.success(updatedUser)
        } catch (e: Exception) {
            // Fallback to local
            val user = userDao.getLoggedInUser()
            if (user != null) Result.success(user)
            else Result.failure(e)
        }
    }

    suspend fun updateProfile(user: UserEntity) {
        userDao.insertUser(user)
        // Ideally also call remote update API
    }

    suspend fun logout() {
        userDao.logoutAllUsers()
    }
}
