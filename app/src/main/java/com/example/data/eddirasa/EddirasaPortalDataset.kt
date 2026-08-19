package com.example.data.eddirasa

import com.example.domain.models.BacSubjectId
import com.example.domain.models.EddirasaCategory
import com.example.domain.models.EddirasaDocument

object EddirasaPortalDataset {

    val allDocuments: List<EddirasaDocument> = listOf(
        // 1. EXAMS & TESTS (Devoirs et Examens)
        EddirasaDocument(
            id = "eddirasa_exam_t1_01",
            category = EddirasaCategory.EXAMS,
            trimester = 1,
            titleArabic = "اختبار الفصل الأول النموذج 1 مع التصحيح (النص التاريخي)",
            titleFrench = "Examen du 1er Trimestre - Texte d'Histoire (Sujet & Corrigé)",
            authorOrSource = "وزارة التربية الوطنية / موقع الدراسة الجزائري eddirasa.com",
            pageCount = 4,
            fileSizeFormatted = "1.8 MB",
            pdfUrl = "https://eddirasa.com/ens-sec/3as/francais/examens-1er-trimestre/",
            keySummaryPoints = listOf(
                "موضوع حول مظاهرات 11 ديسمبر 1960 وتأثيرها الدولي",
                "أسئلة فهم النص واستخراج الحقل المعجمي للتحرر",
                "تحويل الجمل من المبني للمعلوم إلى المبني للمجهول",
                "كتابة التقرير الموضوعي (Le Compte-Rendu Objectif)"
            ),
            fullTextContent = """
RÉPUBLIQUE ALGÉRIENNE DÉMOCRATIQUE ET POPULAIRE
MINISTÈRE DE L'ÉDUCATION NATIONALE - LYCÉES D'ALGÉRIE
ÉVALUATION PÉDAGOGIQUE DU PREMIER TRIMESTRE - CLASSE DE 3AS (TOUTES SÉRIES)
ÉPREUVE DE FRANÇAIS (DURÉE : 2 HEURES)

TEXTE SUPPORT :
« Les manifestations populaires du 11 Décembre 1960 ont marqué un tournant décisif dans le cours de la Révolution algérienne. Ce jour-là, bravant les chars et la répression impitoyable des forces coloniales, des dizaines de milliers de citoyens algériens sont descendus dans les rues d'Alger, d'Oran, de Constantine et d'Annaba en brandissant fièrement l'emblème national et en scandant : "Algérie algérienne ! Vive le GPRA !".

Cette démonstration pacifique et massive a brisé définitivement le mythe colonial de "l'Algérie française". Sur le plan international, l'Assemblée générale de l'ONU, réunie à New York, a été contrainte d'inscrire la question algérienne à l'ordre du jour prioritaire, reconnaissant ainsi le droit inaliénable du peuple algérien à l'autodétermination et à l'indépendance nationale. »
— D'après Mahfoud Kaddache, Histoire du nationalisme algérien.

I. QUESTIONS DE COMPRÉHENSION (14 points) :
1. Quel événement historique précis est relaté dans ce texte ? À quelle date a-t-il eu lieu ? (1.5 pt)
2. Relevez du premier paragraphe quatre (04) termes ou expressions appartenant au champ lexical de « la lutte / contestation ». (2 pts)
3. « Ce jour-là, bravant les chars et la répression... » : Que signifie le terme souligné « bravant » ?
   a) Fuyant devant  b) Affrontant avec courage  c) Ignorant la situation. (1 pt)
4. Quelle fut la conséquence directe de ces manifestations au niveau international (ONU) ? (2 pts)
5. « Cette démonstration pacifique a brisé le mythe colonial... » : Réécrivez cette phrase à la forme passive. (2 pts)
6. Quelle est la visée communicative de l'historien à travers ce texte ? Justifiez votre réponse. (2.5 pts)

II. PRODUCTION ÉCRITE (06 points) :
Sujet 1 (Toutes séries) : Rédigez le compte-rendu objectif de ce texte (environ 10 à 12 lignes) qui paraîtra dans le journal du lycée à l'occasion de la commémoration nationale du 11 Décembre.
Sujet 2 (Série Lettres) : Rédigez le compte-rendu critique incluant votre appréciation personnelle argumentée sur la portée mémorielle de cet événement.

CORRIGÉ TYPE ET GRILLE D'ÉVALUATION OFFICIELLE :
1. Événement : Les manifestations du 11 Décembre 1960 en Algérie.
2. Champ lexical : Révolution, répression, bravant, scandant, brandissant l'emblème.
3. Bravant = Affrontant avec courage.
4. Conséquence ONU : Inscription de la cause algérienne et reconnaissance du droit à l'autodétermination.
5. Forme passive : « Le mythe colonial a été brisé par cette démonstration pacifique. »
6. Visée : Informer et témoigner d'un événement historique majeur tout en rendant hommage aux sacrifices populaires.
            """.trimIndent()
        ),
        EddirasaDocument(
            id = "eddirasa_exam_t2_01",
            category = EddirasaCategory.EXAMS,
            trimester = 2,
            titleArabic = "اختبار الفصل الثاني النموذج 1 مع التصحيح (النص الحجاجي والجدل الفكري)",
            titleFrench = "Examen du 2ème Trimestre - Le Débat d'Idées (Sujet & Corrigé)",
            authorOrSource = "موقع الدراسة الجزائري eddirasa.com",
            pageCount = 3,
            fileSizeFormatted = "1.5 MB",
            pdfUrl = "https://eddirasa.com/ens-sec/3as/francais/examens-2eme-trimestre/",
            keySummaryPoints = listOf(
                "موضوع حول الذكاء الاصطناعي ومستقبل التعليم",
                "تحليل أطروحتين متناقضتين (Thèse & Antithèse)",
                "دراسة الروابط المنطقية للتنازل والاستدراك (Cependant, toutefois)",
                "كتابة نص حجاجي قصير أو تقرير نقدي"
            ),
            fullTextContent = """
ÉPREUVE DE FRANÇAIS - DEUXIÈME TRIMESTRE 3AS
PROJET 2 : LE DÉBAT D'IDÉES & L'ARGUMENTATION

TEXTE :
« Le numérique à l'école suscite aujourd'hui des controverses passionnées. D'un côté, les partisans des nouvelles technologies affirment que les outils digitaux dynamisent l'apprentissage, favorisent l'autonomie des élèves et préparent efficacement les futures générations au monde professionnel.

D'un autre côté, les sceptiques mettent en garde contre la dispersion de l'attention, l'affaiblissement de la mémorisation profonde et la dépendance accrue aux écrans. Pourtant, il ne s'agit pas de rejeter le progrès technologique, mais d'en maîtriser l'usage pédagogique avec discernement et équilibre. »

POINTS ESSENTIELS DU BARÈME MINISTÉRIEL :
• Identification des 2 thèses opposées (2 pts)
• Relevé des connecteurs d'opposition (D'un côté / D'un autre côté / Pourtant) (2 pts)
• Étude de la modalisation appréciative et dépréciative (3 pts)
• Expression de la cause et de la conséquence (2 pts)
• Barème de la production écrite : Respect du plan du compte-rendu (2 pts), condensation (2 pts), correction de la langue (2 pts).
            """.trimIndent()
        ),
        EddirasaDocument(
            id = "eddirasa_exam_t3_01",
            category = EddirasaCategory.EXAMS,
            trimester = 3,
            titleArabic = "امتحان البكالوريا التجريبي المشترك (النداء والتحريض)",
            titleFrench = "BAC Blanc - Projet 3 : L'Appel Exhortatif (Sujet & Corrigé)",
            authorOrSource = "تفتيشية اللغة الفرنسية / eddirasa.com",
            pageCount = 4,
            fileSizeFormatted = "2.1 MB",
            pdfUrl = "https://eddirasa.com/ens-sec/3as/francais/bac-blanc/",
            keySummaryPoints = listOf(
                "دراسة نداء إنساني لمكافحة التلوث والحفاظ على الموارد المائية",
                "الأجزاء الثلاثة للنداء: Partie expositive, argumentative, exhortative",
                "أفعال الأمر، صيغة Subjonctif، وأفعال الوجوب (Devoir, falloir)",
                "صياغة نداء تحريضي موجه للشباب"
            ),
            fullTextContent = """
BAC BLANC RÉGIONAL - ÉPREUVE DE FRANÇAIS (CLASSE 3AS)
PROJET 3 : L'APPEL ET L'INTERPELLATION

STRUCTURE DE L'APPEL DANS L'ÉPREUVE DU BAC :
1. Partie Expositive (Constat négatif) : Présentation de la situation d'urgence et des dangers encourus.
2. Partie Argumentative : Énonciation des raisons impératives qui rendent l'action indispensable.
3. Partie Exhortative : L'interpellation directe (Impératif, Il faut que + Subjonctif, Verbes de modalité).

RÉPONSES TYPES AUX QUESTIONS FRÉQUENTES :
• Les destinataires de l'appel : La communauté internationale, les jeunes, les décideurs.
• Les marques d'énonciation : Pronoms "Nous" (Inclusif) et "Vous" (Injonctif).
            """.trimIndent()
        ),

        // 2. LESSONS AND SUMMARIES (Cours et Résumés)
        EddirasaDocument(
            id = "eddirasa_lesson_01",
            category = EddirasaCategory.LESSONS,
            titleArabic = "الملخص الشامل لجميع قواعد ودروس الفرنسية 3AS",
            titleFrench = "Guide Complet de Révision & Fiches de Synthèse 3AS",
            authorOrSource = "الأستاذ قرفي / شبكة eddirasa.com",
            pageCount = 18,
            fileSizeFormatted = "4.5 MB",
            pdfUrl = "https://eddirasa.com/ens-sec/3as/francais/cours-resumes/",
            keySummaryPoints = listOf(
                "قواعد النص التاريخي: التموقع الزمني، المبني للمجهول، والخطاب المنقول",
                "قواعد النص الحجاجي: الروابط المنطقية والتعبير عن الرأي والذاتية",
                "قواعد النداء: صيغة الشرط والمستقبل والأمر وصيغة Subjonctif",
                "جدول الروابط المنطقية وكيفية تعويضها في أسئلة الامتحان"
            ),
            fullTextContent = """
GUIDE COMPLET DES RÈGLES DE FRANÇAIS POUR LE BAC ALGÉRIEN (3AS)

MODULE 1 : LE TEXTE D'HISTOIRE
1. La Visée Communicative :
   - Témoigner (Témoignage oculaire)
   - Rendre hommage aux martyrs et héros de la Révolution
   - Informer et rétablir la vérité historique
2. Le Discours Rapporté :
   - Discours direct : « Je déclare... »
   - Discours indirect : L'auteur déclare qu'il...
   - Changements de temps : Présent -> Imparfait, Passé composé -> Plus-que-parfait, Futur simple -> Conditionnel présent.
3. La Voix Passive :
   - Structure : Sujet passif + Être (au temps du verbe actif) + Participe passé + Par + Complément d'agent.

MODULE 2 : LE DÉBAT D'IDÉES
1. Les Connecteurs Logiques :
   - Cause : Car, parce que, puisque, comme, en raison de (+ nom).
   - Conséquence : Donc, ainsi, par conséquent, si bien que (+ indicatif).
   - Opposition : Mais, par contre, en revanche, alors que.
   - Concession : Bien que (+ subjonctif), malgré (+ nom), toutefois, cependant.
2. La Modalisation :
   - Lexique mélioratif (positif) vs péjoratif (négatif).
   - Adverbes d'opinion : Certainement, indubitablement, probablement.
   - Conditionnel d'incertitude ou de réserve.

MODULE 3 : L'APPEL EXHORTATIF
1. L'Injonction :
   - Mode Impératif : Agissons, protégez !
   - Tournures impersonnelles : Il faut + infinitif / Il faut que + subjonctif.
   - Verbes performatifs : Nous vous exhortons, nous vous invitons, j'en appelle à...
            """.trimIndent()
        ),
        EddirasaDocument(
            id = "eddirasa_lesson_02",
            category = EddirasaCategory.LESSONS,
            titleArabic = "ملخص منهجية كتابة التقرير الموضوعي والنقدي (Le Compte-Rendu)",
            titleFrench = "Méthodologie Standardisée du Compte-Rendu Objectif & Critique",
            authorOrSource = "دليل التفتيشية العامة للبيداغوجيا / eddirasa.com",
            pageCount = 6,
            fileSizeFormatted = "1.2 MB",
            pdfUrl = "https://eddirasa.com/ens-sec/3as/francais/compte-rendu/",
            keySummaryPoints = listOf(
                "فقرة التقديم (L'Amorce / Introduction) المعيارية مع ملء الفراغات",
                "فقرة التلخيص الموضوعي (Le Résumé) بدون استعمال ضمائر المتكلم",
                "فقرة النقد والتقييم الشخصي (La Critique) المخصصة لشعبة الآداب واللغات",
                "الأخطاء الشائعة التي تحرم الطالب من النقاط في البكالوريا"
            ),
            fullTextContent = """
MODÈLE OFFICIEL DU COMPTE-RENDU OBJECTIF POUR LE BAC

1. ACCROCHE / INTRODUCTION (AMORCE) :
« Le texte intitulé "[Titre du texte]", écrit par l'auteur [Nom de l'auteur], est extrait de l'ouvrage (ou journal) "[Source]", publié aux éditions [Éditeur] en [Date de parution]. Dans cet écrit de type [historique / argumentatif], composé de [Nombre] paragraphes, l'auteur traite la thématique de [Thème général], avec pour visée communicative de [Informer / Rendre hommage / Dénoncer / Convaincre]. »

2. DÉVELOPPEMENT (RÉSUMÉ DES IDÉES PRINCIPALES) :
« D'emblée, l'auteur commence par souligner que [Idée 1]. Ensuite, il explique que [Idée 2] en précisant que [Détail important]. De surcroît, le scripteur met en exergue le fait que [Idée 3]. Enfin, l'auteur conclut son texte en affirmant que [Idée finale]. »

RÈGLES D'OR DE RÉDUCTION (CONDENSATION) :
• Pas de "Je", "Moi", "À mon avis" dans le compte-rendu objectif !
• Utiliser les verbes introducteurs à la 3ème personne : Affirme, relate, déplore, met en évidence, insiste sur.
• Respecter le quart de la longueur du texte initial (environ 100 à 120 mots).
• Éviter le recopiage intégral des phrases : Reformuler avec vos propres termes.
            """.trimIndent()
        ),

        // 3. BOOKS AND REFERENCES (Manuels et Livres)
        EddirasaDocument(
            id = "eddirasa_book_01",
            category = EddirasaCategory.BOOKS,
            titleArabic = "الكتاب المدرسي الرسمي للغة الفرنسية 3AS (النسخة الكاملة)",
            titleFrench = "Manuel Scolaire Officiel de Français 3AS - ONPS Algérie",
            authorOrSource = "الديوان الوطني للمطبوعات المدرسية (ONPS) / eddirasa.com",
            pageCount = 192,
            fileSizeFormatted = "18.4 MB",
            pdfUrl = "https://eddirasa.com/ens-sec/3as/francais/livre-scolaire/",
            keySummaryPoints = listOf(
                "النصوص الرسمية المبرمجة في المشاريع الثلاثة",
                "نصوص تاريخية لكبار الكتاب: محفوظ قداش، بن يوسف بن خدة، فرانز فانون",
                "نصوص فكرية ونقاشات حول التكنولوجيا والبيئة وحوار الحضارات",
                "سلسلة التقييمات الذاتية والتمارين في نهاية كل وحدة"
            ),
            fullTextContent = """
MANUEL SCOLAIRE OFFICIEL - 3ÈME ANNÉE SECONDAIRE (3AS)
ÉDITION MINISTÉRIELLE NATIONALE (ONPS ALGÉRIE)

SOMMAIRE GÉNÉRAL :
PROJET 1 : Dans le cadre de la commémoration d'une date historique, réaliser un recueil de textes d'histoire pour le centre de documentation du lycée.
- Séquence 1 : Informer d'un fait d'histoire (Faits et chronologie)
- Séquence 2 : Introduire un témoignage dans un fait d'histoire (Témoignages et mémoire)
- Séquence 3 : Rendre hommage et exprimer son point de vue sur un événement historique

PROJET 2 : Dialoguer pour confronter des points de vue (Le débat d'idées).
- Séquence 1 : Prendre position dans un débat : concéder et réfuter
- Séquence 2 : Dénoncer une opinion, réfuter des arguments adverses

PROJET 3 : Lancer un appel pour mobiliser autour d'une cause humanitaire ou écologique.
- Séquence 1 : Inciter le destinataire à agir (L'exhortation)
            """.trimIndent()
        ),
        EddirasaDocument(
            id = "eddirasa_book_02",
            category = EddirasaCategory.BOOKS,
            titleArabic = "حقيبة المتفوق في الفرنسية للبكالوريا (كتاب خارجي شامل)",
            titleFrench = "L'Excellence au BAC Français 3AS - Recueil Pédagogique",
            authorOrSource = "سلسلة النجاح التعليمية / eddirasa.com",
            pageCount = 84,
            fileSizeFormatted = "8.2 MB",
            pdfUrl = "https://eddirasa.com/ens-sec/3as/francais/livres-references/",
            keySummaryPoints = listOf(
                "50 موضوع نموذجي محلول بالتفصيل للسنوات الأخيرة",
                "قاموس المصطلحات والمترادفات الأكثر تكراراً في امتحانات البكالوريا",
                "نصائح مصححي البكالوريا لتفادي تضييع النقاط في الوضعية الإدماجية",
                "جداول تصريف الأفعال والمشتقات الاسمية"
            ),
            fullTextContent = """
L'EXCELLENCE AU BAC : GUIDE MÉTHODOLOGIQUE DE RÉUSSITE EN FRANÇAIS 3AS

CONSEILS CLÉS DES ENSEIGNANTS CORRECTEURS DU BAC :
1. Gestion du temps (2 heures et demie) :
   - 20 minutes : Lecture attentive du texte et choix judicieux du sujet (Sujet 1 ou Sujet 2).
   - 60 minutes : Rédaction soignée des réponses aux questions de compréhension.
   - 45 minutes : Rédaction du compte-rendu objectif au brouillon puis sur la copie propre.
   - 15 minutes : Relecture minutieuse pour corriger les fautes d'orthographe et d'accords.

2. Vocabulaire essentiel à maîtriser :
   - Adhérer à = Partager une idée
   - Réfuter = Rejeter avec des contre-arguments
   - Concéder = Accepter temporairement une partie de l'argument adverse
   - Exhorter = Inciter vivement à l'action
            """.trimIndent()
        ),

        // 4. TOOLS AND METHODOLOGIES (Fiches et Outils)
        EddirasaDocument(
            id = "eddirasa_tool_01",
            category = EddirasaCategory.TOOLS,
            titleArabic = "سلسلة تمارين ومطابقات حول تحويل الخطاب المنقول (Discours Rapporté)",
            titleFrench = "Fiche d'Exercices Corrigés : Le Discours Direct et Indirect",
            authorOrSource = "شبكة أساتذة التعليم الثانوي / eddirasa.com",
            pageCount = 5,
            fileSizeFormatted = "950 KB",
            pdfUrl = "https://eddirasa.com/ens-sec/3as/francais/fiches-outils/",
            keySummaryPoints = listOf(
                "جدول التحويلات الزمنية عند الانتقال من الخطاب المباشر إلى غير المباشر",
                "تحويل ضمائر المتكلم والمخاطب والمؤشرات الزمنية والمكانية",
                "25 تمرين تطبيقي مأخوذ من دورات بكالوريا سابقة مع الحل الكامل"
            ),
            fullTextContent = """
FICHE D'EXERCICES ET RÈGLES : LE DISCOURS DIRECT ET INDIRECT EN 3AS

TABLEAU DES CONCORDANCES DE TEMPS :
Quand le verbe introducteur est au passé (déclara, affirmait, a dit) :
• Présent -> Imparfait (« Je lutte » -> Il affirmait qu'il luttait)
• Passé composé -> Plus-que-parfait (« Nous avons triomphé » -> Ils déclarèrent qu'ils avaient triomphé)
• Futur simple -> Conditionnel présent (« La vérité éclatera » -> L'auteur soutenait que la vérité éclaterait)
• Impératif -> De + Infinitif (« Résistez ! » -> Le chef ordonna de résister)

TRANSFORMATION DES INDICATEURS TEMPORELS :
• Aujourd'hui -> Ce jour-là
• Demain -> Le lendemain
• Hier -> La veille
• Ici -> Là-bas
            """.trimIndent()
        ),

        // 5. OTHER RESOURCES (Annales et Ressources)
        EddirasaDocument(
            id = "eddirasa_other_01",
            category = EddirasaCategory.OTHER,
            subject = BacSubjectId.FRENCH,
            titleArabic = "حوليات البكالوريا الرسمية المصححة للغة الفرنسية (جميع الشعب)",
            titleFrench = "Annales Officielles du BAC Français 3AS (Toutes Filières)",
            authorOrSource = "الديوان الوطني للامتحانات والمسابقات (ONEC) / eddirasa.com",
            pageCount = 65,
            fileSizeFormatted = "12.0 MB",
            pdfUrl = "https://eddirasa.com/ens-sec/3as/francais/annales-bac/",
            keySummaryPoints = listOf(
                "تجميعية شاملة لمواضيع البكالوريا الرسمية من 2010 إلى 2024",
                "التصحيح المعتمد وسلم التنقيط المفصل لمركز التصحيح",
                "ملاحظات لجان المداولات الوطنية وتوجيهات الإجابة"
            ),
            fullTextContent = """
ANNALES OFFICIELLES DU BACCALAURÉAT ALGÉRIEN - ÉPREUVE DE FRANÇAIS 3AS

RECUEIL DES SUJETS NATIONAUX DU BAC :
Ce document regroupe l'intégralité des sujets de français proposés au baccalauréat algérien pour toutes les filières (Sciences Expérimentales, Mathématiques, Math-Technique, Gestion-Économie, Lettres et Philosophie, Langues Étrangères).

Chaque sujet est accompagné :
1. Du texte source intégral annoté.
2. Des questions de compréhension avec le barème officiel au quart de point.
3. Des propositions de corrigés pour la production écrite (Compte-rendu objectif et critique).
            """.trimIndent()
        ),

        // === باقي المواد (ALL OTHER BAC SUBJECTS) ===

        // 6. ARABIC (اللغة العربية وآدابها)
        EddirasaDocument(
            id = "eddirasa_arabe_01",
            category = EddirasaCategory.LESSONS,
            subject = BacSubjectId.ARABIC,
            titleArabic = "الملخص الشامل في قواعد البناء الفكري واللغوي (إعراب إذ وإذا، الصور البيانية)",
            titleFrench = "Résumé Complet Arabe 3AS : Règles de Grammaire & Rhétorique",
            authorOrSource = "موقع الدراسة الجزائري eddirasa.com / الأستاذ حيقون",
            pageCount = 28,
            fileSizeFormatted = "4.2 MB",
            pdfUrl = "https://eddirasa.com/ens-sec/3as/arabe/",
            keySummaryPoints = listOf(
                "جدول تفصيلي لإعراب (إذْ، إذا، إذن، حينئذ، يومئذ)",
                "النزعات (إنسانية، قومية، وطنية، دينية) والقيم (سياسية، فنية، أخلاقية)",
                "الصور البيانية (الاستعارة، التشبيه، الكناية) مع سر البلاغة والأثر في المعنى",
                "منهجية تلخيص النصوص ونثر الأبيات الشعرية بدقة"
            ),
            fullTextContent = """
### الجمهورية الجزائرية الديمقراطية الشعبية
### ملخص مادة اللغة العربية وآدابها لشهادة البكالوريا 3AS - موقع eddirasa.com

## أولاً : البناء الفكري (Compréhension & Analyse)
1. **النزعات البارزة في الشعر العربي الحديث :**
- **النزعة الوطنية :** تبرز عندما يتحدث الشاعر عن وطنه وقضاياه بحب وغيرية (مثل شعراء الثورة الجزائرية : مفدي زكريا، محمد الصالح باوية).
- **النزعة القومية :** تبرز عندما يتناول الشاعر قضايا أمته العربية (كالقضية الفلسطينية عند محمود درويش أو نزار قباني).
- **النزعة الإنسانية :** تبرز في شعر المهجر (إيليا أبو ماضي، ميخائيل نعيمة) حيث يتحدث الشاعر عن الإنسان كإنسان بغض النظر عن جنسه ودينه.

2. **الظواهر النقدية الهامة :**
- **الالتزام في الأدب :** هو أن يسخّر الأديب قلمه لخدمة قضايا وطنه وأمته، مساهماً في إيجاد الحلول وشاركاً مصائر شعبه.
- **ظاهرة الرمز والأسطورة :** توظيف الرموز التاريخية والطبيعية (مثل : أيوب = الصبر، السندباد = الترحال والبحث).

## ثانياً : البناء اللغوي (Grammaire & Analyse Stylistique)
1. **إعراب (إذَا) الفجائية والشرطية والتفسيرية :**
- **إذا الشرطية الظرفية :** ظرف لما يستقبل من الزمان خافض لشرطه منصوب بجوابه مبني على السكون في محل نصب على الظرفية الزمانية.
- **إذا الفجائية :** حرف فجاءة مبني على السكون لا محل له من الإعراب (تأتي بعد 'بينما' أو 'بينا').
- **إذا التفسيرية :** حرف تفسير مبني على السكون لا محل له من الإعراب (تأتي بمعنى أي).

2. **الصور البيانية وسر بلاغتها :**
- **الاستعارة المكنية :** ذكر المشبه وحذف المشبه به مع ترك قرينة تدل عليه. سر بلاغتها : تشخيص المعنوي أو تجسيم المجرد وتوضيح المعنى.
- **الكناية :** لفظ أُطلق وأريد به لازم معناه مع جواز إرادة المعنى الأصلي. سر بلاغتها : إعطاء الحقيقة مصحوبة بدليلها في إيجاز وبلاغة.
            """.trimIndent()
        ),

        // 7. MATHEMATICS (الرياضيات)
        EddirasaDocument(
            id = "eddirasa_math_01",
            category = EddirasaCategory.LESSONS,
            subject = BacSubjectId.MATH,
            titleArabic = "كتاب ملخصات وقوانين الدوال، المتتاليات، والاحتمالات في الرياضيات",
            titleFrench = "Formulaire Complet de Mathématiques 3AS (Fonctions, Suites, Proba)",
            authorOrSource = "الأستاذ نور الدين / eddirasa.com",
            pageCount = 36,
            fileSizeFormatted = "5.5 MB",
            pdfUrl = "https://eddirasa.com/ens-sec/3as/math/",
            keySummaryPoints = listOf(
                "قوانين الاشتقاقية ودراسة إشارة المشتقة والمماسات ونقطة الانعطاف",
                "نهايات الدوال الأسية واللوغارتمية وحالات عدم التعيين الأربعة وطرق إزالتها",
                "المتتاليات العددية والبرهان بالتراجع والمجاميع والجداءات",
                "الاحتمالات الشرطية والمتغيرات العشوائية والتوزيع الثنائي"
            ),
            fullTextContent = """
### الجمهورية الجزائرية الديمقراطية الشعبية - وزارة التربية الوطنية
### الدليل الشامل في الرياضيات للبكالوريا 3AS - موقع eddirasa.com

## 1. دراسة الدوال العددية والأسية واللوغاريتمية :
- **نهايات شهيرة في الدالة الأسية :**
  • lim (e^x / x) = +∞ لما x -> +∞
  • lim (x * e^x) = 0 لما x -> -∞
  • lim ((e^x - 1) / x) = 1 لما x -> 0

- **نهايات شهيرة في الدالة اللوغاريتمية :**
  • lim (ln(x) / x) = 0 لما x -> +∞
  • lim (x * ln(x)) = 0 لما x -> 0^+
  • lim (ln(1 + x) / x) = 1 لما x -> 0

- **مبرهنة القيم المتوسطة (T.V.I) :**
  إذا كانت الدالة f مستمرة ورتيبة تماماً على المجال [a, b] وكان f(a) * f(b) < 0 ، فإنه يوجد عدد حقيقي وحيد α محصور بين a و b بحيث f(α) = 0.

## 2. المتتاليات العددية (Suites Numériques) :
- **البرهان بالتراجع (Raisonnement par Récurrence) :**
  1. التحقق من صحة الخاصية P(n0) من أجل الحد الابتدائي.
  2. نفرض صحة الخاصية P(n) ونبرهن صحة P(n+1).
  3. الاستنتاج : الخاصية P(n) صحيحة لكل عدد طبيعي n >= n0.
- **المتتالية الهندسية :** U_{n+1} = q * U_n  | الحد العام : U_n = U_p * q^(n-p)
- **المجموع :** S = (الحد الأول) * ((1 - q^N) / (1 - q)) حيث N عدد الحدود.
            """.trimIndent()
        ),

        // 8. PHYSICS & CHEMISTRY (العلوم الفيزيائية)
        EddirasaDocument(
            id = "eddirasa_phys_01",
            category = EddirasaCategory.LESSONS,
            subject = BacSubjectId.PHYSICS,
            titleArabic = "حقيبة المتفوق في العلوم الفيزيائية : الميكانيك، الكهرباء، والتحولات النووية",
            titleFrench = "Guide Complet de Physique-Chimie 3AS (Mécanique, Électricité, Nucléaire)",
            authorOrSource = "الأستاذ قزوري / موقع الدراسة الجزائري eddirasa.com",
            pageCount = 42,
            fileSizeFormatted = "6.1 MB",
            pdfUrl = "https://eddirasa.com/ens-sec/3as/physique/",
            keySummaryPoints = listOf(
                "قوانين نيوتن الثلاثة وتطبيقاتها في حركة الكواكب والأقمار والقذائف",
                "المعادلات التفاضلية لثنائي القطب RC و RL وحساب ثابت الزمن",
                "المتابعة الزمنية لتحول كيميائي وسرعات التفاعل والعوامل الحركية",
                "النشاط الإشعاعي وطاقة الربط لكل نوية والمخطط الحصيلي للطاقة"
            ),
            fullTextContent = """
### الجمهورية الجزائرية الديمقراطية الشعبية
### ملخص شامل في العلوم الفيزيائية والكيمياء 3AS - موقع eddirasa.com

## 1. تطور جملة ميكانيكية (قوانين نيوتن وحركة الكواكب) :
- **القانون الثاني لنيوتن :** مجموع القوى الخارجية = m * a (في مرجع غاليلي/عطالي).
- **حركة قذيفة في حقل الجاذبية الأرضية المنتظم :**
  • التسارع : a_x = 0  و a_y = -g
  • السرعة : v_x(t) = v0 * cos(α)  و  v_y(t) = -g * t + v0 * sin(α)
  • معادلة المسار : y(x) = (-g / (2 * v0^2 * cos^2(α))) * x^2 + tan(α) * x

## 2. الظواهر الكهربائية (الدارة RC والدارة RL) :
- **شحن مكثفة (Circuit RC) :**
  • المعادلة التفاضلية : u_C + R*C * (du_C / dt) = E
  • الحل : u_C(t) = E * (1 - e^(-t / τ)) حيث ثابت الزمن τ = R * C.
  • الطاقة المخزنة في المكثفة : E_e = (1/2) * C * u_C^2

## 3. التحولات النووية (Nucléaire) :
- **قانون التناقص الإشعاعي :** N(t) = N0 * e^(-λ * t)
- **زمن نصف العمر t_1/2 :** t_1/2 = ln(2) / λ
- **طاقة الربط النووي :** E_l = Δm * c^2 = [Z*m_p + (A-Z)*m_n - m_X] * c^2
            """.trimIndent()
        ),

        // 9. ISLAMIC EDUCATION (العلوم الإسلامية)
        EddirasaDocument(
            id = "eddirasa_islam_01",
            category = EddirasaCategory.LESSONS,
            subject = BacSubjectId.ISLAMIC,
            titleArabic = "ملخص دروس العلوم الإسلامية مع شبكة استخراج الأحكام والفوائد (العلامة الكاملة 20/20)",
            titleFrench = "Sciences Islamiques 3AS : Résumé Officiel & Barème des Jugements",
            authorOrSource = "الأستاذة بوسعادي / eddirasa.com",
            pageCount = 24,
            fileSizeFormatted = "3.2 MB",
            pdfUrl = "https://eddirasa.com/ens-sec/3as/islamique/",
            keySummaryPoints = listOf(
                "العقيدة الإسلامية ووسائل تثبيتها في القرآن الكريم",
                "مقاصد الشريعة الإسلامية وأقسامها والترتيب بينها",
                "الربا والمعاملات المالية المعاصرة وأحكام الميراث",
                "منهجية صياغة الأحكام الشرعية والفوائد المستنبطة من النصوص"
            ),
            fullTextContent = """
### الجمهورية الجزائرية الديمقراطية الشعبية
### ملخص العلوم الإسلامية للبكالوريا 3AS - موقع eddirasa.com

## الدرس 1 : العقيدة الإسلامية وأثرها على الفرد والمجتمع :
- **تعريف العقيدة لغة :** من العقد وهو الشد والربط والإحكام.
- **اصطلاحاً :** التصديق الجازم بوجود الله تعالى وربوبيته وألوهيته وأسمائه وصفاته وملائكته وكتبه ورسله واليوم الآخر والقدر خيره وشره.
- **أثرها على الفرد :** تعرف الإنسان على ذاته ومصيره، تحقيق الطمأنينة والأمن النفسي، الاستقامة والبعد عن الانحراف والجريمة.
- **أثرها على المجتمع :** الأخوة والتضامن، الصلاح والاستقرار، وتحقيق الأمن الشامل.

## الدرس 2 : مقاصد الشريعة الإسلامية :
- **الكليات الخمس (الضروريات) :** حفظ الدين، حفظ النفس، حفظ العقل، حفظ النسل/العرض، حفظ المال.
- **المراتب الثلاث :** الضروريات (ما لا بد منه لقيام الحياة)، الحاجيات (ما يحتاجه الناس لرفع الحرج والمشقة)، التحسينيات (ما جرى على مكارم الأخلاق ومحاسن العادات).

## قاعدة استخراج الأحكام والفوائد في البكالوريا :
- **الحكم الشرعي :** يبدأ بلفظ شرعي جازم (وجوب... / تحريم... / جواز... / استحباب... / كراهة...).
- **الفائدة :** تبدأ بصيغة إخبارية مفيدة (بيان أهمية... / الحث على... / التحذير من... / التأكيد على...).
            """.trimIndent()
        ),

        // 10. HISTORY & GEOGRAPHY (التاريخ والجغرافيا)
        EddirasaDocument(
            id = "eddirasa_hist_geo_01",
            category = EddirasaCategory.LESSONS,
            subject = BacSubjectId.HISTORY_GEO,
            titleArabic = "كراس التميز في التاريخ والجغرافيا : الشخصيات، المصطلحات، التواريخ المعلمية والخرائط",
            titleFrench = "Histoire-Géo 3AS : Fiches de Synthèse, Cartes & Événements Clés",
            authorOrSource = "الأستاذ بورنان / موقع الدراسة الجزائري eddirasa.com",
            pageCount = 38,
            fileSizeFormatted = "5.8 MB",
            pdfUrl = "https://eddirasa.com/ens-sec/3as/histoire-geo/",
            keySummaryPoints = listOf(
                "جدول التواريخ المعلمية الهامة للثورة الجزائرية والحرب الباردة",
                "دليل الشخصيات التاريخية (الجزائرية، الأمريكية، والسوفياتية)",
                "مصطلحات التاريخ والجغرافيا الرسمية المقررة في البكالوريا",
                "منهجية كتابة مقال تاريخي وجغرافي والتعليق على الجداول البيانية"
            ),
            fullTextContent = """
### الجمهورية الجزائرية الديمقراطية الشعبية
### مادة التاريخ والجغرافيا للبكالوريا 3AS - موقع eddirasa.com

## التاريخ : الوحدة 1 - تطور العالم في ظل القطبية الثنائية (1945-1989) :
- **طبيعة العلاقات بين المعسكرين :** علاقة عداء وتوتر وصراع أيديولوجي ومصالحي في إطار ما عُرف بـ 'الحرب الباردة'.
- **الاستراتيجيات الغربية (الولايات المتحدة الأمريكية) :**
  • سياسياً واقتصادياً : مبدأ ترومان (1947)، مشروع مارشال (1947)، مشروع إيزنهاور (1957).
  • عسكرياً : حلف شمال الأطلسي (الناتو 1949)، حلف جنوب شرق آسيا، وحلف بغداد (حلف السنتو).
- **الاستراتيجيات الشرقية (الاتحاد السوفياتي) :**
  • سياسياً واقتصادياً : مبدأ جدانوف (1947)، مكتب الكومنفورم، منظمة الكوميكون (1949).
  • عسكرياً : حلف وارسو (1955).

## التاريخ : الوحدة 2 - الثورة التحريرية الجزائرية الكبرى (1954-1962) :
- **هجومات الشمال القسنطيني (20 أوت 1955) :** قادها زيغود يوسف بالولاية الثانية لفك الحصار عن الأوراس وإسقاط مشروع سوستيل وإقناع المترددين بالانضمام للثورة.
- **مؤتمر الصومام (20 أوت 1956) :** تزويد الثورة بهياكل تنظيمية (المجلس الوطني للثورة ولجنة التنسيق والتنفيذ) وإقرار أولوية الداخل على الخارج والسياسي على العسكري.

## الجغرافيا : إشكالية التقدم والتخلف وأسواق الموارد :
- **معايير التصنيف :** الناتج الداخلي الخام (PIB)، مؤشر التنمية البشرية (IDH)، ونسبة الأمية ومتوسط العمر.
            """.trimIndent()
        ),

        // 11. PHILOSOPHY (الفلسفة)
        EddirasaDocument(
            id = "eddirasa_philo_01",
            category = EddirasaCategory.LESSONS,
            subject = BacSubjectId.PHILOSOPHY,
            titleArabic = "الموسوعة الفلسفية الشاملة : مقالات نموذجية مصححة وأقوال الفلاسفة",
            titleFrench = "Philosophie 3AS : Dissertations Modèles & Citations Philosophiques",
            authorOrSource = "الأستاذ خليل سعيداني / eddirasa.com",
            pageCount = 45,
            fileSizeFormatted = "6.5 MB",
            pdfUrl = "https://eddirasa.com/ens-sec/3as/philo/",
            keySummaryPoints = listOf(
                "مقالات الطريقة الجدلية والاستقصاء بالوضع والمقارنة بالتفصيل",
                "مقالة أصل المفاهيم الرياضية (بين العقل والحواس) لجميع الشعب",
                "مقالة العلوم التجريبية وتطبيق المنهج التجريبي على المادة الحية",
                "قاموس بأهم أقوال الفلاسفة مع شرح توظيفها في المقال"
            ),
            fullTextContent = """
### الجمهورية الجزائرية الديمقراطية الشعبية
### ملخص مادة الفلسفة للبكالوريا 3AS - موقع eddirasa.com

## المقالة المشهورة : أصل المفاهيم الرياضية (العقل أم التجربة الحسية ؟)

**الموقف الأول (الاتجاه العقلي والمثالي : أفلاطون، ديكارت، كانط) :**
- يرى العقليون أن المفاهيم والمبادئ الرياضية فطرية سابقة عن التجربة ومغروسة في العقل البشري منذ الولادة.
- الحجة : الرياضيات تتميز بالدقة والمطلقية والضرورة والشمول، بينما التجربة الحسية متغيرة ونسبية، فلا يمكن للمطلق أن ينشأ عن النسبي.
- قول ديكارت : « الأعداد والأشكال الهندسية أفكار فطرية أودعها الله في عقولنا كما أودع الصانع علامته على صنعته ».

**نقد الموقف الأول :**
لو كانت الرياضيات فطرية لعرفها الطفل الصغير والبدائي، لكن الواقع يثبت أن الإنسان يتعلم العد بالتدريج مستعيناً بالحواس والأصابع.

**الموقف الثاني (الاتجاه التجريبي الحسي : جون لوك، دافيد هيوم، جون ستيوارت ميل) :**
- يرى الحسيون أن العقل صفحة بيضاء والتجربة الحسية هي التي تخط عليه كافة المعارف الرياضية.
- الحجة : تاريخ العلم يثبت أن علم الهندسة نشأ عن مسح الأراضي وقياس ضفاف نهر النيل في مصر القديمة.
- قول جون لوك : « لا يوجد شيء في العقل ما لم يكن من قبل في الحس ».

**التركيب والتجاوز :**
المفاهيم الرياضية نشأت في أصلها حسية تجريبية ثم تطورت وتجرّدت بفضل فاعلية العقل لتصبح مفاهيم عقلية محضة.
            """.trimIndent()
        ),

        // 12. ENGLISH (اللغة الإنجليزية)
        EddirasaDocument(
            id = "eddirasa_eng_01",
            category = EddirasaCategory.LESSONS,
            subject = BacSubjectId.ENGLISH,
            titleArabic = "دليل التفوق في اللغة الإنجليزية : القواعد، التعبير الكتابي والمصطلحات 3AS",
            titleFrench = "English for BAC 3AS: Grammar Masterclass, Vocabulary & Essays",
            authorOrSource = "English Department / eddirasa.com",
            pageCount = 30,
            fileSizeFormatted = "4.0 MB",
            pdfUrl = "https://eddirasa.com/ens-sec/3as/anglais/",
            keySummaryPoints = listOf(
                "Grammar rules: Wish, Conditionals, Passive voice, Had better, It's high time",
                "Ethics in Business vocabulary list (Bribery, Counterfeit, Embezzlement)",
                "Ancient Civilizations timeline and writing templates",
                "Model essays for argumentative and expository compositions"
            ),
            fullTextContent = """
### PEOPLE'S DEMOCRATIC REPUBLIC OF ALGERIA - MINISTRY OF EDUCATION
### OFFICIAL ENGLISH REVISION GUIDE FOR BAC 3AS - EDDIRASA.COM

## Unit 1: Ethics in Business (Core Vocabulary & Themes)
- **Key Concepts:**
  • **Counterfeiting:** Imitating genuine products to deceive buyers (fake medicine, counterfeit currency).
  • **Bribery & Corruption:** Dishonest conduct by those in power, typically involving illegal payments.
  • **Whistleblowing:** Exposing illegal or unethical activities within an organization.
  • **Embezzlement:** Stealing money entrusted to one's care.

## Core Grammar Rules for BAC Exam :
1. **Expressing Wish & Regret:**
   - Present Wish: `I wish + Past Simple` -> *I wish companies respected intellectual property.*
   - Past Regret: `I wish + Past Perfect (had + PP)` -> *I wish governments had banned child labor earlier.*

2. **Expressing Advice & Strong Recommendation:**
   - `Had better ('d better) + Stem` -> *Citizens had better report corrupt officials.*
   - `It's high time / It's about time + Past Simple` -> *It's high time our society took strict measures.*

3. **Conditionals :**
   - Type 2 (Unreal present): `If + Past Simple, would + Stem`
   - Type 3 (Unreal past): `If + Past Perfect, would have + Past Participle`
            """.trimIndent()
        ),

        // 13. GESTION & ÉCONOMIE (التسيير المحاسبي والمالي والاقتصاد)
        EddirasaDocument(
            id = "eddirasa_gestion_01",
            category = EddirasaCategory.LESSONS,
            subject = BacSubjectId.GESTION,
            titleArabic = "حقيبة التسيير المحاسبي والمالي 3AS : الاهتلاكات، أعمال نهاية السنة والميزانية",
            titleFrench = "Gestion Comptable et Financière 3AS : Travaux de fin d'exercice et Bilan",
            authorOrSource = "أساتذة التسيير والاقتصاد / eddirasa.com",
            pageCount = 38,
            fileSizeFormatted = "5.2 MB",
            pdfUrl = "https://eddirasa.com/ens-sec/3as/gestion-economie/",
            keySummaryPoints = listOf(
                "جدول الاهتلاك الخطي والمتناقص والمتزايد والتسويات المحاسبية",
                "تسوية المخزونات وحساب خسائر القيمة وسندات المساهمة",
                "حساب النتائج حسب الطبيعة وحساب النتائج حسب الوظيفة",
                "الميزانية الوظيفية وقوانين مؤشرات التوازن المالي (FRNG, BFR, TN)"
            ),
            fullTextContent = """
### الجمهورية الجزائرية الديمقراطية الشعبية
### ملخص شامل في التسيير المحاسبي والمالي 3AS - موقع eddirasa.com

## 1. أعمال نهاية السنة والتسويات المحاسبية :
• **الاهتلاك الخطي :** قسط الاهتلاك السنوي `a = V_0 / n = V_0 \times t`.
• **الاهتلاك المتناقص :** معدل الاهتلاك الخطي مضروب في المعامل الضريبي (1.5 للمدة 3-4 سنوات، 2 للمدة 5-6 سنوات، 2.5 لأكثر من 6 سنوات).
• **التنازل عن التثبيتات :** نتيجة التنازل `R = P_c - VNC` (فائض قيمة حساب 752 أو ناقص قيمة حساب 652).

## 2. الميزانية الوظيفية ومؤشرات التوازن المالي :
• **رأس المال العامل الصافي الإجمالي (FRNG) :** `FRNG = الموارد الثابتة - الاستخدامات الثابتة`.
• **احتياج رأس المال العامل (BFR) :** `BFR = أصول متداولة (دون الخزينة) - خصوم متداولة (دون الخزينة)`.
• **الخزينة الصافية (TN) :** `TN = FRNG - BFR = خزينة الأصول - خزينة الخصوم`.

## 3. مادة القانون والاقتصاد :
• **عقد العمل :** تعريفه، أركانه (التراضي، الأهلية، المحل، السبب)، وحالات تعليق وإنهاء علاقة العمل.
• **النقود والبنوك :** وظائف النقود (وسيط للمبادلة، مقياس للقيمة، مستودع للقيمة)، والتضخم وسياسات البنك المركزي.
            """.trimIndent()
        ),

        // 14. TECHNOLOGIE & GÉNIE (التكنولوجيا والهندسة)
        EddirasaDocument(
            id = "eddirasa_tech_01",
            category = EddirasaCategory.LESSONS,
            subject = BacSubjectId.TECH_ENGINEERING,
            titleArabic = "دليل الهندسة والتكنولوجيا 3AS (ميكانيكية، كهربائية، مدنية وطرائق)",
            titleFrench = "Guide de Technologie & Génie 3AS : Mécanique, Électrique, Civil & Procédés",
            authorOrSource = "شعبة تقني رياضي / eddirasa.com",
            pageCount = 42,
            fileSizeFormatted = "6.8 MB",
            pdfUrl = "https://eddirasa.com/ens-sec/3as/genie-mecanique/",
            keySummaryPoints = listOf(
                "الهندسة الميكانيكية : دراسة نقل الحركة، المسننات، ومقاومة المواد RDM",
                "الهندسة الكهربائية : المنطق التوافقي والتعاقبي ونظام GRAFCET",
                "الهندسة المدنية : الخرسانة المسلحة وتوزيع الحمولات ومساقط المنشآت",
                "هندسة الطرائق : الكيمياء العضوية والديناميكا الحرارية والبوليمرات"
            ),
            fullTextContent = """
### الجمهورية الجزائرية الديمقراطية الشعبية
### ملخص التكنولوجيا للبكالوريا - شعبة تقني رياضي - eddirasa.com

## 1. الهندسة الميكانيكية (Génie Mécanique) :
• **نقل الحركة بالمسننات :** نسبة النقل `r = N_s / N_e = Z_e / Z_s`.
• **مقاومة المواد (RDM) :**
  - الشد والانضغاط البسيط : الإجهاد الناظمي `\sigma = N / S \le \sigma_{adm}`.
  - قانون هوك : `\Delta L = (N \times L_0) / (E \times S)`.

## 2. الهندسة الكهربائية (Génie Électrique) :
• **المنطق التوافقي :** التبسيط بواسطة جداول كارنو (Tableaux de Karnaugh).
• **المنطق التعاقبي :** القلابات (RS, JK, D)، السجلات والعدادات اللاتزامنية والمتزامنة.
• **نظام GRAFCET :** مراحل البداية، الانتقال، الشروط المنطقية والمهام المتزامنة.

## 3. الهندسة المدنية وطرائق :
• حساب الإجهادات في الروافد، ردود الأفعال، وحساب مساحات المقاطع للخرسانة المسلحة.
            """.trimIndent()
        ),

        // 15. OFFICIAL BAC ANNALS COLLECTION (حوليات البكالوريا السابقة مع التصحيح)
        EddirasaDocument(
            id = "eddirasa_bac_annale_2024",
            category = EddirasaCategory.OTHER,
            subject = BacSubjectId.FRENCH,
            titleArabic = "موضوع بكالوريا 2024 لغة فرنسية مع التصحيح النموذجي وسلم التنقيط لجميع الشعب",
            titleFrench = "Sujet Officiel BAC 2024 Français (Séries Scientifiques & Littéraires)",
            authorOrSource = "الديوان الوطني للامتحانات والمسابقات ONEC / eddirasa.com",
            pageCount = 6,
            fileSizeFormatted = "2.4 MB",
            pdfUrl = "https://eddirasa.com/ens-sec/3as/francais/annales-bac/",
            keySummaryPoints = listOf(
                "الموضوع الأول : النص التاريخي حول أحداث 8 ماي 1945 ونضال الشعب الجزائري",
                "الموضوع الثاني : النص الحجاجي حول حماية البيئة والتنمية المستدامة",
                "أسئلة الفهم وقواعد اللغة وسلم التنقيط الوزاري المفصل (20/20)",
                "النموذج الرسمي لكتابة التقرير الموضوعي والتقرير النقدي"
            ),
            fullTextContent = """
RÉPUBLIQUE ALGÉRIENNE DÉMOCRATIQUE ET POPULAIRE
MINISTÈRE DE L'ÉDUCATION NATIONALE - OFFICE NATIONAL DES EXAMENS ET CONCOURS (ONEC)
ÉPREUVE DU BACCALAURÉAT DE L'ENSEIGNEMENT SECONDAIRE - SESSION 2024
MATIÈRE : FRANÇAIS (DURÉE : 2H30 / 3H30)

SUJET 1 : LE TEXTE D'HISTOIRE
« Les manifestations du 8 mai 1945 à Sétif, Guelma et Kherrata constituent un repère fondamental dans la prise de conscience nationale. Face à la barbarie coloniale, le peuple algérien a compris que la liberté ne s'obtient que par le sacrifice suprême et la lutte armée... »

ÉLÉMENTS DU CORRIGÉ MINISTÉRIEL OFFICIEL :
1. Compréhension de l'écrit (12/14 pts) :
   - Événements relatés : Massacres du 8 mai 1945. (1.5 pt)
   - Champ lexical de la répression coloniale : massacres, barbarie, armes, martyrs. (2 pts)
   - Visée communicative de l'auteur : Dénoncer les crimes coloniaux et rendre hommage aux martyrs. (2 pts)
   - Transformations passives et discours direct/indirect. (3 pts)
2. Production écrite (6/8 pts) :
   - Présentation de la source et auteur (Accroche) : 2 pts.
   - Condensation des idées maîtresses sans jugement personnel : 3 pts.
   - Correction de la langue et cohérence textuelle : 2 pts.
            """.trimIndent()
        ),

        // 16. OFFICIAL BAC ANNALS ARABIC
        EddirasaDocument(
            id = "eddirasa_bac_annale_arabe_2024",
            category = EddirasaCategory.OTHER,
            subject = BacSubjectId.ARABIC,
            titleArabic = "موضوع بكالوريا 2024 لغة عربية مع التصحيح الرسمي لجميع الشعب",
            titleFrench = "Sujet BAC 2024 Langue Arabe & Corrigé Officiel ONEC",
            authorOrSource = "الديوان الوطني للامتحانات والمسابقات / eddirasa.com",
            pageCount = 6,
            fileSizeFormatted = "2.1 MB",
            pdfUrl = "https://eddirasa.com/ens-sec/3as/arabe/",
            keySummaryPoints = listOf(
                "الموضوع الأول : شعر الثورة التحريرية ومفدي زكريا مع أسئلة البناء الفكري",
                "الموضوع الثاني : مقال نثري في النقد الأدبي للكاتب البشير الإبراهيمي",
                "إعراب الجمل والمفردات بالتفصيل والصور البيانية وسلم التنقيط"
            ),
            fullTextContent = """
الجمهورية الجزائرية الديمقراطية الشعبية - وزارة التربية الوطنية
امتحان بكالوريا التعليم الثانوي - دورة 2024
المادة : اللغة العربية وآدابها (الشعب العلمية والأدبية)

الموضوع الأول (شعر الثورة الجزائرية) :
قال الشاعر مفدي زكريا :
نحن ثرنا فحطمنا القيودا ... وسحقنا الطغاة والكنودا
وعقدنا العزم أن تحيا الجزائر ... فاشهدوا فاشهدوا فاشهدوا

عناصر الإجابة وسلم التنقيط الرسمي :
1. البناء الفكري (08 نقاط) :
   - الفكرة العامة : عزم الشعب الجزائري وإصراره على نيل الاستقلال والحرية. (02 ن)
   - النزعة البارزة في النص : نزعة وطنية وثورية تحررية. (02 ن)
   - القيم المتضمنة في القصيدة : قيمة تاريخية، قيمة سياسية، وقيمة خلقية. (02 ن)
2. البناء اللغوي (08 نقاط) :
   - إعراب المفردات وإعراب الجمل الواقعة بين قوسين. (03 ن)
   - استخراج الصورة البيانية : « حطمنا القيودا » استعارة مكنية سر بلاغتها تجسيم المعنى وتقويته. (02 ن)
   - الاتساق والانسجام وتوظيف الروابط وحروف العطف. (03 ن)
3. التقييم النقدي / الوضعية الإدماجية (04 نقاط).
            """.trimIndent()
        ),

        // 17. OFFICIAL BAC MATH ANNALS
        EddirasaDocument(
            id = "eddirasa_bac_annale_math_2024",
            category = EddirasaCategory.OTHER,
            subject = BacSubjectId.MATH,
            titleArabic = "موضوع بكالوريا 2024 رياضيات مع الحل المفصل وسلم التنقيط شعبة علوم تجريبية",
            titleFrench = "Sujet BAC 2024 Mathématiques - Sciences Expérimentales & Corrigé",
            authorOrSource = "الديوان الوطني للامتحانات والمسابقات / eddirasa.com",
            pageCount = 8,
            fileSizeFormatted = "3.1 MB",
            pdfUrl = "https://eddirasa.com/ens-sec/3as/math/",
            keySummaryPoints = listOf(
                "التمرين الأول : المتتاليات العددية والبرهان بالتراجع وحساب المجاميع",
                "التمرين الثاني : الاحتمالات والمتغير العشوائي وقانون الاحتمال",
                "التمرين الثالث : الهندسة في الفضاء والجداء السلمي",
                "مسألة شاملة : دراسة دالة أسية كاملة مع المناقشة البيانية وحساب التكامل"
            ),
            fullTextContent = """
الجمهورية الجزائرية الديمقراطية الشعبية - امتحان بكالوريا 2024
مادة الرياضيات - شعبة العلوم التجريبية

المسألة الشاملة (07 نقاط) :
لتكن الدالة `f` المعرفة على `\mathbb{R}` بـ : `f(x) = (2x - 1)e^x + 1`
1. دراسة اتجاه تغير الدالة `f` وتشكيل جدول تغيراتها.
2. إثبات أن المنحنى يقبل مستقيماً مقارباً عند `-\infty`.
3. حساب المشتق الثاني ونقطة الانعطاف وتعيين معادلة المماس عند `x = 0`.
4. حساب المساحة المحصورة بين المنحنى والمستقيمات المقاربة بالتكامل بالتجزئة.

الحل النموذجي وسلم التنقيط المفصل متوفر بجميع الخطوات الرياضية.
            """.trimIndent()
        )
    )
}
