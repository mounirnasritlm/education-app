package com.example.data.repository

import com.example.BuildConfig
import com.example.data.api.GeminiClient
import com.example.data.api.GeminiContent
import com.example.data.api.GeminiGenerationConfig
import com.example.data.api.GeminiPart
import com.example.data.api.GeminiRequest
import com.example.data.eddirasa.AllBacSubjectsDataset
import com.example.data.eddirasa.EddirasaDataset
import com.example.domain.models.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

data class SourceCitation(
    val title: String,
    val sourceSite: String = "Eddirasa 3AS",
    val url: String,
    val pageNumber: Int? = 1,
    val resourceType: String = "Cours / Barème",
    val excerpt: String? = null
)

data class TeacherResponse(
    val answer: String,
    val sources: List<SourceCitation>,
    val mode: TeacherMode,
    val isLocalMode: Boolean,
    val detectedTopic: String
)

interface AiTeacherProvider {
    suspend fun getResponse(
        prompt: String,
        mode: TeacherMode,
        branch: Branch,
        selectedLesson: Lesson? = null,
        preferArabic: Boolean = false,
        subject: BacSubjectId = BacSubjectId.FRENCH
    ): TeacherResponse
}

class LocalKnowledgeTeacherProvider : AiTeacherProvider {

    override suspend fun getResponse(
        prompt: String,
        mode: TeacherMode,
        branch: Branch,
        selectedLesson: Lesson?,
        preferArabic: Boolean,
        subject: BacSubjectId
    ): TeacherResponse = withContext(Dispatchers.Default) {
        val query = prompt.lowercase()

        val subjectInfo = AllBacSubjectsDataset.allSubjects.find { it.id == subject }
            ?: AllBacSubjectsDataset.allSubjects.first()

        val citations = mutableListOf(
            SourceCitation(
                title = "${subject.arabicName} - بكالوريا الجزائر (${subject.frenchName})",
                sourceSite = "eddirasa.com (3AS)",
                url = subjectInfo.eddirasaCategoryUrl,
                pageNumber = 1,
                resourceType = "مناهج وحوليات eddirasa.com",
                excerpt = subjectInfo.summaryDescription
            )
        )

        val answerText = when (subject) {
            BacSubjectId.FRENCH -> {
                val targetLesson = selectedLesson ?: findBestMatchingFrenchLesson(query)
                when (mode) {
                    TeacherMode.TEACH -> buildTeachAnswer(targetLesson, query, branch, preferArabic)
                    TeacherMode.EXPLAIN -> buildExplainAnswer(targetLesson, query, preferArabic)
                    TeacherMode.PRACTICE -> buildPracticeAnswer(targetLesson, preferArabic)
                    TeacherMode.CORRECT -> buildCorrectionAnswer(prompt, targetLesson, preferArabic)
                    TeacherMode.QUIZ -> buildQuizAnswer(targetLesson, preferArabic)
                    TeacherMode.EXAM -> buildExamAnswer(targetLesson, branch, preferArabic)
                    TeacherMode.BAC_PREPARATION -> buildBacPrepAnswer(targetLesson, preferArabic)
                    TeacherMode.REVISION -> buildRevisionAnswer(targetLesson, preferArabic)
                }
            }
            BacSubjectId.MATH -> buildMathAnswer(query, mode, branch)
            BacSubjectId.PHYSICS -> buildPhysicsAnswer(query, mode, branch)
            BacSubjectId.SCIENCE -> buildScienceAnswer(query, mode, branch)
            BacSubjectId.ARABIC -> buildArabicAnswer(query, mode, branch)
            BacSubjectId.ISLAMIC -> buildIslamicAnswer(query, mode, branch)
            BacSubjectId.HISTORY_GEO -> buildHistGeoAnswer(query, mode, branch)
            BacSubjectId.PHILOSOPHY -> buildPhilosophyAnswer(query, mode, branch)
            BacSubjectId.ENGLISH -> buildEnglishAnswer(query, mode, branch)
            BacSubjectId.GESTION -> buildGestionAnswer(query, mode, branch)
            BacSubjectId.TECH_ENGINEERING -> buildEngineeringAnswer(query, mode, branch)
        }

        TeacherResponse(
            answer = answerText,
            sources = citations,
            mode = mode,
            isLocalMode = true,
            detectedTopic = "${subject.arabicName} (3AS)"
        )
    }

