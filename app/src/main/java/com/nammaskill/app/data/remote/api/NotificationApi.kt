package com.nammaskill.app.data.remote.api

import retrofit2.http.Body
import retrofit2.http.POST

data class TokenRequest(val token: String, val userId: String)

interface NotificationApi {
    @POST("notifications/register-token")
    suspend fun registerToken(@Body request: TokenRequest): Result<Unit>
}
