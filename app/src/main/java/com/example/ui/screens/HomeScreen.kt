package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.eddirasa.AllBacSubjectsDataset
import com.example.domain.models.*
import com.example.ui.theme.*
import com.example.ui.viewmodel.ScreenDestination

@Composable
fun HomeScreen(
    selectedBranch: Branch,
    selectedSubject: BacSubjectId = BacSubjectId.FRENCH,
    preferArabic: Boolean,
    onNavigate: (ScreenDestination) -> Unit,
    onSelectTeacherMode: (TeacherMode) -> Unit,
    onSelectLesson: (Lesson) -> Unit,
    onSelectSubject: (BacSubjectId) -> Unit = {},
    onAskTeacherAboutSubject: (BacSubjectId) -> Unit = {},
    savedModulesCount: Int,
    completedLessonsCount: Int,
    totalLessonsCount: Int
) {
    val progressFraction = if (totalLessonsCount > 0) completedLessonsCount.toFloat() / totalLessonsCount else 0.45f
    val progressPercent = (progressFraction * 100).toInt()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(AcrylicBackgroundBrush)
            .testTag("screen_home"),
        contentPadding = PaddingValues(bottom = 96.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Acrylic Luminous Hero Card (Baccalaureate 2026 Preparation Portal)
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp, vertical = 6.dp)
                    .acrylicCard(elevation = 6.dp, backgroundColor = Color(0xF2FFFFFF))
                    .padding(20.dp)
            ) {
                Column {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column {
                            Text(
                                text = if (preferArabic) "بوابة البكالوريا الرسمية 🇩🇿 2026" else "Portail Officiel BAC 3AS",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.ExtraBold,
                                    color = AcrylicEmeraldDark,
                                    fontSize = 18.sp
                                )
                            )
                            Text(
                                text = "شعبة ${selectedBranch.arabicName} • ${selectedBranch.frenchName}",
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color = AcrylicTextSecondary,
                                    fontSize = 12.sp
                                ),
                                modifier = Modifier.padding(top = 2.dp)
                            )
                        }

                        // Branch Badge
                        Box(
                            modifier = Modifier
                                .acrylicButton(
                                    shape = RoundedCornerShape(12.dp),
                                    color = AcrylicEmerald,
                                    elevation = 2.dp
                                )
                                .padding(horizontal = 10.dp, vertical = 5.dp)
                        ) {
                            Text(
                                text = selectedBranch.code,
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Progress info & Acrylic Progress Bar
                    Row(
                        verticalAlignment = Alignment.Bottom,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = if (preferArabic) "المادة النشطة: ${selectedSubject.arabicName}" else "Matière : ${selectedSubject.frenchName}",
                            style = MaterialTheme.typography.bodyMedium.copy(
                                fontWeight = FontWeight.SemiBold,
                                color = AcrylicTextSecondary
                            )
                        )
                        Text(
                            text = "$progressPercent%",
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = AcrylicEmerald
                            )
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Acrylic Glass Progress Track
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(10.dp)
                            .acrylicSunken(shape = RoundedCornerShape(6.dp), backgroundColor = Color(0x3364748B))
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(progressFraction)
                                .fillMaxHeight()
                                .background(
                                    brush = Brush.horizontalGradient(
                                        colors = listOf(AcrylicEmerald, AcrylicEmeraldLight, AcrylicCyan)
                                    ),
                                    shape = RoundedCornerShape(6.dp)
                                )
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.CheckCircle,
                                contentDescription = null,
                                tint = AcrylicEmerald,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = if (preferArabic) "$completedLessonsCount من $totalLessonsCount دروس مكتملة" else "$completedLessonsCount / $totalLessonsCount leçons",
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color = AcrylicTextSecondary,
                                    fontSize = 12.sp
                                )
                            )
                        }

                        Box(
                            modifier = Modifier
                                .acrylicButton(shape = RoundedCornerShape(12.dp), color = AcrylicEmerald, elevation = 2.dp)
                                .clickable { onNavigate(ScreenDestination.LearningProgress) }
                                .padding(horizontal = 12.dp, vertical = 6.dp)
                        ) {
                            Text(
                                text = if (preferArabic) "تفاصيل التقدم" else "Détails",
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            )
                        }
                    }
                }
            }
        }

        // ==========================================
        // ALL BAC SUBJECTS SELECTOR (باقي المواد)
        // ==========================================
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = if (preferArabic) "باقي مواد البكالوريا 3AS 📚" else "Toutes les Matières du BAC",
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = AcrylicTextPrimary,
                            fontSize = 16.sp
                        )
                    )
                    Text(
                        text = "${AllBacSubjectsDataset.allSubjects.size} مواد مقررة",
                        style = MaterialTheme.typography.labelSmall.copy(color = AcrylicEmeraldDark, fontWeight = FontWeight.SemiBold)
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Horizontal scrollable chips for all subjects
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    contentPadding = PaddingValues(end = 8.dp)
                ) {
                    items(AllBacSubjectsDataset.allSubjects) { subjectInfo ->
                        val isSelected = subjectInfo.id == selectedSubject
                        val coeff = subjectInfo.coefficientsByBranch[selectedBranch.code] ?: 2
                        
                        Box(
                            modifier = Modifier
                                .then(
                                    if (isSelected) {
                                        Modifier.acrylicButton(shape = RoundedCornerShape(16.dp), color = AcrylicEmeraldDark, elevation = 4.dp)
                                    } else {
                                        Modifier.acrylicCard(shape = RoundedCornerShape(16.dp), elevation = 2.dp, backgroundColor = Color(0xF5FFFFFF))
                                    }
                                )
                                .clickable { onSelectSubject(subjectInfo.id) }
                                .padding(horizontal = 14.dp, vertical = 10.dp)
                                .testTag("chip_subject_${subjectInfo.id.code}")
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = subjectInfo.id.arabicName,
                                    style = MaterialTheme.typography.labelMedium.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = if (isSelected) Color.White else AcrylicTextPrimary
                                    )
                                )
                                if (coeff > 0) {
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Box(
                                        modifier = Modifier
                                            .background(
                                                color = if (isSelected) Color(0x33FFFFFF) else Color(0x1F0D9488),
                                                shape = RoundedCornerShape(6.dp)
                                            )
                                            .padding(horizontal = 5.dp, vertical = 1.dp)
                                    ) {
                                        Text(
                                            text = "معامل $coeff",
                                            fontSize = 9.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (isSelected) Color.White else AcrylicEmeraldDark
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Active Subject Quick Action Card
                val activeInfo = AllBacSubjectsDataset.allSubjects.find { it.id == selectedSubject }
                    ?: AllBacSubjectsDataset.allSubjects.first()

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .acrylicCard(elevation = 4.dp, backgroundColor = Color(0xFAFFFFFF))
                        .padding(16.dp)
                ) {
                    Column {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = activeInfo.id.arabicName,
                                    style = MaterialTheme.typography.titleSmall.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = AcrylicEmeraldDark
                                    )
                                )
                                Text(
                                    text = activeInfo.summaryDescription,
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        color = AcrylicTextSecondary,
                                        lineHeight = 18.sp
                                    ),
                                    modifier = Modifier.padding(top = 4.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .weight(1.2f)
                                    .height(42.dp)
                                    .acrylicButton(color = AcrylicEmerald, elevation = 3.dp)
                                    .clickable { onAskTeacherAboutSubject(activeInfo.id) }
                                    .testTag("btn_ask_teacher_active_subject")
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.Psychology, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = "اسأل الأستاذ في ${activeInfo.id.arabicName}",
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White,
                                        fontSize = 11.sp
                                    )
                                }
                            }

                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .weight(1f)
                                    .height(42.dp)
                                    .acrylicCard(elevation = 2.dp, backgroundColor = Color(0xF5FFFFFF))
                                    .clickable { onNavigate(ScreenDestination.EddirasaLibrary) }
                                    .testTag("btn_browse_subject_docs")
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.LibraryBooks, contentDescription = null, tint = AcrylicCyan, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = "وثائق المادة (eddirasa)",
                                        fontWeight = FontWeight.SemiBold,
                                        color = AcrylicCyan,
                                        fontSize = 11.sp
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // FEATURED EDDIRASA PORTAL BANNER (https://eddirasa.com/en/ens-sec/3as/french-language/)
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp)
                    .acrylicCard(elevation = 5.dp, backgroundColor = Color(0xF7FFFFFF))
                    .clickable { onNavigate(ScreenDestination.EddirasaLibrary) }
                    .padding(18.dp)
                    .testTag("banner_eddirasa_portal")
            ) {
                Column {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .size(46.dp)
                                    .acrylicSunken(shape = CircleShape, backgroundColor = AcrylicEmeraldSoft)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.School,
                                    contentDescription = null,
                                    tint = AcrylicEmeraldDark,
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(
                                    text = if (preferArabic) "مكتبة وثائق موقع الدراسة الجزائري 🇩🇿" else "Portail eddirasa.com (3AS)",
                                    style = MaterialTheme.typography.titleSmall.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = AcrylicTextPrimary
                                    )
                                )
                                Text(
                                    text = "https://eddirasa.com/en/ens-sec/3as/",
                                    style = MaterialTheme.typography.labelSmall.copy(color = AcrylicCyan, fontSize = 10.sp),
                                    maxLines = 1
                                )
                            }
                        }
                        Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, tint = AcrylicEmerald)
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // 5 Section Pills
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        listOf("فروض الفصول", "الدروس والملخصات", "الكتب والمراجع", "المنهجيات", "الحوليات").forEach { label ->
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .acrylicSunken(shape = RoundedCornerShape(8.dp), backgroundColor = Color(0x1F64748B))
                                    .padding(vertical = 4.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = label,
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = AcrylicTextSecondary,
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.Bold
                                    ),
                                    maxLines = 1
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = if (preferArabic) "تصفح ملفات PDF داخل التطبيق لجميع المواد، وحملها للمراجعة بدون إنترنت مع إمكانية استشارة الأستاذ الذكي." else "Visualisez les documents de toutes les matières, téléchargez pour le mode hors-ligne.",
                        style = MaterialTheme.typography.bodySmall.copy(color = AcrylicTextMuted, fontSize = 11.sp)
                    )
                }
            }
        }

        // 2-Column Acrylic Tiles (Offline Library & Quiz Center)
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp),
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Offline Library Card
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .acrylicCard(elevation = 4.dp)
                        .clickable { onNavigate(ScreenDestination.OfflineModules) }
                        .padding(16.dp)
                        .testTag("card_offline_library")
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(48.dp)
                                .acrylicSunken(shape = CircleShape, backgroundColor = AcrylicCyanSoft)
                        ) {
                            Icon(
                                imageVector = Icons.Default.CloudDownload,
                                contentDescription = null,
                                tint = AcrylicCyan,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = if (preferArabic) "المكتبة المحفوظة" else "Mode Hors-ligne",
                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                            color = AcrylicTextPrimary,
                            maxLines = 1
                        )
                        Text(
                            text = if (preferArabic) "$savedModulesCount وثائق بدون نت" else "$savedModulesCount docs",
                            style = MaterialTheme.typography.labelSmall.copy(color = AcrylicTextSecondary),
                            fontSize = 11.sp,
                            modifier = Modifier.padding(top = 2.dp)
                        )
                    }
                }

                // Quiz Center Card
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .acrylicCard(elevation = 4.dp)
                        .clickable { onNavigate(ScreenDestination.Quizzes) }
                        .padding(16.dp)
                        .testTag("card_quiz_center")
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(48.dp)
                                .acrylicSunken(shape = CircleShape, backgroundColor = AcrylicRoseSoft)
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Quiz,
                                contentDescription = null,
                                tint = AcrylicRose,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = if (preferArabic) "بنك كويزات البكالوريا" else "Centre de Quiz",
                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                            color = AcrylicTextPrimary,
                            maxLines = 1
                        )
                        Text(
                            text = if (preferArabic) "تقييم بالباريم الرسمي" else "Diagnostic interactif",
                            style = MaterialTheme.typography.labelSmall.copy(color = AcrylicTextSecondary),
                            fontSize = 11.sp,
                            modifier = Modifier.padding(top = 2.dp)
                        )
                    }
                }
            }
        }

        // Advanced Preparation Tools (BAC Archives, Planner & Flashcards)
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = if (preferArabic) "أدوات التحضير الذاتية للبكالوريا 🇩🇿" else "Outils de Révision Autonome",
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = AcrylicTextPrimary
                    )
                )

                // BAC Archive Card
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .acrylicCard(elevation = 4.dp)
                        .clickable { onNavigate(ScreenDestination.BacArchive) }
                        .padding(16.dp)
                        .testTag("card_bac_archive")
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(46.dp)
                                .acrylicSunken(shape = CircleShape, backgroundColor = AcrylicEmeraldSoft)
                        ) {
                            Icon(
                                imageVector = Icons.Default.MenuBook,
                                contentDescription = null,
                                tint = AcrylicEmeraldDark,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(14.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (preferArabic) "أرشيف ومواضيع البكالوريا (2008-2024)" else "Archives Sujets BAC 3AS",
                                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                                color = AcrylicTextPrimary
                            )
                            Text(
                                text = if (preferArabic) "مواضيع حقيقية مع التصحيح النموذجي وسلم التنقيط" else "Sujets officiels et corrigés types ONEC",
                                style = MaterialTheme.typography.labelSmall.copy(color = AcrylicTextSecondary)
                            )
                        }
                        Icon(Icons.Default.ChevronRight, contentDescription = null, tint = AcrylicTextMuted)
                    }
                }

                // 2-Row Split: Study Planner (Timer) & Flashcards
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Study Planner & Pomodoro
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .acrylicCard(elevation = 4.dp)
                            .clickable { onNavigate(ScreenDestination.StudyPlanner) }
                            .padding(14.dp)
                            .testTag("card_study_planner")
                    ) {
                        Column {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .size(38.dp)
                                    .acrylicSunken(shape = CircleShape, backgroundColor = AcrylicRoseSoft)
                            ) {
                                Icon(Icons.Default.Timer, contentDescription = null, tint = AcrylicRose, modifier = Modifier.size(20.dp))
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = if (preferArabic) "مخطط المذاكرة وبومودورو" else "Planning & Pomodoro",
                                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                                color = AcrylicTextPrimary
                            )
                            Text(
                                text = if (preferArabic) "العد التنازلي للبكالوريا" else "Compte à rebours",
                                style = MaterialTheme.typography.labelSmall.copy(color = AcrylicTextSecondary, fontSize = 10.sp)
                            )
                        }
                    }

                    // Flashcards
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .acrylicCard(elevation = 4.dp)
                            .clickable { onNavigate(ScreenDestination.Flashcards) }
                            .padding(14.dp)
                            .testTag("card_flashcards")
                    ) {
                        Column {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .size(38.dp)
                                    .acrylicSunken(shape = CircleShape, backgroundColor = AcrylicAmberSoft)
                            ) {
                                Icon(Icons.Default.Style, contentDescription = null, tint = AcrylicAmber, modifier = Modifier.size(20.dp))
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = if (preferArabic) "بطاقات الاستذكار (Flashcards)" else "Flashcards 3D",
                                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                                color = AcrylicTextPrimary
                            )
                            Text(
                                text = if (preferArabic) "الروابط وأدوات الذاتية" else "Connecteurs logiques",
                                style = MaterialTheme.typography.labelSmall.copy(color = AcrylicTextSecondary, fontSize = 10.sp)
                            )
                        }
                    }
                }
            }
        }

        // Acrylic Study Group Community Card
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp)
                    .acrylicCard(elevation = 4.dp)
                    .clickable { onNavigate(ScreenDestination.StudyGroups) }
                    .padding(16.dp)
                    .testTag("banner_study_group_sleek")
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(44.dp)
                            .acrylicSunken(shape = CircleShape, backgroundColor = AcrylicIndigoSoft)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Groups,
                            contentDescription = null,
                            tint = AcrylicIndigo,
                            modifier = Modifier.size(22.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (preferArabic) "مجموعات الدراسة والمراجعة الجماعية 🇩🇿" else "Groupes d'Entraide : BAC 3AS",
                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                            color = AcrylicTextPrimary
                        )
                        Text(
                            text = if (preferArabic) "نقاشات بين المترشحين، تبادل المقالات والفقرات" else "Échanges entre candidats au BAC",
                            style = MaterialTheme.typography.labelSmall.copy(color = AcrylicTextSecondary)
                        )
                    }

                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null,
                        tint = AcrylicEmerald
                    )
                }
            }
        }
    }
}
