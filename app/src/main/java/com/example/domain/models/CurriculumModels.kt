package com.example.domain.models

enum class ResourceCategory(val key: String, val label: String, val arabicLabel: String) {
    CURRICULUM_PROGRAMME("curriculum_programme", "Programme & Répartition", "البرنامج السنوي والتوزيع"),
    COURSE_LESSON("course_lesson", "Cours & Leçon", "دروس وشروحات"),
    SUMMARY("summary", "Résumé & Fiche de révision", "ملخصات وقواعد"),
    SCHOOL_BOOK("school_book", "Livre Scolaire 3AS", "الكتاب المدرسي"),
    TEACHER_BOOK("teacher_book", "Guide de l'Enseignant", "دليل الأستاذ"),
    EXERCISE("exercise", "Exercices d'entraînement", "تمارين وتطبيقات"),
    DEVOIR("devoir", "Devoirs surveillés", "فروض المراقبة"),
    TEST_EXAM("test_exam", "Compositions trimestrielles", "اختبارات الفصول"),
    BAC_EXAM("bac_exam", "Sujets Officiels du BAC", "مواضيع البكالوريا الرسمية"),
    CORRECTION("correction", "Corrigé & Barème Officiel", "التصحيح النموذجي وسلم التنقيط"),
    PEDAGOGICAL_RESOURCE("pedagogical_resource", "Fiches Pédagogiques", "وثائق بيداغوجية"),
    TOOL("tool", "Méthodologie & Outils", "منهجية وأدوات"),
    REFERENCE("reference", "Références & Annales", "حوليات ومراجع"),
    OTHER("other", "Autre ressource", "موارد أخرى");

    companion object {
        fun fromKey(key: String): ResourceCategory {
            return entries.find { it.key.equals(key, ignoreCase = true) } ?: OTHER
        }
    }
}

enum class CorrectionMode {
    EMBEDDED_IN_SAME_FILE,
    SEPARATE_DOCUMENT,
    NONE,
    UNKNOWN
}

data class EddirasaResource(
    val documentId: String,
    val sourceSite: String = "eddirasa",
    val sourceUrl: String,
    val sourcePageUrl: String = "https://eddirasa.com/ens-sec/3as/francais/",
    val filename: String,
    val title: String,
    val arabicTitle: String? = null,
    val subject: String = "Français",
    val level: String = "3AS",
    val branchScope: List<String> = listOf("Toutes les filières"),
    val resourceCategory: ResourceCategory,
    val term: Int? = 1, // 1, 2, 3 or null (annual)
    val academicYear: String? = "2024-2025",
    val hasCorrection: Boolean = true,
    val correctionMode: CorrectionMode = CorrectionMode.EMBEDDED_IN_SAME_FILE,
    val sha256: String? = null,
    val pageCount: Int = 1,
    val excerptText: String = "",
    val fullExtractedText: String = "",
    val curriculumMappingStatus: String = "verified"
)

data class Lesson(
    val id: String,
    val projectId: String,
    val unitId: String,
    val order: Int,
    val title: String,
    val subtitle: String,
    val arabicTitle: String,
    val objectives: List<String>,
    val grammarPoints: List<String>,
    val methodologyPoints: List<String>,
    val summaryContent: String,
    val comprehensiveCourseContent: String,
    val sampleExercises: List<LessonExercise>,
    val bacTips: List<String>,
    val commonMistakes: List<String>,
    val relatedResources: List<EddirasaResource> = emptyList()
)

data class LessonExercise(
    val id: String,
    val prompt: String,
    val source: String = "Eddirasa 3AS",
    val hint: String,
    val sampleAnswer: String,
    val bareme: String = "2 points"
)

data class ProjectUnit(
    val id: String,
    val projectId: String,
    val number: Int,
    val title: String,
    val arabicTitle: String,
    val description: String,
    val lessons: List<Lesson>
)

data class BacProject(
    val id: String,
    val number: Int,
    val code: String,
    val title: String,
    val arabicTitle: String,
    val theme: String,
    val targetBranches: List<String>,
    val description: String,
    val units: List<ProjectUnit>
)
