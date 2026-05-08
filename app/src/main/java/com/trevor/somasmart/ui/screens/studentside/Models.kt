package com.trevor.somasmart.ui.screens.studentside

import androidx.compose.ui.graphics.Color

data class UserProfile(
    val uid: String = "",
    val fullName: String = "",
    val email: String = "",
    val role: String = "Student",
    val country: String = "United Kingdom",
    val primaryCurriculum: String = "Cambridge A-Levels",
    val secondaryCurriculum: String = "ACCA Professional",
    val downloadedCount: Int = 18,
    val subjectsCount: Int = 6,
    val daysActive: Int = 52,
    val streak: Int = 5,
    val storageUsedMb: Float = 38.4f,
    val storageLimitMb: Float = 500f
)

data class Paper(
    val id: String = "",
    val title: String = "",
    val subtitle: String = "",
    val countryCode: String = "UK",
    val level: String = "A-Level",
    val year: String = "2023",
    val format: String = "PDF",
    val size: String = "3.2MB",
    val curriculum: String = "A-Levels",
    val category: String = "High School",
    val color: Color = Color(0xFF3DDC84)
)

data class LevelCategory(
    val title: String,
    val icon: String,
    val color: Color,
    val description: String
)

data class Curriculum(
    val name: String,
    val flag: String? = null
)
