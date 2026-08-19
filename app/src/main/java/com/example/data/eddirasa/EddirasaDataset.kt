package com.example.data.eddirasa

import com.example.domain.models.*

object EddirasaDataset {

    val eddirasaResources: List<EddirasaResource> = listOf(
        EddirasaResource(
            documentId = "eddirasa_3as_fr_p1_cours_histoire",
            sourceSite = "eddirasa",
            sourceUrl = "https://eddirasa.com/ens-sec/3as/francais/cours-3as-francais-p1-histoire.pdf",
            sourcePageUrl = "https://eddirasa.com/ens-sec/3as/francais/",
            filename = "cours-3as-francais-p1-histoire.pdf",
            title = "Cours Complet : Le texte d'histoire et les faits d'histoire",
            arabicTitle = "درس شامل: النص التاريخي والأحداث التاريخية",
            resourceCategory = ResourceCategory.COURSE_LESSON,
            term = 1,
            academicYear = "2024-2025",
            hasCorrection = true,
            correctionMode = CorrectionMode.EMBEDDED_IN_SAME_FILE,
            pageCount = 14,
            excerptText = "Le texte d'histoire présente des faits historiques réels à travers des témoignages ou un récit chronologique. L'énonciateur peut s'effacer (objectivité) ou marquer sa présence par des modalisateurs (subjectivité).",
            fullExtractedText = """
                PROJET 1 : LE TEXTE D'HISTOIRE
                1. Définition et caractéristiques :
                Le texte d'histoire a pour but de rapporter des faits historiques passés de manière chronologique ou thématique.
                - Visée communicative : Informer / transmettre la mémoire / rendre hommage / témoigner d'un événement historique (visée testimoniale).
                - Le système des temps : Imparfait (description, second plan), Passé Simple / Passé Composé (actions de premier plan), Présent de narration (actualisation des faits pour rendre le récit vivant).
                - Les modalisateurs : Lexique appréciatif mélioratif ou péjoratif, verbes d'opinion, adverbes d'intensité, certitude ou doute.
                - La voix passive : Utilisée pour mettre en valeur le patient de l'action plutôt que l'agent (souvent omis).
                - Le discours rapporté : Direct (entre guillemets, présence des deux points) ou indirect (subordonnée) pour intégrer les témoignages des moudjahidines ou témoins historiques.
            """.trimIndent()
        ),
        EddirasaResource(
            documentId = "eddirasa_3as_fr_p1_compte_rendu",
            sourceSite = "eddirasa",
            sourceUrl = "https://eddirasa.com/ens-sec/3as/francais/methode-compte-rendu-objectif-3as.pdf",
            sourcePageUrl = "https://eddirasa.com/ens-sec/3as/francais/",
            filename = "methode-compte-rendu-objectif-3as.pdf",
            title = "Guide Méthodologique : Le Compte-Rendu Objectif & Critique",
            arabicTitle = "دليل منهجي: التقرير الموضوعي والنقدي للبكالوريا",
            resourceCategory = ResourceCategory.TOOL,
            term = 1,
            hasCorrection = true,
            correctionMode = CorrectionMode.EMBEDDED_IN_SAME_FILE,
            pageCount = 6,
            excerptText = "Modèle officiel et grille d'évaluation du compte-rendu objectif (destiné à toutes les filières) et du compte-rendu critique (réservé aux filières Lettres & Philosophie et Langues Étrangères).",
            fullExtractedText = """
                MÉTHODOLOGIE DU COMPTE-RENDU OBJECTIF (BAC ALGERIE)
                Le compte-rendu objectif comprend deux parties obligatoires :
                1. L'accroche (Introduction) :
                - Présentation de la source : Titre du texte, Auteur, Source bibliographique / Date d'édition, Thème central, et Visée communicative.
                Exemple type : "Dans ce texte historique intitulé [...], extrait de [...], l'auteur [...] informe le lecteur sur [...] dans une visée testimoniale et commémorative."
                2. Le résumé condensé (au tiers de la longueur initiale) :
                - Reformulation fidèle à la 3ème personne du singulier (SANS 'je', 'moi', ou opinion personnelle).
                - Respect strict des idées directrices reliées par des articulateurs logiques (Tout d'abord, Ensuite, De plus, Enfin).
                Pour les Lettres / Langues : Ajouter la 3ème partie (Critique personnelle / Évaluation de la forme et du fond).
            """.trimIndent()
        ),
        EddirasaResource(
            documentId = "eddirasa_3as_fr_p2_debat_idees",
            sourceSite = "eddirasa",
            sourceUrl = "https://eddirasa.com/ens-sec/3as/francais/cours-texte-argumentatif-debat.pdf",
            sourcePageUrl = "https://eddirasa.com/ens-sec/3as/francais/",
            filename = "cours-texte-argumentatif-debat.pdf",
            title = "Cours & Synthèse : Le Débat d'Idées et l'Argumentation",
            arabicTitle = "درس وملخص: النص الحجاجي ومناظرة الآراء",
            resourceCategory = ResourceCategory.COURSE_LESSON,
            term = 2,
            hasCorrection = true,
            correctionMode = CorrectionMode.EMBEDDED_IN_SAME_FILE,
            pageCount = 10,
            excerptText = "Analyse de la situation d'argumentation : thèse défendue, thèse réfutée, arguments, exemples illustratifs, connecteurs logiques de concession et d'opposition.",
            fullExtractedText = """
                PROJET 2 : LE TEXTE ARGUMENTATIF / LE DÉBAT D'IDÉES
                1. Structure du texte argumentatif :
                - Plan dialectique : Thèse (pour), Antithèse (contre), Synthèse.
                - Plan concessif : L'auteur accepte temporairement une idée adverse pour mieux la détruire ensuite (Certes... mais / Il est vrai que... cependant).
                - Plan réquisitoire / plaidoyer : Défense exclusive d'une cause ou attaque directe d'une position.
                2. Les connecteurs logiques essentiels :
                - Concession : Certes, bien que (+ subjonctif), malgré (+ nom), même si (+ indicatif).
                - Opposition : Mais, en revanche, par contre, or, toutefois, néanmoins.
                - Cause : Car, parce que, puisque, étant donné que, grâce à (+ positif), à cause de (+ négatif).
                - Conséquence : Donc, ainsi, c'est pourquoi, par conséquent, si bien que.
                3. Visée communicative : Convaincre (faire appel à la raison/logique) ou Persuader (faire appel aux sentiments et émotions).
            """.trimIndent()
        ),
        EddirasaResource(
            documentId = "eddirasa_3as_fr_p3_appel_exhortatif",
            sourceSite = "eddirasa",
            sourceUrl = "https://eddirasa.com/ens-sec/3as/francais/cours-appel-texte-exhortatif.pdf",
            sourcePageUrl = "https://eddirasa.com/ens-sec/3as/francais/",
            filename = "cours-appel-texte-exhortatif.pdf",
            title = "Cours & Application : L'Appel et le Texte Exhortatif",
            arabicTitle = "درس وتطبيقات: النداء والنص التحريضي",
            resourceCategory = ResourceCategory.COURSE_LESSON,
            term = 3,
            hasCorrection = true,
            correctionMode = CorrectionMode.EMBEDDED_IN_SAME_FILE,
            pageCount = 8,
            excerptText = "Structure canonique de l'appel en 3 parties : Partie expositive (constat négatif), Partie argumentative (nécessité d'agir), Partie exhortative (l'injonction et l'appel à l'action).",
            fullExtractedText = """
                PROJET 3 : L'APPEL / LE DISCOURS EXHORTATIF
                1. Les trois parties de l'Appel :
                - 1. Partie expositive / Constat : Description d'une situation alarmante ou intolérable (guerre, pauvreté, pollution, injustice).
                - 2. Partie argumentative : Démontrer l'urgence et la nécessité d'intervenir pour changer la situation.
                - 3. Partie exhortative / Injonctive : L'appel proprement dit adressé aux destinataires pour agir immédiatement.
                2. Les outils linguistiques de l'injonction :
                - Verbes performatifs : Appeler, exhorter, supplier, inviter, inciter, conjurer, ordonner.
                - Modes et temps : Impératif présent (Agissons ! Réagissez !), Subjonctif d'ordre (Qu'on cesse...), Futur simple à valeur d'ordre.
                - Modalité d'obligation : Devoir, falloir, être obligé de, il est impératif que.
                3. Visée communicative : Faire agir le récepteur, modifier son comportement face à une crise.
            """.trimIndent()
        ),
        EddirasaResource(
            documentId = "eddirasa_3as_fr_bac_sujets_corriges",
            sourceSite = "eddirasa",
            sourceUrl = "https://eddirasa.com/ens-sec/3as/francais/annales-bac-francais-sujets-corriges.pdf",
            sourcePageUrl = "https://eddirasa.com/ens-sec/3as/francais/",
            filename = "annales-bac-francais-sujets-corriges.pdf",
            title = "Annales BAC Français : Sujets Officiels & Corrigés Barème Ministériel",
            arabicTitle = "حوليات البكالوريا في الفرنسية: مواضيع رسمية مع التصحيح وسلم التنقيط",
            resourceCategory = ResourceCategory.BAC_EXAM,
            term = null,
            academicYear = "2018-2024",
            hasCorrection = true,
            correctionMode = CorrectionMode.EMBEDDED_IN_SAME_FILE,
            pageCount = 32,
            excerptText = "Recueil exhaustif des sujets du Baccalauréat algérien en langue française avec les grilles d'évaluation ministérielles pour toutes les filières.",
            fullExtractedText = """
                SUJETS BAC FRANÇAIS & BARÈME OFFICIEL
                Questions récurrentes au BAC algérien :
                1. Relever les marques de la présence de l'auteur dans le texte (modalisateurs, pronoms, adverbes d'opinion). [1.5 à 2 pts]
                2. Identifier la visée communicative de l'auteur en justifiant à partir du texte. [1.5 pts]
                3. À qui / à quoi renvoient les pronoms soulignés ? (Anaphores grammaticales et lexicales). [1.5 pts]
                4. Trouver dans le texte un mot ou une expression synonyme / antonyme. [1 pt]
                5. Transformer une phrase du discours direct au discours indirect ou à la voix passive. [1.5 pts]
                6. Question de réflexion / synthèse personnelle (2 à 3 lignes). [2 pts]
                7. Production écrite au choix : Compte-rendu objectif OU Sujet d'expression libre. [6 pts]
            """.trimIndent()
        ),
        EddirasaResource(
            documentId = "eddirasa_3as_fr_resume_regles_essentielles",
            sourceSite = "eddirasa",
            sourceUrl = "https://eddirasa.com/ens-sec/3as/francais/fiches-synthese-grammaire-bac.pdf",
            sourcePageUrl = "https://eddirasa.com/ens-sec/3as/francais/",
            filename = "fiches-synthese-grammaire-bac.pdf",
            title = "Fiche Mémento : Les Règles Grammaticales Incontournables du BAC",
            arabicTitle = "بطاقة تذكيرية: أهم القواعد النحوية واللغوية للبكالوريا",
            resourceCategory = ResourceCategory.SUMMARY,
            term = null,
            hasCorrection = true,
            correctionMode = CorrectionMode.EMBEDDED_IN_SAME_FILE,
            pageCount = 8,
            excerptText = "Fiches synthétiques sur la concordance des temps, les subordonnées de condition (Si + imparfait -> conditionnel présent), la modalisation et les articulateurs chronologiques.",
            fullExtractedText = """
                RÈGLES GRAMMATICALES POUR LE BAC 3AS :
                1. Concordance au discours indirect :
                Si le verbe introducteur est au passé :
                - Présent -> Imparfait
                - Passé Composé -> Plus-que-parfait
                - Futur Simple -> Conditionnel Présent
                - Futur Antérieur -> Conditionnel Passé
                - Impératif -> De + Infinitif
                2. Changement des indicateurs spatio-temporels :
                Aujourd'hui -> ce jour-là ; Hier -> la veille ; Demain -> le lendemain ; Ici -> là-bas.
                3. L'hypothèse avec SI :
                - Si + Présent -> Futur Simple (certitude/réalité)
                - Si + Imparfait -> Conditionnel Présent (potentiel/irréel du présent)
                - Si + Plus-que-parfait -> Conditionnel Passé (irréel du passé)
            """.trimIndent()
        )
    )

