package com.example.data.eddirasa

import com.example.domain.models.BacArchiveSubject
import com.example.domain.models.DailyRevisionTask
import com.example.domain.models.Flashcard
import com.example.domain.models.FlashcardDeck

object BacArchiveAndStudyDataset {

    val bacArchiveSubjects: List<BacArchiveSubject> = listOf(
        BacArchiveSubject(
            id = "bac_2024_sci",
            year = 2024,
            branchCode = "SE",
            branchName = "شعبة العلوم التجريبية والرياضيات",
            title1 = "Le 17 Octobre 1961 à Paris : Mémoire et Vérité",
            textExcerpt1 = "Dans la nuit du 17 octobre 1961, des dizaines de milliers d'Algériens manifestent pacifiquement à Paris à l'appel du FLN pour protester contre le couvre-feu discriminatoire...",
            author1 = "D'après Jean-Luc Einaudi, historien",
            title2 = "L'intelligence artificielle menace-t-elle la créativité humaine ?",
            textExcerpt2 = "Certains observateurs redoutent que l'essor fulgurant des modèles génératifs n'anéantisse l'esprit critique et l'authenticité artistique...",
            author2 = "Revue Débats Contemporains (2023)",
            keyGrammarFocus = listOf("La visée communicative testimoniale", "Les tournures passives", "Le compte-rendu objectif"),
            officialCorrectionPdfUrl = "https://eddirasa.com/ens-sec/3as/francais/"
        ),
        BacArchiveSubject(
            id = "bac_2023_sci",
            year = 2023,
            branchCode = "SE",
            branchName = "شعبة العلوم التجريبية والتقني رياضي",
            title1 = "La bataille d'Alger et le rôle des femmes dans la Révolution",
            textExcerpt1 = "Les femmes algériennes ont constitué un pilier fondamental dans la lutte de libération nationale...",
            author1 = "D'après Djamila Amrane-Minne",
            title2 = "Pour une utilisation éthique des énergies renouvelables",
            textExcerpt2 = "Il est désormais impératif de repenser nos modes de consommation énergétique pour préserver l'avenir...",
            author2 = "Appel écologique mondial",
            keyGrammarFocus = listOf("Le lexique mélioratif/péjoratif", "L'opposition et la concession", "L'argumentation"),
            officialCorrectionPdfUrl = "https://eddirasa.com/ens-sec/3as/francais/"
        ),
        BacArchiveSubject(
            id = "bac_2022_lettres",
            year = 2022,
            branchCode = "LP",
            branchName = "شعبة آداب وفلسفة ولغات أجنبية",
            title1 = "Témoignage d'un combattant de l'ALN dans les Aurès",
            textExcerpt1 = "Nous marchions sous une pluie battante à travers les crêtes escarpées des monts Aurès...",
            author1 = "Mémoires de guerre (Éditions ENAG)",
            title2 = "Faut-il préserver les langues ancestrales à l'ère numérique ?",
            textExcerpt2 = "La diversité linguistique constitue un patrimoine inestimable pour l'humanité entière...",
            author2 = "UNESCO - Débat culturel",
            keyGrammarFocus = listOf("Les verbes de parole", "Le compte-rendu critique", "La modalisation implicite"),
            officialCorrectionPdfUrl = "https://eddirasa.com/ens-sec/3as/francais/"
        ),
        BacArchiveSubject(
            id = "bac_2021_all",
            year = 2021,
            branchCode = "GE",
            branchName = "شعبة تسيير واقتصاد والتقني رياضي",
            title1 = "L'impact des accords d'Évian sur l'indépendance nationale",
            textExcerpt1 = "Les négociations d'Évian représentent l'aboutissement d'une lutte acharnée...",
            author1 = "Revue d'Histoire Nationale",
            title2 = "La mondialisation économique : opportunité ou menace ?",
            textExcerpt2 = "L'interdépendance croissante des marchés mondiaux soulève des controverses majeures...",
            author2 = "Forum Économique Maghrébin",
            keyGrammarFocus = listOf("Les rapports logiques de cause et conséquence", "Les indicateurs temporels"),
            officialCorrectionPdfUrl = "https://eddirasa.com/ens-sec/3as/francais/"
        ),
        BacArchiveSubject(
            id = "bac_2020_sci",
            year = 2020,
            branchCode = "SE",
            branchName = "شعبة العلوم التجريبية والرياضيات",
            title1 = "Le 1er Novembre 1954 : La proclamation historique",
            textExcerpt1 = "À minuit, le signal de l'insurrection libératrice retentit à travers les wilayas...",
            author1 = "Archives Historiques Algériennes",
            title2 = "L'appel de la jeunesse pour la solidarité collective",
            textExcerpt2 = "Citoyens du monde, unissons nos efforts face aux crises sanitaires et sociales...",
            author2 = "Manifeste de la jeunesse solidaire",
            keyGrammarFocus = listOf("Les verbes de modalité (Falloir, devoir, pouvoir)", "L'impératif et le subjonctif"),
            officialCorrectionPdfUrl = "https://eddirasa.com/ens-sec/3as/francais/"
        )
    )

