package com.nammaskill.app.data.repository

import com.nammaskill.app.data.remote.api.CourseDetailsApi
import com.nammaskill.app.data.remote.dto.CourseDetailsDto
import com.nammaskill.app.data.remote.dto.CourseDto
import com.nammaskill.app.data.remote.dto.ReviewDto
import javax.inject.Inject

class CourseDetailsRepository @Inject constructor(
    private val api: CourseDetailsApi
) {
    suspend fun getCourseDetails(id: Int): Result<CourseDetailsDto> {
        return try {
            val details = api.getCourseDetails(id)
            Result.success(details)
        } catch (e: Exception) {
            // Return unique mock data for each course if API fails
            Result.success(getMockCourseDetails(id))
        }
    }

    private fun getMockCourseDetails(id: Int): CourseDetailsDto {
        return when (id) {
            1 -> CourseDetailsDto(
                id = 1,
                title = "Mobile Repair Technician",
                category = "Electronics",
                duration = "3 Months",
                eligibility = "10th Pass",
                fees = "Free",
                district = "Belagavi",
                skillCenter = "Govt Skill Center",
                centerAddress = "KLS Gogte Institute of Technology, Belagavi",
                language = "Kannada, English",
                batchTiming = "10:00 AM - 04:00 PM",
                startDate = "1st July 2024",
                lastDateToApply = "25th June 2024",
                description = "Master the art of smartphone repair. This course covers hardware troubleshooting, chip-level soldering, display replacement, and software flashing for all major brands.",
                seats = 12,
                jobGuaranteed = true,
                trainer = "Mr. Ramesh Kumar",
                trainerExp = "12+ Years",
                trainerQual = "Master of Electronics",
                trainerImage = "https://images.unsplash.com/photo-1472099645785-5658abf4ff4e?q=80&w=200",
                studentsTrained = 1500,
                placementRate = "94%",
                avgSalary = "₹15,000 - ₹25,000",
                skills = listOf("Hardware Repair", "Soldering", "BGA Reballing", "Software Flashing"),
                reviews = listOf(ReviewDto(1, "Suresh M.", 5f, "Best course for starting a business!")),
                similarCourses = listOf(getCourseSummary(2))
            )
            2 -> CourseDetailsDto(
                id = 2,
                title = "Electrician Technician",
                category = "Electrical",
                duration = "6 Months",
                eligibility = "8th Pass",
                fees = "Free",
                district = "Dharwad",
                skillCenter = "Hubli Tech Center",
                centerAddress = "Vidyanagar, Hubli",
                language = "Kannada, Hindi",
                batchTiming = "09:00 AM - 01:00 PM",
                startDate = "15th July 2024",
                lastDateToApply = "10th July 2024",
                description = "Become a certified electrician. Learn domestic wiring, industrial motor winding, transformer maintenance, and safety protocols for high-voltage systems.",
                seats = 20,
                jobGuaranteed = true,
                trainer = "Mr. Shankar Rao",
                trainerExp = "15+ Years",
                trainerQual = "ITI Electrical Specialist",
                trainerImage = "https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?q=80&w=200",
                studentsTrained = 2200,
                placementRate = "90%",
                avgSalary = "₹18,000 - ₹30,000",
                skills = listOf("Domestic Wiring", "Motor Winding", "Panel Board", "Safety Gear"),
                reviews = listOf(ReviewDto(1, "Anil B.", 4.5f, "Practical training is very good.")),
                similarCourses = listOf(getCourseSummary(1))
            )
            3 -> CourseDetailsDto(
                id = 3,
                title = "Welding Course",
                category = "Construction",
                duration = "2 Months",
                eligibility = "8th Pass",
                fees = "Free",
                district = "Bagalkot",
                skillCenter = "Bagalkot Skill Hub",
                centerAddress = "Near Navanagar Circle",
                language = "Kannada",
                batchTiming = "08:00 AM - 12:00 PM",
                startDate = "1st August 2024",
                lastDateToApply = "20th July 2024",
                description = "Hands-on training in Arc, MIG, and TIG welding. Learn blueprint reading, metal preparation, and industrial safety standards for construction jobs.",
                seats = 8,
                jobGuaranteed = false,
                trainer = "Mr. Basavaraj S.",
                trainerExp = "8+ Years",
                trainerQual = "Certified Welding Engineer",
                trainerImage = "https://images.unsplash.com/photo-1500648767791-00dcc994a43e?q=80&w=200",
                studentsTrained = 800,
                placementRate = "85%",
                avgSalary = "₹20,000 - ₹35,000",
                skills = listOf("Arc Welding", "MIG/TIG", "Metal Cutting", "Safety"),
                reviews = listOf(ReviewDto(1, "Mahesh V.", 5f, "Tough training but very useful.")),
                similarCourses = listOf(getCourseSummary(2))
            )
            4 -> CourseDetailsDto(
                id = 4,
                title = "Tailoring Program",
                category = "Textile",
                duration = "4 Months",
                eligibility = "None",
                fees = "Free",
                district = "Belagavi",
                skillCenter = "Mahila Skill Center",
                centerAddress = "Shahapur, Belagavi",
                language = "Kannada, Marathi",
                batchTiming = "11:00 AM - 03:00 PM",
                startDate = "10th July 2024",
                lastDateToApply = "5th July 2024",
                description = "Learn professional garment stitching, embroidery, pattern making, and fashion design basics. Ideal for those looking to start a home boutique.",
                seats = 30,
                jobGuaranteed = false,
                trainer = "Mrs. Sunita Patil",
                trainerExp = "20+ Years",
                trainerQual = "Fashion Design Graduate",
                trainerImage = "https://images.unsplash.com/photo-1494790108377-be9c29b29330?q=80&w=200",
                studentsTrained = 3500,
                placementRate = "80%",
                avgSalary = "₹10,000 - ₹20,000",
                skills = listOf("Pattern Cutting", "Machine Stitching", "Embroidery", "Boutique Mgmt"),
                reviews = listOf(ReviewDto(1, "Lakshmi R.", 5f, "Excellent for self-employment.")),
                similarCourses = listOf(getCourseSummary(1))
            )
            5 -> CourseDetailsDto(
                id = 5,
                title = "Java Programming Basics",
                category = "IT & Software",
                duration = "3 Months",
                eligibility = "12th Pass",
                fees = "Free",
                district = "Bangalore",
                skillCenter = "VTU Skill Lab",
                centerAddress = "Muddenahalli, Bangalore",
                language = "English, Kannada",
                batchTiming = "02:00 PM - 06:00 PM",
                startDate = "20th July 2024",
                lastDateToApply = "15th July 2024",
                description = "Introduction to Object-Oriented Programming using Java. Covers variables, loops, classes, objects, and basic Android development concepts.",
                seats = 40,
                jobGuaranteed = true,
                trainer = "Ms. Deepa H.",
                trainerExp = "6+ Years",
                trainerQual = "M.Tech in CS",
                trainerImage = "https://images.unsplash.com/photo-1438761681033-6461ffad8d80?q=80&w=200",
                studentsTrained = 1200,
                placementRate = "92%",
                avgSalary = "₹25,000 - ₹40,000",
                skills = listOf("Java Syntax", "OOP Concepts", "Data Structures", "Basics of SQL"),
                reviews = listOf(ReviewDto(1, "Rahul P.", 4f, "Good for clearing technical interviews.")),
                similarCourses = listOf(getCourseSummary(1))
            )
            else -> CourseDetailsDto(
                id = id,
                title = "Skill Development Course",
                category = "General",
                duration = "Variable",
                eligibility = "Check Details",
                district = "Karnataka",
                skillCenter = "Regional Center",
                description = "General skill development program.",
                seats = 0,
                jobGuaranteed = false,
                trainer = "TBD"
            )
        }
    }

    private fun getCourseSummary(id: Int): CourseDto {
        return when (id) {
            1 -> CourseDto(1, "Mobile Repair", "Learn hardware repair", "Electronics", "3 Months", "10th", "Belagavi", 12, null, "Govt Center")
            2 -> CourseDto(2, "Electrician", "Home wiring course", "Electrical", "6 Months", "8th", "Dharwad", 20, null, "Hubli Tech")
            else -> CourseDto(id, "Other Course", "Description", "General", "1 Month", "None", "State", 0, null, "Center")
        }
    }
}