    val curriculumProjects: List<BacProject> = listOf(
        BacProject(
            id = "proj_1_histoire",
            number = 1,
            code = "P1",
            title = "Le Texte d'Histoire et le Fait d'Histoire",
            arabicTitle = "النص التاريخي والأحداث التاريخية",
            theme = "Histoire nationale, Mémoire de la Révolution, Témoignages et Commémoration",
            targetBranches = listOf("Toutes les filières"),
            description = "Étude des textes historiques relatant la guerre de libération nationale algérienne ou des événements marquants de l'histoire universelle.",
            units = listOf(
                ProjectUnit(
                    id = "p1_u1",
                    projectId = "proj_1_histoire",
                    number = 1,
                    title = "Informer d'un fait d'histoire",
                    arabicTitle = "الإعلام بحدث تاريخي",
                    description = "Présentation chronologique d'événements historiques, effacement de l'énonciateur et objectivité apparente.",
                    lessons = listOf(
                        Lesson(
                            id = "p1_u1_l1",
                            projectId = "proj_1_histoire",
                            unitId = "p1_u1",
                            order = 1,
                            title = "La visée communicative dans le texte d'histoire",
                            subtitle = "Visée informative, testimoniale et commémorative",
                            arabicTitle = "الهدف التواصلي في النص التاريخي",
                            objectives = listOf(
                                "Distinguer entre visée informative (faits bruts) et visée testimoniale (vécus de témoins)",
                                "Repérer les indices de commémoration et d'hommage",
                                "Justifier la visée de l'auteur avec des preuves tirées du texte"
                            ),
                            grammarPoints = listOf(
                                "Le lexique de l'histoire et de la guerre",
                                "Les indicateurs temporels et chronologiques",
                                "Les verbes de déclaration et de témoignage"
                            ),
                            methodologyPoints = listOf(
                                "Formuler la visée communicative dans l'introduction du compte-rendu",
                                "Identifier le statut de l'auteur (historien, témoin, journaliste, acteur des faits)"
                            ),
                            summaryContent = "Dans un texte d'histoire, la visée peut être : 1) Informative (rapporter des faits historiques avec objectivité) ; 2) Testimoniale (apporter un témoignage vivant pour préserver la mémoire) ; 3) Commémorative / Hommage (rendre hommage aux martyrs et héros de la Révolution).",
                            comprehensiveCourseContent = """
                                LE TEXTE D'HISTOIRE : ANALYSE APPROFONDIE
                                
                                1. Le Statut de l'Énonciateur :
                                - L'Historien : Adopte une posture distanciée et scientifique. Il analyse des documents d'archives et des statistiques.
                                - Le Témoin : Raconte ce qu'il a vu, entendu ou vécu personnellement. Utilisation fréquente de la 1ère personne (je/nous).
                                - Le Journaliste : Relate un fait historique récent en insistant sur l'actualité et les répercussions.

                                2. La Visée Communicative (Question systématique au BAC) :
                                Pour répondre à la question 'Quelle est la visée communicative de l'auteur ?', formulez toujours :
                                'L'auteur vise à [informer le lecteur / rendre hommage aux moudjahidines / dénoncer les crimes coloniaux / témoigner sur les événements du 8 mai 1945...]' en justifiant avec 2 éléments du texte.
                            """.trimIndent(),
                            sampleExercises = listOf(
                                LessonExercise(
                                    id = "ex_p1_l1_1",
                                    prompt = "Dans un texte sur les manifestations du 11 décembre 1960, l'auteur emploie les termes 'héroïsme', 'courage inébranlable' et 'sacrifice suprême'. Quelle est la visée de l'auteur ?",
                                    hint = "Repérez la valeur appréciative méliorative des mots employés.",
                                    sampleAnswer = "La visée communicative est commémorative et laudative : l'auteur vise à rendre hommage au courage et au patriotisme du peuple algérien.",
                                    bareme = "1.5 pts"
                                )
                            ),
                            bacTips = listOf(
                                "Ne confondez jamais le narrateur/témoin et l'historien qui rapporte les propos.",
                                "Mentionnez toujours la visée explicite dès la première phrase de votre compte-rendu."
                            ),
                            commonMistakes = listOf(
                                "Écrire simplement 'la visée est d'informer' sans préciser sur QUOI ni POURQUOI.",
                                "Oublier de citer les indices textuels pour justifier la visée."
                            )
                        ),
                        Lesson(
                            id = "p1_u1_l2",
                            projectId = "proj_1_histoire",
                            unitId = "p1_u1",
                            order = 2,
                            title = "La modalisation et la présence de l'auteur",
                            subtitle = "Indices de subjectivité et prise de position dans le récit historique",
                            arabicTitle = "الذاتية وتدخل الكاتب في النص التاريخي",
                            objectives = listOf(
                                "Identifier les marques explicites et implicites de l'énonciateur",
                                "Classer le vocabulaire mélioratif (positif) et péjoratif (négatif)",
                                "Analyser le degré de certitude et d'engagement de l'auteur"
                            ),
                            grammarPoints = listOf(
                                "Adjectifs et adverbes évaluatifs (atroce, indéniablement, courageusement)",
                                "Verbes d'opinion et modaux (sembler, paraître, prétendre)",
                                "La ponctuation expressive (points d'exclamation, guillemets de distance)"
                            ),
                            methodologyPoints = listOf(
                                "Répondre à la question classique : 'L'auteur est-il présent dans son texte ? Justifiez votre réponse.'"
                            ),
                            summaryContent = "L'auteur peut être présent même sans utiliser 'je' ! Il exprime sa subjectivité par : 1) Des modalisateurs de certitude ou doute ; 2) Un lexique appréciatif (mélioratif ou péjoratif) ; 3) Des figures de style ; 4) Des guillemets pour marquer une distance ironique.",
                            comprehensiveCourseContent = """
                                LA MODALISATION DANS LE TEXTE D'HISTOIRE
                                
                                La modalisation est l'ensemble des moyens linguistiques par lesquels un auteur manifeste son attitude, ses sentiments ou son jugement envers son propre discours.
                                
                                A. Les modalisateurs de certitude vs incertitude :
                                - Certitude : Sans doute, assurément, incontestablement, il est évident que.
                                - Incertitude / Hypothèse : Peut-être, probablement, semble-t-il, il se peut que.
                                
                                B. Le lexique affectif et axiologique :
                                - Mélioratif : Bravoure, triomphe, légitime, honorable.
                                - Péjoratif : Barbarie, massacre, cruel, fallacieux.
                            """.trimIndent(),
                            sampleExercises = listOf(
                                LessonExercise(
                                    id = "ex_p1_l2_1",
                                    prompt = "Transformez la phrase suivante pour y introduire une modalisation de doute : 'Les négociations d'Évian ont abouti au cessez-le-feu.'",
                                    hint = "Utilisez un adverbe comme 'vraisemblablement' ou le conditionnel.",
                                    sampleAnswer = "'Les négociations d'Évian auraient vraisemblablement abouti au cessez-le-feu.' ou 'Il semble que les négociations aient abouti...'",
                                    bareme = "1.5 pts"
                                )
                            ),
                            bacTips = listOf(
                                "Si la consigne dit 'Relevez quatre marques de la présence de l'auteur', relevez des éléments de natures grammaticales différentes (un adverbe, un adjectif, un verbe d'opinion, un pronom)."
                            ),
                            commonMistakes = listOf(
                                "Croire que l'absence de 'je' signifie automatiquement objectivité totale."
                            )
                        ),
                        Lesson(
                            id = "p1_u1_l3",
                            projectId = "proj_1_histoire",
                            unitId = "p1_u1",
                            order = 3,
                            title = "Le Compte-Rendu Objectif du Texte d'Histoire",
                            subtitle = "Modèle standard, structure et expressions clés pour le BAC",
                            arabicTitle = "منهجية إعداد التقرير الموضوعي للنص التاريخي",
                            objectives = listOf(
                                "Maîtriser la structure en 2 parties (Accroche + Résumé)",
                                "Rédiger une accroche complète avec toutes les coordonnées bibliographiques",
                                "Condenser les idées essentielles à la 3ème personne du singulier"
                            ),
                            grammarPoints = listOf(
                                "Les verbes de discours introducteurs (affirme, relate, démontre, évoque, met l'accent sur)",
                                "Les connecteurs d'organisation textuelle (D'abord, par la suite, enfin)"
                            ),
                            methodologyPoints = listOf(
                                "Barème officiel BAC : Accroche (2 pts), Condensation fidèle (3.5 pts), Correction de la langue (2.5 pts)"
                            ),
                            summaryContent = "Le compte-rendu objectif est l'épreuve reine au BAC en français. Il comporte l'Accroche (titre, auteur, source, date, idée générale, visée) et le Résumé condensé fidèle rédigé à la 3ème personne sans avis personnel.",
                            comprehensiveCourseContent = """
                                MODÈLE TYPE DE COMPTE-RENDU OBJECTIF (BAC ALGERIE)
                                
                                1. L'ACCROCHE (Paragraphe 1) :
                                Dans ce texte d'histoire intitulé '[Titre du texte]', extrait de l'ouvrage '[Nom de la source/journal]', publié en [Date], l'auteur [Nom de l'auteur] relate et analyse [Thème / Idée générale]. À travers ce document d'archives, l'énonciateur vise principalement à [visée communicative en lien avec le texte].
                                
                                2. LE RÉSUMÉ (Paragraphe 2) :
                                Tout d'abord, l'auteur débute son témoignage en expliquant que [Idée 1]. Ensuite, il souligne le fait que [Idée 2]. De surcroît, l'historien met en évidence que [Idée 3]. Enfin, il conclut son récit en affirmant que [Idée finale].
                            """.trimIndent(),
                            sampleExercises = listOf(
                                LessonExercise(
                                    id = "ex_p1_l3_1",
                                    prompt = "Rédigez l'accroche d'un texte de Mostefa Lacheraf intitulé 'Des patriotes face à l'histoire', paru dans El Moudjahid le 1er Novembre 1984, traitant du déclenchement du 1er Novembre 1954.",
                                    hint = "Appliquez rigoureusement le modèle type avec tous les paramètres bibliographiques.",
                                    sampleAnswer = "Dans ce texte historique intitulé 'Des patriotes face à l'histoire', extrait du quotidien El Moudjahid paru le 1er Novembre 1984, l'auteur et militant Mostefa Lacheraf relate le déclenchement de la Révolution algérienne. Il vise ainsi à préserver la mémoire nationale et rendre un vibrant hommage aux précurseurs du 1er Novembre 1954.",
                                    bareme = "2 pts"
                                )
                            ),
                            bacTips = listOf(
                                "Bannissez les expressions comme 'L'auteur nous parle', 'Ce texte est très beau'. Utilisez un registre soutenu : 'L'auteur explicite', 'L'historien démontre'.",
                                "Longueur recommandée : environ 10 à 12 lignes."
                            ),
                            commonMistakes = listOf(
                                "Recopier des phrases entières du texte au lieu de reformuler.",
                                "Donner son avis personnel dans un compte-rendu OBJECTIF."
                            )
                        )
                    )
                )
            )
        ),
        BacProject(
            id = "proj_2_argumentatif",
            number = 2,
            code = "P2",
            title = "Le Texte Argumentatif et le Débat d'Idées",
            arabicTitle = "النص الحجاجي ومناظرة الآراء",
            theme = "Progrès technologique, bioéthique, environnement, société, culture et liberté",
            targetBranches = listOf("Toutes les filières"),
            description = "Étude des discours de persuasion et de confrontation d'opinions opposées.",
            units = listOf(
                ProjectUnit(
                    id = "p2_u1",
                    projectId = "proj_2_argumentatif",
                    number = 1,
                    title = "Prendre position dans un débat d'idées",
                    arabicTitle = "اتخاذ موقف في مناظرة آراء",
                    description = "Défendre une thèse, réfuter l'opinion adverse, manier la concession et les connecteurs logiques.",
                    lessons = listOf(
                        Lesson(
                            id = "p2_u1_l1",
                            projectId = "proj_2_argumentatif",
                            unitId = "p2_u1",
                            order = 1,
                            title = "Thèse défendue, thèse adverse et stratégie argumentative",
                            subtitle = "Plans dialectique, analytique et concessif",
                            arabicTitle = "الأطروحة المؤيدة والمعارضة والاستراتيجية الحجاجية",
                            objectives = listOf(
                                "Dégager la thèse soutenue (plaidoyer) et la thèse réfutée (réquisitoire)",
                                "Repérer les arguments (raisons logiques) et les exemples illustratifs",
                                "Identifier la structure du débat (confrontation ou défense unilatérale)"
                            ),
                            grammarPoints = listOf(
                                "Les verbes d'opinion et de prise de position (soutenir, récuser, approuver, contester)",
                                "Les articulateurs d'opposition et de classement (premièrement, d'un côté, de l'autre)"
                            ),
                            methodologyPoints = listOf(
                                "Distinguer entre un argument (abstrait/général) et un exemple (concret/particulier)"
                            ),
                            summaryContent = "Dans un débat d'idées, on trouve : 1) La thèse défendue (l'opinion de l'auteur) ; 2) La thèse réfutée (l'opinion contestée) ; 3) Les partisans (qui soutiennent) et les détracteurs (qui s'opposent) ; 4) La stratégie concessive (admettre en partie pour mieux réfuter).",
                            comprehensiveCourseContent = """
                                LE TEXTE ARGUMENTATIF : CONCEPTS FONDAMENTAUX
                                
                                1. Vocabulaire essentiel du débat :
                                - Partisans / Défenseurs / Adeptes : Personnes favorables à l'idée.
                                - Détracteurs / Opposants / Réfractaires : Personnes hostiles à l'idée.
                                - Plaidoyer : Discours qui défend passionnément une cause.
                                - Réquisitoire : Discours qui accuse et dénonce fermement une situation.
                                
                                2. Rapport entre Argument et Exemple :
                                L'argument justifie la thèse par un raisonnement intellectuel.
                                L'exemple illustre l'argument par un fait vérifiable, une statistique ou une citation d'autorité.
                            """.trimIndent(),
                            sampleExercises = listOf(
                                LessonExercise(
                                    id = "ex_p2_l1_1",
                                    prompt = "Identifiez la thèse et l'argument dans l'énoncé suivant : 'L'intelligence artificielle présente des risques éthiques car elle peut biaiser les décisions de recrutement en entreprise.'",
                                    hint = "La thèse est l'opinion globale, l'argument est la justification introduite par 'car'.",
                                    sampleAnswer = "Thèse : L'intelligence artificielle présente des risques éthiques. Argument : Elle risque de biaiser et fausser les décisions de recrutement en milieu professionnel.",
                                    bareme = "1.5 pts"
                                )
                            ),
                            bacTips = listOf(
                                "Repérez les charnières d'opposition comme 'Cependant', 'Toutefois', 'Néanmoins' qui signalent souvent le passage de la thèse adverse à la thèse véritable de l'auteur."
                            ),
                            commonMistakes = listOf(
                                "Confondre l'exemple et l'argument lors du relevé dans le texte."
                            )
                        ),
                        Lesson(
                            id = "p2_u1_l2",
                            projectId = "proj_2_argumentatif",
                            unitId = "p2_u1",
                            order = 2,
                            title = "Les rapports logiques : Cause, Conséquence, Opposition et Concession",
                            subtitle = "Maîtrise des connecteurs logiques et transformations syntaxiques",
                            arabicTitle = "الروابط المنطقية: السبب، النتيجة، التضاد والاستدراك",
                            objectives = listOf(
                                "Exprimer la cause et la conséquence avec les conjonctions et prépositions adaptées",
                                "Distinguer entre opposition directe et concession",
                                "Effectuer les transformations grammaticales requises au BAC"
                            ),
                            grammarPoints = listOf(
                                "Cause : Parce que, vu que, étant donné que, à cause de, grâce à, faute de",
                                "Conséquence : Si bien que, de sorte que, par conséquent, tellement... que",
                                "Concession : Bien que (+ subjonctif), quoique, malgré (+ GN), quand bien même (+ conditionnel)"
                            ),
                            methodologyPoints = listOf(
                                "Question BAC : 'Quel est le rapport logique exprimé dans la phrase ci-dessous ? Remplacez le connecteur par un autre équivalent.'"
                            ),
                            summaryContent = "La cause répond à 'Pourquoi ?'. La conséquence exprime le résultat. L'opposition oppose deux faits indépendants. La concession oppose deux faits liés où la conséquence attendue ne se produit pas.",
                            comprehensiveCourseContent = """
                                LES RAPPORTS LOGIQUES POUR LE BAC 3AS
                                
                                A. La Concession (Point très fréquent au BAC) :
                                La concession consiste à accepter un fait tout en maintenant une conclusion contraire.
                                - Avec 'Bien que' / 'Quoique' -> Verbe au SUBJONCTIF !
                                  Ex: Bien que la science progresse (subjonctif), des maladies persistent.
                                - Avec 'Malgré' / 'En dépit de' -> GROUPE NOMINAL !
                                  Ex: Malgré les progrès de la science, des maladies persistent.
                                
                                B. La Cause et la Conséquence :
                                - 'Grâce à' s'utilise exclusivement pour une cause positive / bénéfique.
                                - 'À cause de' s'utilise pour une cause négative / défavorable.
                            """.trimIndent(),
                            sampleExercises = listOf(
                                LessonExercise(
                                    id = "ex_p2_l2_1",
                                    prompt = "Transformez la phrase en utilisant 'Bien que' : 'Malgré ses efforts constants, le chercheur n'a pas trouvé de remède.'",
                                    hint = "Attention au mode du verbe après 'bien que'.",
                                    sampleAnswer = "'Bien qu'il fasse des efforts constants, le chercheur n'a pas trouvé de remède.' (ou 'Bien qu'il ait fait...')",
                                    bareme = "2 pts"
                                )
                            ),
                            bacTips = listOf(
                                "Après 'bien que', le verbe doit obligatoirement être conjugué au mode subjonctif. Les correcteurs du BAC vérifient attentivement cette terminaison."
                            ),
                            commonMistakes = listOf(
                                "Utiliser 'à cause de' avec une issue positive (ex: faute 'À cause de son travail, il a réussi son BAC')."
                            )
                        )
                    )
                )
            )
        ),
        BacProject(
            id = "proj_3_appel",
            number = 3,
            code = "P3",
            title = "L'Appel et le Discours Exhortatif",
            arabicTitle = "النداء والخطاب التحريضي",
            theme = "Solidarité humaine, protection de l'environnement, paix, droits des enfants et santé publique",
            targetBranches = listOf("Toutes les filières"),
            description = "Étude des textes d'incitation à l'action collective face à une situation de détresse ou de danger.",
            units = listOf(
                ProjectUnit(
                    id = "p3_u1",
                    projectId = "proj_3_appel",
                    number = 1,
                    title = "Lancer un appel pour inciter à l'action",
                    arabicTitle = "إطلاق نداء للتحفيز على العمل",
                    description = "Structure ternaire de l'appel, modalités d'injonction, verbes performatifs et visée exhortative.",
                    lessons = listOf(
                        Lesson(
                            id = "p3_u1_l1",
                            projectId = "proj_3_appel",
                            unitId = "p3_u1",
                            order = 1,
                            title = "La structure ternaire de l'Appel",
                            subtitle = "Partie expositive, partie argumentative et partie exhortative",
                            arabicTitle = "الهيكل الثلاثي للنداء",
                            objectives = listOf(
                                "Découper un texte d'appel selon ses 3 parties canoniques",
                                "Repérer les verbes performatifs d'injonction et de supplique",
                                "Analyser l'opposition entre situation présente négative et situation future espérée"
                            ),
                            grammarPoints = listOf(
                                "L'impératif présent et les formes équivalentes d'ordre",
                                "Le subjonctif d'injonction et d'exhortation",
                                "Les verbes modaux de devoir et pouvoir (falloir, devoir, être tenu de)"
                            ),
                            methodologyPoints = listOf(
                                "Identifier l'émetteur de l'appel (l'appelant) et les destinataires (les appelés)"
                            ),
                            summaryContent = "L'Appel est composé de : 1) La partie expositive (constat d'une situation alarmante) ; 2) La partie argumentative (raisons qui imposent d'agir) ; 3) La partie exhortative (l'appel formel à l'action immédiate avec verbes d'injonction).",
                            comprehensiveCourseContent = """
                                L'APPEL / LE TEXTE EXHORTATIF
                                
                                1. Schéma de communication de l'Appel :
                                - L'Émetteur / Appelant : Une personnalité engagée, une ONG (ex: Croissant Rouge, UNESCO, UNICEF), un groupe de citoyens.
                                - Le Récepteur / Destinataire / Les Appelés : Les citoyens, les dirigeants mondiaux, la jeunesse, l'opinion publique.
                                - Le Message : La dénonciation d'un fléau et la proposition d'actions concrètes.
                                
                                2. Les verbes performatifs :
                                Ce sont des verbes qui accomplissent l'action au moment même où ils sont prononcés :
                                Nous vous appelons à..., Nous vous exhortons à..., Nous vous supplions de..., Nous exigeons que...
                            """.trimIndent(),
                            sampleExercises = listOf(
                                LessonExercise(
                                    id = "ex_p3_l1_1",
                                    prompt = "Relevez le verbe performatif et le mode verbal employé dans la phrase : 'Nous vous exhortons donc à vous mobiliser sans délai.'",
                                    hint = "Le verbe performatif indique l'acte d'exhortation.",
                                    sampleAnswer = "Verbe performatif : 'exhortons' (verbe exhorter). Mode verbal : Indicatif présent pour le verbe principal / Infinitif ('vous mobiliser') pour le verbe subordonné.",
                                    bareme = "1.5 pts"
                                )
                            ),
                            bacTips = listOf(
                                "La visée communicative d'un appel est TOUJOURS 'exhortative' ou 'injonctive' : inciter/pousser les destinataires à réagir concrètement."
                            ),
                            commonMistakes = listOf(
                                "Confondre l'Appel avec un simple texte argumentatif sans injonction."
                            )
                        )
                    )
                )
            )
        )
    )

