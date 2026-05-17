package com.nammaskill.app.data.remote.api

import com.nammaskill.app.data.remote.dto.ApplicationDto
import retrofit2.http.GET
import retrofit2.http.Path

interface ApplicationApi {
    @GET("applications")
    suspend fun getApplications(): List<ApplicationDto>

    @GET("applications/{id}")
    suspend fun getApplicationById(@Path("id") id: Int): ApplicationDto
}