    val flashcardDecks: List<FlashcardDeck> = listOf(
        FlashcardDeck(
            id = "deck_connecteurs",
            titleArabic = "الروابط المنطقية (Connecteurs Logiques)",
            titleFrench = "Les Connecteurs Logiques & Rapports de Sens",
            description = "روابط التعارض، السبب، النتيجة، الترتيب والشرط الضرورية للتحليل والتقرير الموضوعي.",
            iconName = "link",
            cards = listOf(
                Flashcard(
                    id = "c1",
                    category = "Connecteurs",
                    frontFrench = "Cependant / Néanmoins",
                    backArabic = "مع ذلك / غير أنّ (تفيد التعارض والاستدراك - Opposition / Concession)",
                    grammaticalRole = "Adverbe de liaison / Conjonction",
                    exampleSentence = "L'auteur reconnaît les avancées techniques ; cependant, il souligne les risques.",
                    bacTip = "سؤال متكرر: استبدل الرابط 'Cependant' برابط آخر يفيد نفس المعنى (Toutefois, pourtant, mais)."
                ),
                Flashcard(
                    id = "c2",
                    category = "Connecteurs",
                    frontFrench = "Par conséquent / Dès lors",
                    backArabic = "وبالتالي / ومن ثمّ (تفيد النتيجة - Conséquence)",
                    grammaticalRole = "Locution conjonctive",
                    exampleSentence = "Les ressources s'épuisent ; par conséquent, nous devons agir immédiatement.",
                    bacTip = "يمكن استبدالها بـ: Donc, ainsi, c'est pourquoi."
                ),
                Flashcard(
                    id = "c3",
                    category = "Connecteurs",
                    frontFrench = "Puisque / Étant donné que",
                    backArabic = "بما أنّ / نظراً لـ (تفيد السبب المعروف والمؤكد - Cause évidente)",
                    grammaticalRole = "Conjonction de subordination",
                    exampleSentence = "Puisque la liberté est un droit inaliénable, le peuple s'est soulevé.",
                    bacTip = "تأتي غالباً في بداية الجملة لتوضيح سبب مسلّم به لدى المخاطب."
                ),
                Flashcard(
                    id = "c4",
                    category = "Connecteurs",
                    frontFrench = "Bien que (+ Subjonctif)",
                    backArabic = "رغم أنّ / بالرغم من (تفيد التنازل - Concession)",
                    grammaticalRole = "Conjonction de concession",
                    exampleSentence = "Bien que les conditions fussent rudes, les combattants résistèrent.",
                    bacTip = "تنبيه هام في البكالوريا: الفعل الذي يلي 'Bien que' يصرّف دائماً في صيغة Subjonctif."
                ),
                Flashcard(
                    id = "c5",
                    category = "Connecteurs",
                    frontFrench = "En outre / De surcroît",
                    backArabic = "علاوة على ذلك / فضلاً عن ذلك (تفيد الإضافة والتدعيم - Addition / Renforcement)",
                    grammaticalRole = "Connecteur d'addition",
                    exampleSentence = "Ce projet préserve l'histoire ; en outre, il sensibilise les jeunes générations.",
                    bacTip = "تستعمل لتعداد الحجج في النص الحجاجي والتقرير الموضوعي."
                )
            )
        ),
        FlashcardDeck(
            id = "deck_modalisation",
            titleArabic = "أدوات الذاتية والتعبير عن الرأي (La Modalisation)",
            titleFrench = "Les Indices de Subjectivité & Modalisateurs",
            description = "مؤشرات حضور الكاتب وذاتيته في النص، سلم التقدير الإيجابي والسلبي.",
            iconName = "psychology",
            cards = listOf(
                Flashcard(
                    id = "m1",
                    category = "Modalisation",
                    frontFrench = "Vocabulaire Mélioratif / Élogieux",
                    backArabic = "المعجم الإيجابي والمدحي (تقدير واستحسان)",
                    grammaticalRole = "Lexique appréciatif",
                    exampleSentence = "Le sacrifice héroïque, un courage admirable, une victoire éclatante.",
                    bacTip = "استخرج مؤشرين للذاتية الإيجابية في نص تاريخي أو حجاجي."
                ),
                Flashcard(
                    id = "m2",
                    category = "Modalisation",
                    frontFrench = "Vocabulaire Péjoratif / Dépréciatif",
                    backArabic = "المعجم السلبي والذمي (استنكار وتنديد)",
                    grammaticalRole = "Lexique dépréciatif",
                    exampleSentence = "Des actes odieux, une répression barbare, une prétention illusoire.",
                    bacTip = "يدل على استنكار الكاتب للممارسات الاستعمارية وتنديده بها."
                ),
                Flashcard(
                    id = "m3",
                    category = "Modalisation",
                    frontFrench = "Le Conditionnel de distanciation",
                    backArabic = "صيغة الشرط للاحتراز ونقل الأخبار غير المؤكدة",
                    grammaticalRole = "Mode verbal (Conditionnel présent/passé)",
                    exampleSentence = "Selon certains témoignages, l'ordre aurait été donné secrètement.",
                    bacTip = "يدل على أن الكاتب لا يتحمل مسؤولية صحة الخبر (Information non vérifiée / Prudence)."
                ),
                Flashcard(
                    id = "m4",
                    category = "Modalisation",
                    frontFrench = "Les Verbes d'opinion / Déclaratifs",
                    backArabic = "أفعال الرأي والشهادة (Affirmer, soutenir, contester, déplorer)",
                    grammaticalRole = "Verbes introducteurs",
                    exampleSentence = "L'historien déplore le silence officiel et affirme la nécessité d'archiver.",
                    bacTip = "تستعمل بكثرة في كتابة التقرير الموضوعي لربط أفكار النص بكاتبه."
                )
            )
        ),
        FlashcardDeck(
            id = "deck_histoire",
            titleArabic = "معجم النص التاريخي (Lexique du Texte d'Histoire)",
            titleFrench = "Le Lexique Spécifique du Texte Historique 3AS",
            description = "المصطلحات الخاصة بالشهادات، التوثيق، التسلسل الزمني والشهداء.",
            iconName = "history_edu",
            cards = listOf(
                Flashcard(
                    id = "h1",
                    category = "Histoire",
                    frontFrench = "Visée communicative testimoniale",
                    backArabic = "الهدف التواصلي : تقديم شهادة تاريخية وتخليد الذكرى (Rendre hommage & Témoigner)",
                    grammaticalRole = "Visée du texte",
                    exampleSentence = "L'auteur témoigne des événements vécus pour rendre hommage aux martyrs.",
                    bacTip = "سؤال BAC مضمون: 'Quelle est la visée communicative de l'auteur ?'"
                ),
                Flashcard(
                    id = "h2",
                    category = "Histoire",
                    frontFrench = "Témoin oculaire / Acteur de l'histoire",
                    backArabic = "شاهد عيان / فاعل في الحدث التاريخي",
                    grammaticalRole = "Statut de l'énonciateur",
                    exampleSentence = "En tant que combattant présent sur le terrain, il apporte un témoignage direct.",
                    bacTip = "الفرق بين المؤرخ (Historien) وشاهد العيان (Témoin) من حيث استخدام ضمائر المتكلم (Je/Nous)."
                ),
                Flashcard(
                    id = "h3",
                    category = "Histoire",
                    frontFrench = "Chronologie & Repères temporels",
                    backArabic = "التسلسل الزمني والمؤشرات الزمنية (En 1954, la veille, au lendemain de...)",
                    grammaticalRole = "Indicateurs temporels",
                    exampleSentence = "Au lendemain de la grève des huit jours, les autorités ont renforcé la surveillance.",
                    bacTip = "تحدد تعاقب الأحداث وتساعد في تلخيص الفقرات بترتيب منطقي."
                )
            )
        )
    )

