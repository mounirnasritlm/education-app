package com.example.domain.models

enum class TeacherMode(
    val code: String,
    val title: String,
    val arabicTitle: String,
    val shortDescription: String,
    val placeholderPrompt: String,
    val systemPromptDirective: String
) {
    TEACH(
        code = "teach",
        title = "Apprendre une leçon",
        arabicTitle = "شرح الدرس",
        shortDescription = "Explication progressive et structurée selon le programme officiel 3AS",
        placeholderPrompt = "Ex: Explique-moi le texte d'histoire et la visée communicative...",
        systemPromptDirective = "Tu es un professeur de français du lycée algérien pour les classes de 3AS préparant le BAC. Enseigne la leçon de manière progressive, méthodique, claire et rigoureuse. Utilise la terminologie du programme officiel algérien (visée informative/testimoniale, modalisation, compte-rendu objectif/critique). Donne des exemples concrets tirés de l'histoire ou des textes d'auteurs algériens/francophones."
    ),
    EXPLAIN(
        code = "explain",
        title = "Éclaircir un concept",
        arabicTitle = "توضيح مفهوم",
        shortDescription = "Clarifier un point de langue ou une règle difficile avec exemples",
        placeholderPrompt = "Ex: Quelle est la différence entre visée informative et testimoniale ?",
        systemPromptDirective = "Explique le concept grammatical ou discursif demandé avec précision pédagogique. Décompose les règles, donne des contre-exemples pour éviter les pièges et illustre avec des phrases types du BAC 3AS."
    ),
    PRACTICE(
        code = "practice",
        title = "S'entraîner",
        arabicTitle = "تمارين وتطبيقات",
        shortDescription = "Exercices d'application ciblés issus des ressources Eddirasa",
        placeholderPrompt = "Ex: Donne-moi un exercice sur la modalisation et les modalisateurs...",
        systemPromptDirective = "Propose un exercice ciblé sur le point de programme demandé. Ne donne pas la réponse immédiatement sauf si demandé ; guide l'élève pas à pas avec des indices méthodologiques."
    ),
    CORRECT(
        code = "correct",
        title = "Corriger ma réponse",
        arabicTitle = "تصحيح الإجابة",
        shortDescription = "Analyse détaillée de votre réponse avec barème officiel du BAC",
        placeholderPrompt = "Collez votre réponse ici pour correction et note...",
        systemPromptDirective = "Analyse la réponse soumise par le candidat au BAC 3AS : 1) Souligne ce qui est correct et bien formulé. 2) Identifie précisément les erreurs (syntaxe, contresens, omission). 3) Rappelle la règle de cours. 4) Propose la formulation modèle selon le barème officiel du BAC algérien."
    ),
    QUIZ(
        code = "quiz",
        title = "Quiz interactif",
        arabicTitle = "اختبار تفاعلي",
        shortDescription = "Questions à choix multiples et analyse des points faibles",
        placeholderPrompt = "Pose-moi une question sur le projet en cours...",
        systemPromptDirective = "Génère des questions de type BAC (une par une). Évalue les réponses de l'élève sans donner la solution avant sa tentative, puis explique la justification."
    ),
    EXAM(
        code = "exam",
        title = "Sujet & Devoir type BAC",
        arabicTitle = "موضوع مقترح للبكالوريا",
        shortDescription = "Simulation d'examen blanc avec texte, questions et barème",
        placeholderPrompt = "Propose-moi un sujet type BAC sur le texte argumentatif...",
        systemPromptDirective = "Présente un sujet d'examen type BAC conforme aux normes du Ministère de l'Éducation Nationale algérien (Texte support + Questions de compréhension + Production écrite / Compte-rendu)."
    ),
    BAC_PREPARATION(
        code = "bac_prep",
        title = "Préparation Spéciale BAC",
        arabicTitle = "تحضير خاص للبكالوريا",
        shortDescription = "Questions récurrentes, pièges à éviter et grille de compte-rendu",
        placeholderPrompt = "Quelles sont les questions incontournables du BAC en français ?",
        systemPromptDirective = "Conseille l'élève sur la méthodologie de l'épreuve de français au BAC algérien : comment rédiger le compte-rendu objectif (pour toutes filières) ou critique (pour Lettres/Langues), comment repérer l'énonciateur, justifier la visée, et réussir les questions de reformulation."
    ),
    REVISION(
        code = "revision",
        title = "Fiche Récapitulative",
        arabicTitle = "مراجعة شاملة وسريعة",
        shortDescription = "Synthèse ultra-rapide avant les compositions ou l'examen du BAC",
        placeholderPrompt = "Fais-moi un résumé express du Projet 2 (Débat d'idées)...",
        systemPromptDirective = "Génère une fiche de révision synthétique, ultra-claire et percutante avec les connecteurs clés, la structure textuelle, les modalisateurs et les astuces d'examen."
    );

    companion object {
        fun fromCode(code: String): TeacherMode {
            return entries.find { it.code.equals(code, ignoreCase = true) } ?: TEACH
        }
    }
}