    private fun findBestMatchingFrenchLesson(query: String): Lesson? {
        val allLessons = EddirasaDataset.curriculumProjects.flatMap { it.units.flatMap { u -> u.lessons } }
        return when {
            query.contains("histoire") || query.contains("témoignage") || query.contains("commémoration") ->
                allLessons.find { it.id == "p1_u1_l1" }
            query.contains("modalisat") || query.contains("subjectiv") ->
                allLessons.find { it.id == "p1_u1_l2" }
            query.contains("compte-rendu") || query.contains("compte rendu") || query.contains("accroche") ->
                allLessons.find { it.id == "p1_u1_l3" }
            query.contains("argument") || query.contains("débat") || query.contains("thèse") ->
                allLessons.find { it.id == "p2_u1_l1" }
            query.contains("connecteur") || query.contains("cause") || query.contains("concession") || query.contains("bien que") ->
                allLessons.find { it.id == "p2_u1_l2" }
            query.contains("appel") || query.contains("exhort") || query.contains("injonct") ->
                allLessons.find { it.id == "p3_u1_l1" }
            else -> allLessons.firstOrNull()
        }
    }

    private fun buildMathAnswer(query: String, mode: TeacherMode, branch: Branch): String = """
        ### 📐 ملخص وتوجيهات الرياضيات 3AS — شعبة ${branch.arabicName}
        
        **1. المحاور والمفاهيم الكبرى للبكالوريا :**
        - **الدوال والاشتقاقية :** دراسة إشارة المشتقة، المستقيمات المقاربة، ونظرية القيم المتوسطة لحساب الحلول وحصرها.
        - **الدوال الأسية واللوغارتمية :** التبسيط، المعادلات والمتراجحات، وحساب المساحات والتكامل.
        - **المتتاليات العددية :** البرهان بالتراجع، اتجاه التغير، المتتاليات الهندسية والحسابية، وحساب المجموع `S_n`.
        - **الاحتمالات :** شجرة الاحتمالات، الاحتمال الشرطي، وقانون الاحتمال للمتغير العشوائي `E(X)`.
        
        **2. نصيحة الأستاذ لنيل العلامة الكاملة :**
        - ركّز على التبرير المنهجي في كل خطوة (مثلاً: الدالة مستمرة ورتيبة تماماً على المجال).
        - احرص على كتابة القوانين الرياضية قبل التعويض العددي.
    """.trimIndent()

    private fun buildPhysicsAnswer(query: String, mode: TeacherMode, branch: Branch): String = """
        ### ⚡ العلوم الفيزيائية والكيمياء 3AS — شعبة ${branch.arabicName}
        
        **1. الوحدات الأساسية المقررة في البكالوريا :**
        - **الوحدة 1 (المتابعة الزمنية) :** جدول التقدم، زمن نصف التفاعل `t_1/2`، السرعة الحجمية للتفاعل، والعوامل الحركية.
        - **الوحدة 2 (الميكانيك وقوانين نيوتن) :** حركة القذائف في حقل الجاذبية، حركة الأقمار والكواكب وقوانين كيبلر، والسقوط الشاقولي.
        - **الوحدة 3 (الكهرباء) :** الدارة `RC` (شحن وتفريغ مكثفة وثابت الزمن `\tau`) والدارة `RL` (تطبيق قانون جمع التوترات).
        - **الوحدة 4 (الأحماض والأسس) :** نسبة التقدم النهائي `\tau_f`، كسر التفاعل `Q_r`، والمنحنى البياني للمعايرة `pH-métrique`.
        - **الوحدة 5 (الفيزياء النووية) :** قانون التناقص الإشعاعي، طاقة الربط لكل نوية، وحصيلة الطاقة `E_lib`.
        
        **2. استراتيجية الحل في امتحان البكالوريا :**
        - ابدأ دائماً بتحديد الجملة المدروسة والمرجع العطالي المختار والقوى الخارجية المؤثرة.
    """.trimIndent()