    val initialDailyTasks: List<DailyRevisionTask> = listOf(
        DailyRevisionTask(
            id = "task_1",
            titleArabic = "مراجعة منهجية التقرير الموضوعي (Le Compte-Rendu)",
            titleFrench = "Méthodologie du Compte-Rendu Objectif",
            category = "Méthodologie",
            estimatedMinutes = 25,
            priority = "high"
        ),
        DailyRevisionTask(
            id = "task_2",
            titleArabic = "حل موضوع بكالوريا 2024 (النص التاريخي)",
            titleFrench = "Sujet BAC 2024 - Texte d'Histoire",
            category = "Sujet BAC",
            estimatedMinutes = 40,
            priority = "high"
        ),
        DailyRevisionTask(
            id = "task_3",
            titleArabic = "تكرار بطاقات الروابط المنطقية وأدوات الذاتية",
            titleFrench = "Flashcards : Connecteurs & Modalisateurs",
            category = "Flashcards",
            estimatedMinutes = 15,
            priority = "medium"
        ),
        DailyRevisionTask(
            id = "task_4",
            titleArabic = "كويز تفاعلي : التمييز بين النص الحجاجي والنداء",
            titleFrench = "Quiz : Débat d'idées vs Appel exhortatif",
            category = "Quiz",
            estimatedMinutes = 15,
            priority = "medium"
        )
    )
}
