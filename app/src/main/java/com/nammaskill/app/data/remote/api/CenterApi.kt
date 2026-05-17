package com.nammaskill.app.data.remote.api

import com.nammaskill.app.data.remote.dto.SkillCenterDto
import retrofit2.http.GET

interface CenterApi {
    @GET("skill-centers")
    suspend fun getSkillCenters(): List<SkillCenterDto>
}