    val sampleQuizzes: List<Quiz> = listOf(
        Quiz(
            id = "quiz_p1_texte_histoire",
            title = "Quiz BAC : Le Texte d'Histoire & Compte-Rendu",
            arabicTitle = "اختبار النص التاريخي والتقرير الموضوعي",
            description = "Évaluation sur la visée communicative, les modalisateurs, et les règles du compte-rendu officiel du BAC.",
            projectNumber = 1,
            estimatedMinutes = 8,
            questions = listOf(
                QuizQuestion(
                    id = "q_p1_1",
                    projectNumber = 1,
                    topic = "Visée communicative",
                    questionText = "Dans un texte historique rapportant les massacres du 8 mai 1945 avec des témoignages poignants de survivants, quelle est la visée principale de l'auteur ?",
                    questionArabic = "في نص تاريخي ينقل مجازر 8 ماي 1945 مع شهادات حية للناجين، ما هو الهدف التواصلي الرئيسي للكاتب؟",
                    options = listOf(
                        "Divertir le lecteur avec une fiction dramatique",
                        "Informer, préserver la mémoire et rendre hommage aux victimes (visée testimoniale/commémorative)",
                        "Lancer un appel pour collecter des fonds d'aide humanitaire",
                        "Expliquer une expérience scientifique en laboratoire"
                    ),
                    correctOptionIndex = 1,
                    explanation = "Dans le programme de 3AS, lorsqu'un texte relate des faits de la Révolution avec des témoignages poignants, la visée est testimoniale, mémorielle et commémorative.",
                    explanationArabic = "في برنامج السنة الثالثة ثانوي، عندما يروي النص أحداث الثورة بشهادات مؤثرة، فالهدف هو الإدلاء بشهادة، حفظ الذاكرة وتخليد تضحيات الشهداء."
                ),
                QuizQuestion(
                    id = "q_p1_2",
                    projectNumber = 1,
                    topic = "Modalisation",
                    questionText = "Parmi les propositions suivantes, quel élément constitue un indice de subjectivité (modalisateur) ?",
                    questionArabic = "أي من العناصر التالية يمثل علامة على الذاتية وتدخل الكاتب في النص؟",
                    options = listOf(
                        "La date précise : 'Le 19 mars 1962'",
                        "Le nombre de participants : 'Cinq cents personnes'",
                        "L'adverbe d'opinion : 'Incontestablement'",
                        "Le nom de lieu : 'À Alger'"
                    ),
                    correctOptionIndex = 2,
                    explanation = "'Incontestablement' est un modalisateur de certitude par lequel l'auteur exprime son jugement et sa conviction personnelle.",
                    explanationArabic = "كلمة 'Incontestablement' (مما لا شك فيه) تعبر عن اليقين وحكم الكاتب الشخصي."
                ),
                QuizQuestion(
                    id = "q_p1_3",
                    projectNumber = 1,
                    topic = "Méthodologie Compte-rendu",
                    questionText = "Dans le compte-rendu objectif destiné à l'épreuve du BAC 3AS, quelle règle doit être STRICTEMENT respectée ?",
                    questionArabic = "في التقرير الموضوعي لامتحان البكالوريا، ما هي القاعدة التي يجب احترامها بدقة؟",
                    options = listOf(
                        "Donner son avis personnel et critiquer les idées de l'auteur",
                        "Utiliser la première personne 'Je pense que' pour résumer",
                        "Rédiger à la 3ème personne du singulier de façon neutre et fidèle sans avis personnel",
                        "Recopier mot à mot l'introduction et la conclusion du texte"
                    ),
                    correctOptionIndex = 2,
                    explanation = "Le compte-rendu objectif (pour toutes filières) exclut totalement l'opinion personnelle et se rédige exclusivement à la 3ème personne du singulier.",
                    explanationArabic = "التقرير الموضوعي لجميع الشعب يستبعد تماماً الرأي الشخصي ويُكتب حصرياً بضمير الغائب المفرد وبحياد تام."
                ),
                QuizQuestion(
                    id = "q_p1_4",
                    projectNumber = 1,
                    topic = "Concordance des temps",
                    questionText = "Au discours indirect, si le verbe introducteur est au passé, à quoi se transforme le futur simple du discours direct ?",
                    questionArabic = "في الكلام غير المباشر، إذا كان الفعل التمهيدي في الماضي، إلى ماذا يتحول زمن المستقبل البسيط (Futur simple)؟",
                    options = listOf(
                        "À l'imparfait de l'indicatif",
                        "Au conditionnel présent",
                        "Au plus-que-parfait",
                        "Au passé composé"
                    ),
                    correctOptionIndex = 1,
                    explanation = "Selon la concordance des temps au discours indirect avec un verbe principal au passé : Futur simple -> Conditionnel présent (ex: 'Je viendrai' -> Il disait qu'il viendrait).",
                    explanationArabic = "حسب قاعدة توافق الأزمنة: يتحول Futur Simple إلى Conditionnel Présent عند النقل إلى الخطاب غير المباشر."
                )
            )
        ),
        Quiz(
            id = "quiz_p2_texte_argumentatif",
            title = "Quiz BAC : Débat d'Idées & Rapports Logiques",
            arabicTitle = "اختبار النص الحجاجي والروابط المنطقية",
            description = "Testez votre maîtrise des connecteurs de concession, opposition, cause et des figures du débat d'idées.",
            projectNumber = 2,
            estimatedMinutes = 8,
            questions = listOf(
                QuizQuestion(
                    id = "q_p2_1",
                    projectNumber = 2,
                    topic = "Connecteurs logiques",
                    questionText = "Quel mode verbal doit obligatoirement suivre la locution conjonctive de concession 'Bien que' ?",
                    questionArabic = "ما هو الصيغة الفعلية (Mode) الإلزامية بعد أداة الاستدراك 'Bien que'؟",
                    options = listOf(
                        "L'indicatif présent",
                        "Le conditionnel présent",
                        "Le subjonctif",
                        "L'impératif"
                    ),
                    correctOptionIndex = 2,
                    explanation = "'Bien que' et 'Quoique' sont toujours suivis du mode SUBJONCTIF (ex: Bien qu'il SOIT fatigué, il révise).",
                    explanationArabic = "تتبع 'Bien que' و 'Quoique' دائماً بصيغة المنصوب (Subjonctif)."
                ),
                QuizQuestion(
                    id = "q_p2_2",
                    projectNumber = 2,
                    topic = "Stratégie argumentative",
                    questionText = "Que désigne le terme 'Plaidoyer' dans une situation d'argumentation au BAC ?",
                    questionArabic = "ماذا يعني مصطلح 'Plaidoyer' في سياق النص الحجاجي بالبكالوريا؟",
                    options = listOf(
                        "Un discours qui attaque et détruit la thèse adverse",
                        "Un discours qui défend chaleureusement une idée, une cause ou une personne",
                        "Un poème sans argumentation",
                        "Un tableau de données statistiques"
                    ),
                    correctOptionIndex = 1,
                    explanation = "Le plaidoyer est une défense fervente d'une cause ou d'une personne (contrairement au réquisitoire qui est un acte d'accusation).",
                    explanationArabic = "الـ 'Plaidoyer' هو خطاب مرافعة ودفاع حماسي عن قضية أو فكرة أو شخص."
                )
            )
        )
    )