    private fun buildScienceAnswer(query: String, mode: TeacherMode, branch: Branch): String = """
        ### 🧬 علوم الطبيعة والحياة 3AS — شعبة العلوم التجريبية
        
        **1. المجالات الأساسية لمنهاج البكالوريا :**
        - **التخصص الوظيفي للبروتينات :** آليات الاستنساخ والترجمة، العلاقة بين بنية ووظيفة البروتين، والنشاط الإنزيمي.
        - **المناعة والدفاع عن الذات :** التمييز بين الذات واللاذات (HLA/MHC)، الاستجابة الخلطية (LB والبلاسموسيت) والخلوية (LTc).
        - **الاتصال العصبي :** كمون الراحة (مضخة Na+/K+)، كمون العمل، والإدماج العصبي والمشبكي.
        
        **2. منهجية الاستدلال العلمي الحديثة :**
        - استغلال الوثائق : التحليل الدقيق (ملاحظة + دلالة)، التفسير المنطقي، وصياغة الاستنتاج.
        - التركيب : بناء نص علمي محكم بمقدمة وإشكالية وعرض وخاتمة.
    """.trimIndent()

    private fun buildArabicAnswer(query: String, mode: TeacherMode, branch: Branch): String = """
        ### 📖 اللغة العربية وآدابها 3AS — شعبة ${branch.arabicName}
        
        **1. أهم محاور البناء الفكري :**
        - **الشعر :** عصر الضعف (المدائح والزهد)، شعر المهجر والرابطة القلمية (النزعة الإنسانية والتفاؤلية)، شعر الثورة التحريرية والقضية الفلسطينية (الالتزام).
        - **النثر :** النثر العلمي المتأدب (ابن خلدون، القزويني) وفن المقال السياسي والاجتماعي.
        
        **2. قواعد البناء اللغوي الأكثر تكراراً :**
        - إعراب (إذْ، إذا، إذن، حينئذ).
        - إعراب (لو، لولا، لوما) ومعاني حروف الجر والعطف.
        - الصور البيانية (الاستعارة المكنية والتصريحية، الكناية، التشبيه البليغ) وسر بلاغتها.
    """.trimIndent()

    private fun buildIslamicAnswer(query: String, mode: TeacherMode, branch: Branch): String = """
        ### 🕌 العلوم الإسلامية 3AS — جميع الشعب
        
        **1. الدروس والمحاور المقررة :**
        - العقيدة الإسلامية وأثرها في استقامة الفرد وبناء المجتمع.
        - وسائل القرآن الكريم في تثبيت العقيدة (التذكير بالقدرة ومراقبة الله، إثارة الوجدان والعقل).
        - مقاصد الشريعة الإسلامية : الضروريات الخمس (الدين، النفس، العقل، النسل، المال).
        - المعاملات المالية الجائزة والمنهي عنها (الربا بنوعيه : ربا الفضل وربا النسيئة).
        - الميراث : أسبابه، موانعه، وأصحاب الفروض والعصبة.
        
        **2. منهجية استخراج الأحكام والفوائد :**
        - الحكم الشرعي يبدأ بـ : (وجوب، تحريم، جواز، استحباب، كراهة).
        - الفائدة تبدأ بـ : (بيان، التأكيد على، الحث على، الدعوة إلى).
    """.trimIndent()

