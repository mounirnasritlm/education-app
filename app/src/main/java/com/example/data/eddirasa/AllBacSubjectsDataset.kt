package com.example.data.eddirasa

import com.example.domain.models.BacSubjectId
import com.example.domain.models.BacSubjectInfo

object AllBacSubjectsDataset {

    val allSubjects: List<BacSubjectInfo> = listOf(
        BacSubjectInfo(
            id = BacSubjectId.FRENCH,
            coefficientsByBranch = mapOf("SE" to 2, "M" to 2, "TM" to 2, "GE" to 2, "LP" to 3, "LE" to 4),
            summaryDescription = "مادة أساسية في جميع الشعب تركز على النص التاريخي، النص الحجاجي، النداء والتقرير الموضوعي.",
            keyExamProjects = listOf(
                "Projet 1 : Le texte d'histoire et d'événements majeurs (1954-1962)",
                "Projet 2 : Le débat d'idées et la confrontation d'opinions",
                "Projet 3 : L'appel exhortatif et la mobilisation citoyenne",
                "La production écrite : Le compte-rendu objectif et critique"
            ),
            defaultTeacherWelcomeMessage = "مرحباً بك! أنا أستاذك لمادة اللغة الفرنسية 3AS. جاهز لمساعدتك في فهم النصوص، الروابط المنطقية، وصياغة التقرير الموضوعي (Compte-Rendu) بدقة.",
            eddirasaCategoryUrl = "https://eddirasa.com/en/ens-sec/3as/french-language/"
        ),
        BacSubjectInfo(
            id = BacSubjectId.ARABIC,
            coefficientsByBranch = mapOf("SE" to 2, "M" to 2, "TM" to 2, "GE" to 2, "LP" to 6, "LE" to 5),
            summaryDescription = "الشعر والمنثور، عصر الضعف والانحطاط، شعر المنفى والمهجر، القضية الفلسطينية، المقال والمرافعة النقدية.",
            keyExamProjects = listOf(
                "الوحدة 1 : عصر الضعف والانحطاط (المدائح النبوية والزهد)",
                "الوحدة 2 : شعر المنفى والنزعة الإنسانية والقومية (المهجر)",
                "الوحدة 3 : الأدب الملتزم والثورة التحريرية والقضية الفلسطينية",
                "الوحدة 4 : النثر العلمي المتأدب وفن المقال الصحفي والنقدي",
                "البناء اللغوي : الإعراب التقديري، إعراب إذ وإذا، الجموع والصور البيانية"
            ),
            defaultTeacherWelcomeMessage = "أهلاً بك يا بطل! أنا أستاذ اللغة العربية وآدابها لبكالوريا 2026. سأساعدك في ضبط إعراب إذ وإذا، النزعات والقيم، وتلخيص النصوص وتقنيات البناء الفكري واللغوي.",
            eddirasaCategoryUrl = "https://eddirasa.com/ens-sec/3as/arabe/"
        ),
        BacSubjectInfo(
            id = BacSubjectId.MATH,
            coefficientsByBranch = mapOf("SE" to 5, "M" to 7, "TM" to 6, "GE" to 5, "LP" to 2, "LE" to 2),
            summaryDescription = "الدوال العددية والأسية واللوغارتمية، المتتاليات العددية، الهندسة الفضائية، الاحتمالات والأعداد المركبة.",
            keyExamProjects = listOf(
                "المحور 1 : الدوال العددية، النهايات، الاستمرارية، ونظرية القيم المتوسطة",
                "المحور 2 : الدوال الأسية واللوغاريتمية النيبيرية والدراسة البيانية",
                "المحور 3 : المتتاليات العددية والبرهان بالتراجع ونهاية متتالية",
                "المحور 4 : الاحتمالات الشرطية والمتغيرات العشوائية وقانون برنولي",
                "المحور 5 : الأعداد المركبة والتحويلات النقطية (لشعبة الرياضيات والتقني)"
            ),
            defaultTeacherWelcomeMessage = "مرحباً بك في فضاء الرياضيات لبكالوريا 2026! اسألني عن أي تمرين في الدوال، المتتاليات، حساب النهايات، أو مناقشة الوسيط البياني.",
            eddirasaCategoryUrl = "https://eddirasa.com/ens-sec/3as/math/"
        ),
        BacSubjectInfo(
            id = BacSubjectId.PHYSICS,
            coefficientsByBranch = mapOf("SE" to 5, "M" to 6, "TM" to 6, "GE" to 0, "LP" to 0, "LE" to 0),
            summaryDescription = "المتابعة الزمنية لتحول كيميائي، الميكانيك وحركة الكواكب والقذائف، الظواهر الكهربائية RC و RL، التحولات النووية والأحماض والأسس.",
            keyExamProjects = listOf(
                "الوحدة 1 : المتابعة الزمنية لتحول كيميائي في وسط مائي وسرعة التفاعل",
                "الوحدة 2 : تطور جملة ميكانيكية (قوانين نيوتن، حركة الأقمار والكواكب، القذائف)",
                "الوحدة 3 : الظواهر الكهربائية (ثنائي القطب RC وثنائي القطب RL والاهتزازات)",
                "الوحدة 4 : تطور جملة كيميائية نحو حالة التوازن (الأحماض والأسس وpH)",
                "الوحدة 5 : التحولات النووية (النشاط الإشعاعي، التناقص الإشعاعي، وطاقة الربط)"
            ),
            defaultTeacherWelcomeMessage = "مرحباً بك يا عالم المستقبل! أنا أستاذ العلوم الفيزيائية والكيمياء 3AS. سأساعدك في حل تمارين البكالوريا وتفسير المنحنيات والمعادلات التفاضلية وقوانين نيوتن.",
            eddirasaCategoryUrl = "https://eddirasa.com/ens-sec/3as/physique/"
        ),
        BacSubjectInfo(
            id = BacSubjectId.SCIENCE,
            coefficientsByBranch = mapOf("SE" to 6, "M" to 0, "TM" to 0, "GE" to 0, "LP" to 0, "LE" to 0),
            summaryDescription = "تركيب البروتين، العلاقة بين بنية ووظيفة البروتين، النشاط الأنزيمي، المناعة والاتصال العصبي.",
            keyExamProjects = listOf(
                "المجال 1 : التخصص الوظيفي للبروتينات (استنساخ وترجمة، بنية الأنزيم)",
                "المجال 2 : دور البروتينات في الدفاع عن الذات (المناعة الخلطية والخلوية)",
                "المجال 3 : دور البروتينات في الاتصال العصبي والكمونات الغشائية",
                "المنهجية الحديثة : التحليل والاستدلال العلمي والمهمة المركبة مع كتابة نص علمي دقيق"
            ),
            defaultTeacherWelcomeMessage = "أهلاً بك في مادة علوم الطبيعة والحياة! سأدربك على منهجية الاستدلال العلمي الجديدة، صياغة الفرضيات، وحل وضعيات الإدماج والنصوص العلمية.",
            eddirasaCategoryUrl = "https://eddirasa.com/ens-sec/3as/science/"
        ),
        BacSubjectInfo(
            id = BacSubjectId.ISLAMIC,
            coefficientsByBranch = mapOf("SE" to 2, "M" to 2, "TM" to 2, "GE" to 2, "LP" to 2, "LE" to 2),
            summaryDescription = "العقيدة وأثرها، وسائل القرآن لتثبيت العقيدة، الصحة النفسية والجسمية، مقاصد الشريعة، الميراث والربا.",
            keyExamProjects = listOf(
                "الدرس 1 : العقيدة الإسلامية وأثرها على الفرد والمجتمع",
                "الدرس 2 : وسائل القرآن الكريم في تثبيت العقيدة الإسلامية",
                "الدرس 3 : الإسلام والرسالات السماوية السابقة وتحريفها",
                "الدرس 4 : مقاصد الشريعة الإسلامية (الضروريات، الحاجيات، التحسينيات)",
                "الدرس 5 : الربا وأنواعه، المعاملات المالية الجائزة، وأحكام الميراث"
            ),
            defaultTeacherWelcomeMessage = "السلام عليكم ورحمة الله! أنا أستاذ مادة العلوم الإسلامية 3AS. سأساعدك في حفظ وفهم الدروس، استخراج الفوائد والأحكام، وضمان العلامة الكاملة 20/20 بإذن الله.",
            eddirasaCategoryUrl = "https://eddirasa.com/ens-sec/3as/islamique/"
        ),
        BacSubjectInfo(
            id = BacSubjectId.HISTORY_GEO,
            coefficientsByBranch = mapOf("SE" to 2, "M" to 2, "TM" to 2, "GE" to 4, "LP" to 4, "LE" to 2),
            summaryDescription = "الحرب الباردة وبروز الصراع، الثورة الجزائرية التحريرية، حركة عدم الانحياز، القوى الاقتصادية الكبرى (أمريكا، أوروبا، آسيا).",
            keyExamProjects = listOf(
                "تاريخ 1 : بروز الصراع وتشكل العالم وتراجع الاستعمار التقليدي (1945-1989)",
                "تاريخ 2 : العمل المسلح ورد فعل الاستعمار (الثورة الجزائرية 1954-1962)",
                "جغرافيا 1 : إشكالية التقدم والتخلف والمبادلات والتنقلات في العالم (البترول والقمح)",
                "جغرافيا 2 : القوى الاقتصادية الكبرى : الولايات المتحدة، الاتحاد الأوروبي، شرق وجنوب شرق آسيا",
                "منهجية كتابة مقال تاريخي وجغرافي مع مقدمة وإشكالية وخاتمة وتوقيع على الخرائط"
            ),
            defaultTeacherWelcomeMessage = "مرحباً بك! أنا أستاذ التاريخ والجغرافيا للبكالوريا. سأساعدك في حفظ التواريخ والشخصيات والمصطلحات وكتابة المقال النموذجي والتعليق على الجداول والخرائط.",
            eddirasaCategoryUrl = "https://eddirasa.com/ens-sec/3as/histoire-geo/"
        ),
        BacSubjectInfo(
            id = BacSubjectId.PHILOSOPHY,
            coefficientsByBranch = mapOf("SE" to 2, "M" to 2, "TM" to 2, "GE" to 2, "LP" to 6, "LE" to 3),
            summaryDescription = "المشكلة والإشكالية، السؤال العلمي والفلسفي، الرياضيات والمطلقية، العلوم التجريبية والإنسانية، الشعور واللاشعور، الأخلاق والسياسة.",
            keyExamProjects = listOf(
                "المحور 1 : المشكلة العلمية والإشكالية الفلسفية (المقارنة والجدل)",
                "المحور 2 : فلسفة العلوم : أصل المفاهيم الرياضية، البيولوجيا، والعلوم الإنسانية",
                "المحور 3 : الشعور واللاشعور، الذاكرة والخيال، اللغة والفكر (للشعب الأدبية)",
                "المحور 4 : الأخلاق بين المطلق والنسبي، العدالة والحق والواجب، الشغل والسياسة",
                "طرق كتابة المقال الفلسفي : الطريقة الجدلية، المقارنة، الاستقصاء بالوضع، وتحليل نص"
            ),
            defaultTeacherWelcomeMessage = "مرحباً بك في عالم الفلسفة والتفكير النقدي! سأعلمك كيفية بناء مقالة فلسفية ممتازة وفق منهجية الاستقصاء والجدل مع الاستشهاد بأقوال الفلاسفة والحجج الواقعية.",
            eddirasaCategoryUrl = "https://eddirasa.com/ens-sec/3as/philo/"
        ),
        BacSubjectInfo(
            id = BacSubjectId.ENGLISH,
            coefficientsByBranch = mapOf("SE" to 2, "M" to 2, "TM" to 2, "GE" to 2, "LP" to 3, "LE" to 5),
            summaryDescription = "Ethics in Business (Corruption & Fraud), Ancient Civilizations, Education in the World, Astronomy and Safety First.",
            keyExamProjects = listOf(
                "Unit 1: Ethics in Business (Counterfeiting, Bribery, Child Labor & Corruption)",
                "Unit 2: Ancient Civilizations (Mesopotamia, Ancient Egypt, Greece & Phoenicians)",
                "Unit 3: Education: School Matters (Educational systems comparison)",
                "Unit 4: Safety First & Advertising (Food safety, organic agriculture)",
                "Grammar & Writing: Expressing wish, condition, passive voice, and argumentative composition"
            ),
            defaultTeacherWelcomeMessage = "Welcome to English for BAC 2026! I am your AI English Teacher. Ask me about grammar rules, reading comprehension, vocabulary, and paragraph writing techniques.",
            eddirasaCategoryUrl = "https://eddirasa.com/ens-sec/3as/anglais/"
        ),
        BacSubjectInfo(
            id = BacSubjectId.GESTION,
            coefficientsByBranch = mapOf("SE" to 0, "M" to 0, "TM" to 0, "GE" to 6, "LP" to 0, "LE" to 0),
            summaryDescription = "التسيير المحاسبي والمالي، أعمال نهاية السنة، الميزانية الوظيفية، القانون (عقد العمل، الشركة) والاقتصاد والمناجمنت.",
            keyExamProjects = listOf(
                "الوحدة 1 : أعمال نهاية السنة والتسويات (الاهتلاكات وخسائر القيمة)",
                "الوحدة 2 : حساب النتائج وتحليل السيولة والميزانية الوظيفية",
                "الوحدة 3 : التكاليف والمنتوجات وجداول الفروقات",
                "القانون والاقتصاد : السوق والأسعار، التجارة الخارجية، النقود والبنوك، عقد العمل والشركات"
            ),
            defaultTeacherWelcomeMessage = "أهلاً بتلاميذ شعبة التسيير والاقتصاد! أنا أستاذكم لمواد التسيير المحاسبي والمالي والقانون والاقتصاد. سأساعدكم في القيود المحاسبية وجداول نهاية السنة.",
            eddirasaCategoryUrl = "https://eddirasa.com/ens-sec/3as/gestion-economie/"
        ),
        BacSubjectInfo(
            id = BacSubjectId.TECH_ENGINEERING,
            coefficientsByBranch = mapOf("SE" to 0, "M" to 0, "TM" to 7, "GE" to 0, "LP" to 0, "LE" to 0),
            summaryDescription = "الهندسة الميكانيكية، الهندسة الكهربائية (المنطق والدارات)، الهندسة المدنية (الهياكل)، وهندسة الطرائق (الكيمياء العضوية).",
            keyExamProjects = listOf(
                "هندسة ميكانيكية : نقل الحركة، المسننات، التعيين والدراسة التصميمية",
                "هندسة كهربائية : الدارات التوافقية والتعاقبية، المتمن (GRAFCET) والمحركات",
                "هندسة مدنية : ميكانيك النقطة المادية والمقاومة والخرسانة المسلحة والمساقط",
                "هندسة طرائق : الكيمياء العضوية، البوليمرات، التحليل والحراريات"
            ),
            defaultTeacherWelcomeMessage = "مرحباً بمهندسي المستقبل (شعبة تقني رياضي)! أنا أستاذ التكنولوجيا لمساعدتكم في حل مواضيع الهندسة الميكانيكية والكهربائية والمدنية والطرائق.",
            eddirasaCategoryUrl = "https://eddirasa.com/ens-sec/3as/genie-civil/"
        )
    )
}
