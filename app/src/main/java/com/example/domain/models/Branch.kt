package com.example.domain.models

enum class Branch(
    val code: String,
    val frenchName: String,
    val arabicName: String,
    val coefficientFrench: Int,
    val description: String
) {
    SCIENTIFIC(
        code = "SE",
        frenchName = "Sciences Expérimentales",
        arabicName = "علوم تجريبية",
        coefficientFrench = 2,
        description = "Série Scientifique - Préparation BAC 3AS"
    ),
    MATHEMATICS(
        code = "M",
        frenchName = "Mathématiques",
        arabicName = "رياضيات",
        coefficientFrench = 2,
        description = "Série Mathématiques - Préparation BAC 3AS"
    ),
    TECH_MATH(
        code = "TM",
        frenchName = "Technique Mathématique",
        arabicName = "تقني رياضي",
        coefficientFrench = 2,
        description = "Génie Civil, Électrique, Mécanique, Procédés"
    ),
    MANAGEMENT(
        code = "GE",
        frenchName = "Gestion et Économie",
        arabicName = "تسيير واقتصاد",
        coefficientFrench = 2,
        description = "Série Gestion & Économie - Préparation BAC 3AS"
    ),
    LITERATURE(
        code = "LP",
        frenchName = "Lettres et Philosophie",
        arabicName = "آداب وفلسفة",
        coefficientFrench = 3,
        description = "Série Littéraire - Préparation BAC 3AS"
    ),
    FOREIGN_LANGUAGES(
        code = "LE",
        frenchName = "Langues Étrangères",
        arabicName = "لغات أجنبية",
        coefficientFrench = 4,
        description = "Série Langues Étrangères - Préparation BAC 3AS"
    );

    companion object {
        fun fromCode(code: String): Branch {
            return entries.find { it.code.equals(code, ignoreCase = true) } ?: SCIENTIFIC
        }
    }
}
