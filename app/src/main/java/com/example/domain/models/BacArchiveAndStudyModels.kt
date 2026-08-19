package com.example.domain.models

data class BacArchiveSubject(
    val id: String,
    val year: Int,
    val session: String = "Session Normale", // Normale / Rattrapage
    val branchCode: String, // SE, M, TM, GE, LP, LE
    val branchName: String,
    val projectType1: String = "Texte d'Histoire",
    val title1: String,
    val textExcerpt1: String,
    val author1: String,
    val projectType2: String = "Le Débat d'Idées / L'Appel",
    val title2: String,
    val textExcerpt2: String,
    val author2: String,
    val questionsCount: Int = 8,
    val baremeTotal: Int = 20,
    val officialCorrectionPdfUrl: String = "https://eddirasa.com/ens-sec/3as/francais/",
    val keyGrammarFocus: List<String> = listOf("La visée communicative", "Le discours rapporté", "La modalisation"),
    val isDownloadedOffline: Boolean = false
)

data class Flashcard(
    val id: String,
    val category: String, // "Connecteurs", "Modalisation", "Histoire", "Compte-Rendu"
    val frontFrench: String,
    val backArabic: String,
    val grammaticalRole: String,
    val exampleSentence: String,
    val bacTip: String,
    var masteryLevel: Int = 0 // 0 = learning, 1 = reviewing, 2 = mastered
)

data class FlashcardDeck(
    val id: String,
    val titleArabic: String,
    val titleFrench: String,
    val description: String,
    val iconName: String,
    val cards: List<Flashcard>
)

data class DailyRevisionTask(
    val id: String,
    val titleArabic: String,
    val titleFrench: String,
    val category: String,
    val estimatedMinutes: Int,
    val isCompleted: Boolean = false,
    val priority: String = "high" // "high", "medium", "low"
)
