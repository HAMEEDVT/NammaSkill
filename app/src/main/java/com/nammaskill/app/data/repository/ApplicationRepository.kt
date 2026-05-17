package com.nammaskill.app.data.repository

import com.nammaskill.app.data.local.ApplicationDao
import com.nammaskill.app.data.local.toDto
import com.nammaskill.app.data.local.toEntity
import com.nammaskill.app.data.remote.api.ApplicationApi
import com.nammaskill.app.data.remote.dto.ApplicationDto
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.text.SimpleDateFormat
import java.util.*
import javax.inject.Inject

class ApplicationRepository @Inject constructor(
    private val api: ApplicationApi,
    private val dao: ApplicationDao,
    private val userDao: com.nammaskill.app.data.local.UserDao
) {
    fun getApplicationsFromDb(): Flow<List<ApplicationDto>> {
        return dao.getAllApplications().map { entities ->
            entities.map { it.toDto() }
        }
    }

    suspend fun refreshApplications(): Result<Unit> {
        return try {
            val applications = api.getApplications()
            dao.deleteAllApplications()
            dao.insertApplications(applications.map { it.toEntity() })
            Result.success(Unit)
        } catch (e: Exception) {
            Result.success(Unit)
        }
    }

    suspend fun applyForCourse(
        courseId: Int,
        courseTitle: String,
        district: String,
        skillCenter: String,
        duration: String,
        personalData: Map<String, String>,
        educationData: Map<String, String>,
        documents: List<String>
    ): Result<Unit> {
        return try {
            val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
            val currentDate = sdf.format(Date())
            val randomId = (1000..9999).random()
            
            val newApp = ApplicationDto(
                id = randomId,
                applicationId = "NSK$randomId",
                courseTitle = courseTitle,
                district = district,
                skillCenter = skillCenter,
                duration = duration,
                appliedDate = currentDate,
                status = "Pending",
                submittedDocuments = documents
            )
            
            // Save to local DB so it shows up in the tab immediately
            dao.insertApplications(listOf(newApp.toEntity()))
            
            // Update user application count locally for demonstration
            userDao.getLoggedInUser()?.let { user ->
                userDao.insertUser(user.copy(applications = user.applications + 1))
            }
            
            // In a real app, we would call an API here:
            // api.submitApplication(courseId, personalData, educationData, documents)
            
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getApplicationById(id: Int): Result<ApplicationDto> {
        return try {
            val app = api.getApplicationById(id)
            Result.success(app)
        } catch (e: Exception) {
            val mockApp = getApplicationsFromDbMock().find { it.id == id }
            if (mockApp != null) Result.success(mockApp) else Result.failure(e)
        }
    }

    fun getApplicationsFromDbMock(): List<ApplicationDto> {
        return listOf(
            ApplicationDto(1, "NSK202501", "Mobile Repair Technician", "Belagavi", "Govt Skill Center", "3 Months", "2026-05-10", "Approved", null),
            ApplicationDto(2, "NSK202502", "Electrician Technician", "Dharwad", "Hubli Tech Center", "6 Months", "2026-05-12", "Pending", null)
        )
    }
}
