package com.nammaskill.app.data.remote.api

import com.nammaskill.app.data.remote.dto.InterestRequestDto
import com.nammaskill.app.data.remote.dto.InterestResponseDto
import retrofit2.http.Body
import retrofit2.http.POST

interface InterestApi {
    @POST("interest-ping")
    suspend fun postInterestPing(@Body request: InterestRequestDto): InterestResponseDto
}
