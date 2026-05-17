package com.nammaskill.app.data.repository

import com.nammaskill.app.data.remote.api.CenterApi
import com.nammaskill.app.data.remote.dto.SkillCenterDto
import javax.inject.Inject

class CenterRepository @Inject constructor(
    private val api: CenterApi
) {
    suspend fun getSkillCenters(): Result<List<SkillCenterDto>> {
        return try {
            val centers = api.getSkillCenters()
            Result.success(centers)
        } catch (e: Exception) {
            Result.success(getMockSkillCenters())
        }
    }

    private fun getMockSkillCenters(): List<SkillCenterDto> {
        return listOf(
            SkillCenterDto(
                id = 1,
                name = "Karnataka Skill Development Center",
                district = "Bengaluru",
                address = "Bannerghatta Road, Bengaluru",
                latitude = 12.9716,
                longitude = 77.5946,
                contact = "080-23456789",
                courses = listOf("Coding", "Digital Marketing", "Business")
            ),
            SkillCenterDto(
                id = 2,
                name = "Government ITI Belagavi",
                district = "Belagavi",
                address = "Majgaon, Belagavi",
                latitude = 15.8497,
                longitude = 74.4977,
                contact = "0831-2401234",
                courses = listOf("Electrician", "Welding", "Plumbing")
            ),
            SkillCenterDto(
                id = 3,
                name = "Skill India Center Hubballi",
                district = "Dharwad",
                address = "Vidya Nagar, Hubballi",
                latitude = 15.3647,
                longitude = 75.1240,
                contact = "0836-2233445",
                courses = listOf("Mobile Repair", "Tailoring", "Beautician")
            ),
            SkillCenterDto(
                id = 4,
                name = "District Vocational Center Dharwad",
                district = "Dharwad",
                address = "Near Court, Dharwad",
                latitude = 15.4589,
                longitude = 75.0078,
                contact = "0836-2445566",
                courses = listOf("Solar Technician", "Electrician", "Coding")
            ),
            SkillCenterDto(
                id = 5,
                name = "PMKVY Training Center Mysore",
                district = "Mysuru",
                address = "Hebbal Industrial Area, Mysuru",
                latitude = 12.2958,
                longitude = 76.6394,
                contact = "0821-2512345",
                courses = listOf("Tailoring", "Beautician", "Mobile Repair")
            ),
            SkillCenterDto(
                id = 6,
                name = "Government Skill Center Mangalore",
                district = "Dakshina Kannada",
                address = "Hampankatta, Mangalore",
                latitude = 12.8706,
                longitude = 74.8427,
                contact = "0824-2421234",
                courses = listOf("Welding", "Plumbing", "Electrician")
            )
        )
    }
}