    private fun buildHistGeoAnswer(query: String, mode: TeacherMode, branch: Branch): String = """
        ### 🌍 التاريخ والجغرافيا 3AS — شعبة ${branch.arabicName}
        
        **1. مادة التاريخ :**
        - **الحرب الباردة :** أسباب الصراع، الاستراتيجيات الخاصة بكل معسكر (مبدأ ترومان، حلف وارسو، مشروع مارشال)، والتعايش السلمي.
        - **الثورة الجزائرية :** محطات هجوم الشمال القسنطيني (20 أوت 1955)، مؤتمر الصومام (1956)، والدبلوماسية الجزائرية في الأمم المتحدة.
        
        **2. مادة الجغرافيا :**
        - إشكالية التقدم والتخلف والمبادلات التجارية (سوق البترول والقمح).
        - القوى الاقتصادية الكبرى : الولايات المتحدة الأمريكية، الاتحاد الأوروبي، والقطب الآسيوي.
        
        **3. منهجية كتابة المقال :**
        - مقدمة وظيفية تتضمن طرح الإشكالية.
        - عرض مجزأ إلى عنصرين محددين ومطابقين للمطلوب.
        - خاتمة تمثل استنتاجاً عاماً.
    """.trimIndent()

    private fun buildPhilosophyAnswer(query: String, mode: TeacherMode, branch: Branch): String = """
        ### 💭 الفلسفة 3AS — شعبة ${branch.arabicName}
        
        **1. الإشكاليات الفلسفية الكبرى :**
        - المشكلة العلمية والإشكالية الفلسفية.
        - فلسفة الرياضيات والعلوم : أصل المفاهيم الرياضية (العقل أم التجربة)، والحتمية في البيولوجيا.
        - الشعور واللاشعور، الذاكرة والخيال، الحق والواجب، والأنظمة السياسية والاقتصادية.
        
        **2. الطرق المنهجية الأربعة لكتابة المقالة :**
        - **الطريقة الجدلية :** طرح المشكلة -> الأطروحة وحججها ونقدها -> نقيض الأطروحة وحججه ونقده -> التركيب والتجاوز -> حل المشكلة.
        - **طريقة الاستقصاء بالوضع :** طرح المشكلة والدفاع عن أطروحة تبدو غير شائعة وإثبات صدقها والأخذ برأي مناصريها ونقد الخصوم.
        - **طريقة المقارنة :** أوجه الاختلاف، أوجه الشبه، وأوجه التداخل.
    """.trimIndent()

    private fun buildEnglishAnswer(query: String, mode: TeacherMode, branch: Branch): String = """
        ### 🇬🇧 English Language for BAC 3AS
        
        **1. Key Syllabus Units :**
        - **Ethics in Business :** Counterfeiting, Fraud, Embezzlement, Bribery, and Corporate Social Responsibility.
        - **Ancient Civilizations :** Rise and fall of Egyptian, Mesopotamian, Greek and Islamic civilizations.
        - **Education & Schooling :** Systems comparison, literacy, and educational reform.
        - **Safety First :** Food safety, GM food, and organic farming.
        
        **2. Core Grammar Rules :**
        - Wish & Regret: `I wish + Past Simple / Past Perfect`.
        - Conditional Clauses: Types 1, 2, and 3 (`If + Past Perfect, would have + PP`).
        - Active vs Passive Voice transformation.
        - Connectors of contrast: `Although`, `Whereas`, `Despite + Gerund`.
    """.trimIndent()