    val defaultStudyGroups: List<StudyGroup> = listOf(
        StudyGroup(
            id = "grp_sciences_bac2026",
            name = "BAC Sciences Expérimentales 2026",
            arabicName = "فوج علوم تجريبية - بكالوريا 2026",
            branchCode = "SE",
            description = "Groupe d'entraide pour les élèves de 3AS Sciences : français, maths, sciences naturelles et physique.",
            memberCount = 1420,
            activeTopic = "Méthodologie du compte-rendu d'histoire et pièges de la visée",
            iconEmoji = "🔬"
        ),
        StudyGroup(
            id = "grp_francais_excellence",
            name = "Excellence Français 3AS - Toutes Filières",
            arabicName = "فوج التفوق في الفرنسية - جميع الشعب",
            branchCode = "ALL",
            description = "Partage de sujets types, correction de productions écrites et révision des règles grammaticales.",
            memberCount = 2850,
            activeTopic = "Correction détaillée du sujet BAC 2024 - Texte d'histoire",
            iconEmoji = "✍️"
        ),
        StudyGroup(
            id = "grp_math_technique",
            name = "Maths & Technique Mathématique",
            arabicName = "فوج الرياضيات والتقني رياضي",
            branchCode = "TM",
            description = "Préparation intensive pour les filières scientifiques et techniques avec fiches synthétiques.",
            memberCount = 980,
            activeTopic = "Connecteurs logiques et argumentation dans les textes scientifiques",
            iconEmoji = "📐"
        ),
        StudyGroup(
            id = "grp_lettres_langues",
            name = "Lettres & Langues Étrangères BAC",
            arabicName = "فوج الآداب واللغات الأجنبية",
            branchCode = "LE",
            description = "Focus sur le Compte-rendu critique (partie évaluation) et la production libre.",
            memberCount = 1150,
            activeTopic = "Rédiger la partie critique : grille des critères stylistiques",
            iconEmoji = "📖"
        )
    )
}
