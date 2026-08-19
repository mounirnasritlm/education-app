package com.example.domain.models

enum class EddirasaCategory(
    val arabicTitle: String,
    val frenchTitle: String,
    val iconName: String
) {
    EXAMS("فروض واختبارات الفصول", "Devoirs & Examens Trimestriels", "quiz"),
    LESSONS("دروس وملخصات شاملة", "Cours & Résumés Détaillés", "menu_book"),
    BOOKS("كتب خارجية ومراجع رسمية", "Manuels & Références Scolaires", "library_books"),
    TOOLS("منهجيات وسلاسل تمارين", "Méthodologies & Fiches d'Outils", "build"),
    OTHER("حوليات وموارد إضافية", "Annales BAC & Ressources Diverses", "folder_special")
}

data class EddirasaDocument(
    val id: String,
    val category: EddirasaCategory,
    val subject: BacSubjectId = BacSubjectId.FRENCH,
    val titleArabic: String,
    val titleFrench: String,
    val trimester: Int? = null, // 1, 2, 3 (for exams)
    val authorOrSource: String = "eddirasa.com (3AS)",
    val pageCount: Int,
    val fileSizeFormatted: String,
    val pdfUrl: String,
    val fullTextContent: String, // Full text extracted for in-app viewer and AI teacher context
    val keySummaryPoints: List<String>,
    val targetBranches: List<String> = listOf("SE", "M", "TM", "GE", "LP", "LE"),
    var isDownloadedOffline: Boolean = false
)