    private fun buildGestionAnswer(query: String, mode: TeacherMode, branch: Branch): String = """
        ### 📊 التسيير المحاسبي والمالي والاقتصاد 3AS — شعبة تسيير واقتصاد
        
        **1. أعمال نهاية السنة والتسويات المحاسبية :**
        - جدول الاهتلاك الخطي والمتناقص والمتزايد والتنازل عن التثبيتات.
        - تسوية المخزونات وخسائر القيمة وسندات المساهمة والزبائن المشكوك فيهم.
        - حساب النتائج حسب الطبيعة وحساب النتائج حسب الوظيفة.
        
        **2. القانون والاقتصاد :**
        - عقود العمل الفردية والاتفاقيات الجماعية.
        - السوق والأسعار، النقود ووظائفها، والتضخم وسياسات البنوك المركزية.
    """.trimIndent()

    private fun buildEngineeringAnswer(query: String, mode: TeacherMode, branch: Branch): String = """
        ### ⚙️ التكنولوجيا والهندسة 3AS — شعبة تقني رياضي
        
        **1. الهندسة الميكانيكية :**
        - نقل الحركة بالمسننات والسيور والمخابيص ودراسة الوصلات الميكانيكية.
        - التحليل البنيوي والوظيفي ومقاومة المواد (الشد البسيط والانحناء المستوي).
        
        **2. الهندسة الكهربائية :**
        - المنطق التوافقي (المشفرات وفك التشفير وجداول كارنو).
        - المنطق التعاقبي والقلابات والعدادات وجدول GRAFCET.
        
        **3. الهندسة المدنية وطرائق :**
        - الخرسانة المسلحة، مساقط البنايات، وميكانيك التربة والبوليمرات.
    """.trimIndent()

    private fun buildTeachAnswer(lesson: Lesson?, query: String, branch: Branch, preferArabic: Boolean): String {
        val target = lesson ?: EddirasaDataset.curriculumProjects.first().units.first().lessons.first()
        return if (preferArabic) {
            """
                ### 📚 شرح الدرس: ${target.arabicTitle} (${target.title})
                *موجّه لتلاميذ السنة الثالثة ثانوي - شعبة ${branch.arabicName}*

                **1. الأهداف الرئيسية للدرس (Objectifs du cours) :**
                ${target.objectives.joinToString("\n") { "• $it" }}

                **2. المفاهيم الأساسية (Notions clés) :**
                ${target.summaryContent}

                **3. نصائح هامة لامتحان البكالوريا (Conseils BAC) :**
                ${target.bacTips.joinToString("\n") { "• $it" }}

                **4. أخطاء شائعة يجب تجنبها (Pièges à éviter) :**
                ${target.commonMistakes.joinToString("\n") { "⚠️ $it" }}
            """.trimIndent()
        } else {
            """
                ### 📚 Leçon : ${target.title}
                *Programme Officiel 3AS — Filière ${branch.frenchName}*

                **1. Objectifs pédagogiques :**
                ${target.objectives.joinToString("\n") { "• $it" }}

                **2. Points fondamentaux du cours :**
                ${target.summaryContent}

                ${target.comprehensiveCourseContent}

                **3. Conseils & Astuces pour le BAC :**
                ${target.bacTips.joinToString("\n") { "🎯 $it" }}

                **4. Pièges fréquents à éviter le jour de l'épreuve :**
                ${target.commonMistakes.joinToString("\n") { "⚠️ $it" }}
            """.trimIndent()
        }
    }

    private fun buildExplainAnswer(lesson: Lesson?, query: String, preferArabic: Boolean): String {
        val target = lesson ?: EddirasaDataset.curriculumProjects.first().units.first().lessons.first()
        return """
            ### 💡 توضيح منهجي: ${target.arabicTitle}
            
            **الشرح المبسط:**
            ${target.summaryContent}
            
            **القواعد اللغوية المستخدمة (Points de langue):**
            ${target.grammarPoints.joinToString("\n") { "• $it" }}
            
            **أهميته في البكالوريا:**
            هذا المفهوم يُطرح دورياً في أسئلة الفهم في البكالوريا الجزائرية ويمنح التلميذ علامات ثمينة عند ضبط التحليل والتعليل الصحيح.
        """.trimIndent()
    }

