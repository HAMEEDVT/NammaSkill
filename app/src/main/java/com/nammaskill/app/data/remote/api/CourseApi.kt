package com.nammaskill.app.data.remote.api

import com.nammaskill.app.data.remote.dto.CourseDto
import retrofit2.http.GET

interface CourseApi {
    @GET("courses")
    suspend fun getCourses(): List<CourseDto>

    companion object {
        const val BASE_URL = "https://api.nammaskill.com/" // Mock URL
    }
}
