package com.nammaskill.app.data.remote.api

import com.nammaskill.app.data.remote.dto.CourseDetailsDto
import retrofit2.http.GET
import retrofit2.http.Path

interface CourseDetailsApi {
    @GET("course/{id}")
    suspend fun getCourseDetails(@Path("id") id: Int): CourseDetailsDto
}