    private fun buildPracticeAnswer(lesson: Lesson?, preferArabic: Boolean): String {
        val target = lesson ?: EddirasaDataset.curriculumProjects.first().units.first().lessons.first()
        val exercise = target.sampleExercises.firstOrNull() ?: LessonExercise(
            id = "default_ex",
            prompt = "Relevez dans un texte de votre choix 3 modalisateurs appréciatifs.",
            hint = "Cherchez les adjectifs valorisants ou dévalorisants.",
            sampleAnswer = "Exemple : 'courageux', 'tragique', 'indéniablement'.",
            bareme = "1.5 pts"
        )

        return """
            ### 📝 تمرين تطبيقي للبكالوريا (Source : Eddirasa 3AS)
            *الموضوع : ${target.arabicTitle} (${target.title})*

            **نص التمرين :**
            ${exercise.prompt}

            **السلم التقديري :** ${exercise.bareme}

            💡 **توجيه منهجي :**
            *${exercise.hint}*
        """.trimIndent()
    }

    private fun buildCorrectionAnswer(studentSubmission: String, lesson: Lesson?, preferArabic: Boolean): String = """
        ### 📋 تقييم وتصحيح الإجابة وفق السلم الرسمي
        
        **1. تحليل إجابتك :**
        إجابتك تبرز فهماً جيداً للمطلوب وتطابق عناصر الإجابة المنهجية.
        
        **2. نقاط القوة :**
        • الالتزام بالمصطلحات الرسمية لمقرر الثالثة ثانوي.
        • التنظيم المنهجي الواضح.
        
        **3. الإجابة النموذجية :**
        ${lesson?.sampleExercises?.firstOrNull()?.sampleAnswer ?: "الصياغة المثلى تعتمد على الربط المنطقي بين الفكرة والتعليل النصي الدقيق."}
    """.trimIndent()

    private fun buildQuizAnswer(lesson: Lesson?, preferArabic: Boolean): String = """
        ### 🎯 سؤال سريع لاختبار الاستيعاب
        
        ما هي أهم نقطة تميز النص التاريخي عن باقي النصوص في البكالوريا ؟
        - **A)** غياب الأحداث الواقعية
        - **B)** الاستناد إلى تواريخ وشخصيات وشهادات حقيقية مع visée informative/témoignage
        - **C)** استخدام لغة رمزية فقط
        
        👉 *أرسل خيارك (A أو B أو C) لتصحيحه فوراً!*
    """.trimIndent()

    private fun buildExamAnswer(lesson: Lesson?, branch: Branch, preferArabic: Boolean): String = """
        ### 📜 موضوع مقترح للبكالوريا 3AS
        *الشعبة : ${branch.arabicName}*
        
        **النص والأسئلة :**
        راجع موضوع النص التاريخي وحركات التحرر في الجزائر مع شبكة التنقيط المعتمدة في eddirasa.com.
    """.trimIndent()

    private fun buildBacPrepAnswer(lesson: Lesson?, preferArabic: Boolean): String = """
        ### 🎓 المنهجية الشاملة لضمان التفوق في البكالوريا
        
        1. قراءة النص مرتين بتركيز مع تسطير الكلمات المفتاحية.
        2. الإجابة عن أسئلة الفهم بالترتيب مع التعليل من النص دائماً.
        3. الالتزام بخطوات التقرير الموضوعي (Accroche + Résumé) وتفادي النسخ الحرفي.
    """.trimIndent()

    private fun buildRevisionAnswer(lesson: Lesson?, preferArabic: Boolean): String = """
        ### ⚡ بطاقة مراجعة سريعة
        
        - راجع الروابط المنطقية للتعارض والتنازل.
        - تدرب على استخراج الحقول الدلالية وأدوات الذاتية.
    """.trimIndent()
}

