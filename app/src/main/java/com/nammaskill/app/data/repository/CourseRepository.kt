package com.nammaskill.app.data.repository

import com.nammaskill.app.data.local.CourseDao
import com.nammaskill.app.data.local.CourseEntity
import com.nammaskill.app.data.remote.api.CourseApi
import com.nammaskill.app.data.remote.dto.CourseDto
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import javax.inject.Inject

class CourseRepository @Inject constructor(
    private val api: CourseApi,
    private val courseDao: CourseDao
) {
    fun getAllCourses(): Flow<List<CourseEntity>> {
        return courseDao.getAllCourses()
    }

    suspend fun refreshCourses(): Result<Unit> {
        return try {
            // Keep track of which courses are currently saved before clearing
            val currentlySavedIds = courseDao.getSavedCourses().first().map { it.id }.toSet()
            
            // Since we are using a mock API, let's provide some hardcoded data 
            // to ensure the UI has content even if the API is not reachable.
            val mockCourses = listOf(
                CourseEntity(
                    id = 1,
                    title = "Electrician Technician",
                    description = "Comprehensive training in electrical wiring and maintenance.",
                    category = "Electrician",
                    duration = "6 Months",
                    eligibility = "10th Pass",
                    district = "Bangalore",
                    seats = 20,
                    imageUrl = "https://images.unsplash.com/photo-1621905251189-08b45d6a269e?q=80&w=400",
                    centerName = "KSDC Bangalore",
                    isSaved = currentlySavedIds.contains(1)
                ),
                CourseEntity(
                    id = 2,
                    title = "Mobile Repair Technician",
                    description = "Learn to repair all types of mobile phones and tablets.",
                    category = "Mobile Repair",
                    duration = "3 Months",
                    eligibility = "10th Pass",
                    district = "Mysore",
                    seats = 15,
                    imageUrl = "https://images.unsplash.com/photo-1512428559087-560fa5ceab42?q=80&w=400",
                    centerName = "Skill Hub Mysore",
                    isSaved = currentlySavedIds.contains(2)
                ),
                CourseEntity(
                    id = 3,
                    title = "Welding & Fabrication",
                    description = "Industrial welding techniques and metal fabrication skills.",
                    category = "Welding",
                    duration = "6 Months",
                    eligibility = "8th Pass",
                    district = "Hubli",
                    seats = 25,
                    imageUrl = "https://images.unsplash.com/photo-1504328345606-18bbc8c9d7d1?q=80&w=400",
                    centerName = "Industrial Center Hubli",
                    isSaved = currentlySavedIds.contains(3)
                ),
                CourseEntity(
                    id = 4,
                    title = "Tailoring & Fashion Design",
                    description = "Master the art of garment construction and design.",
                    category = "Sewing",
                    duration = "4 Months",
                    eligibility = "None",
                    district = "Dharwad",
                    seats = 30,
                    imageUrl = "https://images.unsplash.com/photo-1524234107056-1c1f48f64ab8?q=80&w=400",
                    centerName = "Women's Skill Center",
                    isSaved = currentlySavedIds.contains(4)
                ),
                CourseEntity(
                    id = 5,
                    title = "Basic Computer Skills",
                    description = "Introduction to computers, OS, and office productivity tools.",
                    category = "Coding",
                    duration = "2 Months",
                    eligibility = "10th Pass",
                    district = "Mangalore",
                    seats = 40,
                    imageUrl = "https://images.unsplash.com/photo-1498050108023-c5249f4df085?q=80&w=400",
                    centerName = "Digital Hub Mangalore",
                    isSaved = currentlySavedIds.contains(5)
                ),
                CourseEntity(
                    id = 6,
                    title = "Java Programming Basics",
                    description = "Learn the fundamentals of Java programming language.",
                    category = "Coding",
                    duration = "4 Months",
                    eligibility = "12th Pass",
                    district = "Bangalore",
                    seats = 20,
                    imageUrl = "https://images.unsplash.com/photo-1517694712202-14dd9538aa97?q=80&w=400",
                    centerName = "KSDC Tech Hub",
                    isSaved = currentlySavedIds.contains(6)
                ),
                CourseEntity(
                    id = 7,
                    title = "Digital Marketing",
                    description = "Strategies for SEO, SEM, and social media marketing.",
                    category = "Marketing",
                    duration = "3 Months",
                    eligibility = "Graduate",
                    district = "Bangalore",
                    seats = 30,
                    imageUrl = "https://images.unsplash.com/photo-1460925895917-afdab827c52f?q=80&w=400",
                    centerName = "Global Skill Center",
                    isSaved = currentlySavedIds.contains(7)
                ),
                CourseEntity(
                    id = 8,
                    title = "Solar Panel Technician",
                    description = "Installation and maintenance of solar photovoltaic systems.",
                    category = "Electrician",
                    duration = "4 Months",
                    eligibility = "10th Pass",
                    district = "Tumkur",
                    seats = 15,
                    imageUrl = "https://images.unsplash.com/photo-1508514177221-188b1cf16e9d?q=80&w=400",
                    centerName = "Green Energy Center",
                    isSaved = currentlySavedIds.contains(8)
                ),
                CourseEntity(
                    id = 9,
                    title = "Plumbing Technician",
                    description = "Domestic and industrial plumbing installation and repair.",
                    category = "Plumbing",
                    duration = "3 Months",
                    eligibility = "8th Pass",
                    district = "Belgaum",
                    seats = 20,
                    imageUrl = "https://images.unsplash.com/photo-1504148455328-c376907d081c?q=80&w=400",
                    centerName = "ITI Belgaum",
                    isSaved = currentlySavedIds.contains(9)
                ),
                CourseEntity(
                    id = 10,
                    title = "Computer Hardware & Networking",
                    description = "Troubleshooting hardware and managing network systems.",
                    category = "Coding",
                    duration = "6 Months",
                    eligibility = "10th Pass",
                    district = "Gulbarga",
                    seats = 20,
                    imageUrl = "https://images.unsplash.com/photo-1544197150-b99a580bb7a8?q=80&w=400",
                    centerName = "Tech Center Gulbarga",
                    isSaved = currentlySavedIds.contains(10)
                ),
                CourseEntity(
                    id = 11,
                    title = "Beautician Course",
                    description = "Professional training in makeup, hair, and skincare.",
                    category = "Beauty & Wellness",
                    duration = "4 Months",
                    eligibility = "10th Pass",
                    district = "Bangalore",
                    seats = 25,
                    imageUrl = "https://images.unsplash.com/photo-1560066984-138dadb4c035?q=80&w=400",
                    centerName = "Glamour Skill Hub",
                    isSaved = currentlySavedIds.contains(11)
                ),
                CourseEntity(
                    id = 12,
                    title = "Data Entry Operator",
                    description = "Improving typing speed and data management skills.",
                    category = "Coding",
                    duration = "2 Months",
                    eligibility = "10th Pass",
                    district = "Bellary",
                    seats = 50,
                    imageUrl = "https://images.unsplash.com/photo-1555066931-4365d14bab8c?q=80&w=400",
                    centerName = "Bellary Skill Center",
                    isSaved = currentlySavedIds.contains(12)
                ),
                CourseEntity(
                    id = 13,
                    title = "Tally with GST",
                    description = "Advanced accounting using Tally ERP with GST training.",
                    category = "Commerce",
                    duration = "3 Months",
                    eligibility = "12th Pass (Commerce)",
                    district = "Shimoga",
                    seats = 30,
                    imageUrl = "https://images.unsplash.com/photo-1554224155-6726b3ff858f?q=80&w=400",
                    centerName = "Accountants Hub",
                    isSaved = currentlySavedIds.contains(13)
                ),
                CourseEntity(
                    id = 14,
                    title = "Entrepreneurship Training",
                    description = "Learn how to start and manage your own small business.",
                    category = "Business",
                    duration = "2 Months",
                    eligibility = "Any Degree",
                    district = "Udupi",
                    seats = 20,
                    imageUrl = "https://images.unsplash.com/photo-1519389950473-47ba0277781c?q=80&w=400",
                    centerName = "Udupi Startup Cell",
                    isSaved = currentlySavedIds.contains(14)
                ),
                CourseEntity(
                    id = 15,
                    title = "Spoken English & Communication",
                    description = "Develop fluency in English and professional communication.",
                    category = "Language",
                    duration = "3 Months",
                    eligibility = "10th Pass",
                    district = "Hassan",
                    seats = 40,
                    imageUrl = "https://images.unsplash.com/photo-1456513080510-7bf3a84b82f8?q=80&w=400",
                    centerName = "Language Lab Hassan",
                    isSaved = currentlySavedIds.contains(15)
                )
            )
            
            courseDao.clearAll()
            courseDao.insertAll(mockCourses)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun toggleSaveCourse(courseId: Int, isSaved: Boolean) {
        courseDao.toggleSaveCourse(courseId, isSaved)
    }

    fun getSavedCourses(): Flow<List<CourseEntity>> = courseDao.getSavedCourses()

    private fun CourseDto.toEntity(): CourseEntity {
        return CourseEntity(
            id = id,
            title = title,
            description = description,
            category = category,
            duration = duration,
            eligibility = eligibility,
            district = district,
            seats = seats,
            imageUrl = image_url,
            centerName = center_name
        )
    }
}
