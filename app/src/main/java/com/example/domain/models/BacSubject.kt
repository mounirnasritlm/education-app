package com.example.domain.models

import androidx.compose.ui.graphics.Color
import com.example.ui.theme.*

enum class BacSubjectId(
    val code: String,
    val arabicName: String,
    val frenchName: String,
    val iconName: String,
    val primaryThemeColorHex: Long = 0xFF0D9488
) {
    FRENCH("FR", "اللغة الفرنسية", "Français 3AS", "menu_book", 0xFF0D9488),
    ARABIC("AR", "اللغة العربية وآدابها", "Langue Arabe", "auto_stories", 0xFF1B6B4D),
    MATH("MATH", "الرياضيات", "Mathématiques", "calculate", 0xFF2563EB),
    PHYSICS("PHYS", "العلوم الفيزيائية", "Sciences Physiques", "science", 0xFF7C3AED),
    SCIENCE("SNV", "علوم الطبيعة والحياة", "Sciences Naturelles", "biotech", 0xFF059669),
    ISLAMIC("ISLAM", "العلوم الإسلامية", "Sciences Islamiques", "mosque", 0xFFD97706),
    HISTORY_GEO("HIST_GEO", "التاريخ والجغرافيا", "Histoire & Géographie", "public", 0xFFDC2626),
    PHILOSOPHY("PHILO", "الفلسفة", "Philosophie", "psychology", 0xFF9333EA),
    ENGLISH("ENG", "اللغة الإنجليزية", "English Language", "translate", 0xFF0284C7),
    GESTION("GE", "التسيير المحاسبي والاقتصاد", "Gestion & Économie", "trending_up", 0xFFEA580C),
    TECH_ENGINEERING("TM", "التكنولوجيا والهندسة", "Génie & Technologie", "precision_manufacturing", 0xFF475569)
}

data class BacSubjectInfo(
    val id: BacSubjectId,
    val coefficientsByBranch: Map<String, Int>, // "SE" -> 2, "LP" -> 3, etc.
    val summaryDescription: String,
    val keyExamProjects: List<String>,
    val defaultTeacherWelcomeMessage: String,
    val eddirasaCategoryUrl: String
)
