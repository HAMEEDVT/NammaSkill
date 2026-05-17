package com.nammaskill.app.data.repository

import com.nammaskill.app.data.local.InterestDao
import com.nammaskill.app.data.local.InterestedCandidateEntity
import com.nammaskill.app.data.local.UserDao
import com.nammaskill.app.data.remote.api.InterestApi
import com.nammaskill.app.data.remote.dto.InterestRequestDto
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import javax.inject.Inject

class InterestRepository @Inject constructor(
    private val api: InterestApi,
    private val dao: InterestDao,
    private val userDao: UserDao
) {
    fun getAllInterests(): Flow<List<InterestedCandidateEntity>> = dao.getAllInterests()

    suspend fun submitInterest(courseName: String, skillCenter: String): Result<String> {
        return try {
            val user = userDao.getLoggedInUser() ?: return Result.failure(Exception("User not logged in"))
            
            val requestDto = InterestRequestDto(
                name = user.name,
                phone = user.phone,
                email = user.email,
                course = courseName,
                district = user.district,
                qualification = "12th Pass", // Mock or from user profile if available
                skillCenter = skillCenter
            )

            // Real-time API call
            // val response = api.postInterestPing(requestDto)
            
            // For demo, we simulate success and save to Room
            val entity = InterestedCandidateEntity(
                userName = user.name,
                phoneNumber = user.phone,
                email = user.email,
                district = user.district,
                qualification = "12th Pass",
                courseName = courseName,
                skillCenter = skillCenter,
                requestDate = System.currentTimeMillis(),
                trainerMessage = "Trainer will contact you soon"
            )
            
            dao.insertInterest(entity)
            Result.success("Interest Registered Successfully")
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