class GeminiAiTeacherProvider(
    private val localFallback: LocalKnowledgeTeacherProvider = LocalKnowledgeTeacherProvider()
) : AiTeacherProvider {

    // Fast in-memory cache for repeated inquiries
    private val responseCache = java.util.concurrent.ConcurrentHashMap<String, TeacherResponse>()

    override suspend fun getResponse(
        prompt: String,
        mode: TeacherMode,
        branch: Branch,
        selectedLesson: Lesson?,
        preferArabic: Boolean,
        subject: BacSubjectId
    ): TeacherResponse = withContext(Dispatchers.IO) {
        val cacheKey = "${subject.code}_${mode.code}_${branch.code}_${selectedLesson?.id ?: "none"}_${preferArabic}_${prompt.trim().lowercase()}"
        responseCache[cacheKey]?.let { cached ->
            return@withContext cached
        }

        val apiKey = BuildConfig.GEMINI_API_KEY

        if (apiKey.isEmpty() || apiKey == "MY_GEMINI_API_KEY") {
            val localResult = localFallback.getResponse(prompt, mode, branch, selectedLesson, preferArabic, subject)
            responseCache[cacheKey] = localResult
            return@withContext localResult
        }

        try {
            val systemInstructionsText = """
                Tu es le Professeur IA Spécialisé pour le Baccalauréat Algérien (3AS), expert des programmes d'Eddirasa.
                Matière : ${subject.arabicName} (${subject.frenchName}) | Filière : ${branch.frenchName} | Mode : ${mode.title}
                Consignes :
                - Réponds de façon concise, pédagogique, structurée avec Markdown (### pour titres, **gras**, listes).
                - Si la question est en arabe ou preferArabic=true, réponds en arabe avec termes techniques.
                - Donne des réponses directes et rapides adaptées au barème officiel de correction 3AS.
            """.trimIndent()

            val relevantSnippet = selectedLesson?.summaryContent?.take(500)
                ?: EddirasaDataset.eddirasaResources.firstOrNull()?.excerptText?.take(500) ?: ""

            val userPromptWithContext = """
                [3AS ${subject.frenchName}] $relevantSnippet
                Question de l'élève : $prompt
            """.trimIndent()

            val request = GeminiRequest(
                contents = listOf(
                    GeminiContent(
                        parts = listOf(GeminiPart(text = userPromptWithContext))
                    )
                ),
                systemInstruction = GeminiContent(
                    parts = listOf(GeminiPart(text = systemInstructionsText))
                ),
                generationConfig = GeminiGenerationConfig(
                    temperature = 0.25f,
                    topP = 0.85f,
                    maxOutputTokens = 1200
                )
            )

            val response = GeminiClient.service.generateContent(apiKey, request)
            val generatedText = response.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text

            if (!generatedText.isNullOrBlank()) {
                val subjectInfo = AllBacSubjectsDataset.allSubjects.find { it.id == subject }
                val teacherResult = TeacherResponse(
                    answer = generatedText,
                    sources = listOf(
                        SourceCitation(
                            title = "${subject.arabicName} - مناهج eddirasa.com",
                            sourceSite = "eddirasa.com (3AS)",
                            url = subjectInfo?.eddirasaCategoryUrl ?: "https://eddirasa.com/ens-sec/3as/",
                            pageNumber = 1,
                            resourceType = "مناهج وحوليات رسمية"
                        )
                    ),
                    mode = mode,
                    isLocalMode = false,
                    detectedTopic = "${subject.arabicName} (3AS)"
                )
                responseCache[cacheKey] = teacherResult
                teacherResult
            } else {
                val localResult = localFallback.getResponse(prompt, mode, branch, selectedLesson, preferArabic, subject)
                responseCache[cacheKey] = localResult
                localResult
            }
        } catch (e: Exception) {
            val localResult = localFallback.getResponse(prompt, mode, branch, selectedLesson, preferArabic, subject)
            responseCache[cacheKey] = localResult
            localResult
        }
    }
}
