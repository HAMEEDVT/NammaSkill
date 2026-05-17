package com.nammaskill.app.data.remote.api

import com.nammaskill.app.data.remote.dto.UserProfileDto
import retrofit2.http.GET

interface ProfileApi {
    @GET("profile")
    suspend fun getProfile(): UserProfileDto
}
