package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.domain.models.BacArchiveSubject
import com.example.domain.models.TeacherMode
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BacArchiveScreen(
    subjects: List<BacArchiveSubject>,
    onBack: () -> Unit,
    onAskTeacherAboutSubject: (String) -> Unit
) {
    val context = LocalContext.current
    var selectedYear by remember { mutableStateOf<Int?>(null) }
    var selectedBranchFilter by remember { mutableStateOf<String?>(null) }
    var expandedSubjectId by remember { mutableStateOf<String?>(subjects.firstOrNull()?.id) }

    val filteredSubjects = subjects.filter { item ->
        (selectedYear == null || item.year == selectedYear) &&
                (selectedBranchFilter == null || item.branchCode == selectedBranchFilter)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "أرشيف ومواضيع البكالوريا الرسمية 🇩🇿",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = NeuTextPrimary
                        )
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "رجوع")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = NeuSurface)
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(NeuCanvas)
                .padding(horizontal = 20.dp)
                .testTag("screen_bac_archive"),
            contentPadding = PaddingValues(top = 14.dp, bottom = 96.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header Info Card
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .neumorphicExtruded(shape = RoundedCornerShape(24.dp), elevation = 5.dp)
                        .padding(18.dp)
                ) {
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .size(42.dp)
                                    .neumorphicSunken(shape = CircleShape)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.MenuBook,
                                    contentDescription = null,
                                    tint = NeuPrimary,
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(
                                    text = "بنك مواضيع البكالوريا مع التصحيح النموذجي",
                                    style = MaterialTheme.typography.titleSmall.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = NeuTextPrimary
                                    )
                                )
                                Text(
                                    text = "مواضيع رسمية صادرة عن الديوان الوطني للامتحانات والمسابقات (ONEC)",
                                    style = MaterialTheme.typography.labelSmall.copy(color = NeuTextSecondary)
                                )
                            }
                        }
                    }
                }
            }

            // Year and Branch Filter Pills
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "تصفية حسب الدورة والشعبة :",
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = NeuTextPrimary
                        )
                    )
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        contentPadding = PaddingValues(vertical = 4.dp)
                    ) {
                        item {
                            FilterPill(
                                label = "جميع الدورات",
                                isSelected = selectedYear == null,
                                onClick = { selectedYear = null }
                            )
                        }
                        listOf(2024, 2023, 2022, 2021, 2020).forEach { yr ->
                            item {
                                FilterPill(
                                    label = "بكالوريا $yr",
                                    isSelected = selectedYear == yr,
                                    onClick = { selectedYear = if (selectedYear == yr) null else yr }
                                )
                            }
                        }
                    }
                }
            }

            // List of Exam Subjects
            items(filteredSubjects) { subject ->
                val isExpanded = expandedSubjectId == subject.id

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .neumorphicExtruded(shape = RoundedCornerShape(22.dp), elevation = 4.dp)
                        .clickable { expandedSubjectId = if (isExpanded) null else subject.id }
                        .padding(18.dp)
                        .testTag("archive_item_${subject.id}")
                ) {
                    Column {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .neumorphicExtruded(
                                            shape = RoundedCornerShape(8.dp),
                                            backgroundColor = NeuPrimary,
                                            elevation = 2.dp
                                        )
                                        .padding(horizontal = 10.dp, vertical = 4.dp)
                                ) {
                                    Text(
                                        text = "BAC ${subject.year}",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            color = Color.White,
                                            fontWeight = FontWeight.Bold
                                        )
                                    )
                                }
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = subject.branchName,
                                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                                    color = NeuTextPrimary
                                )
                            }

                            Icon(
                                imageVector = if (isExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                                contentDescription = null,
                                tint = NeuTextSecondary
                            )
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        // Subject 1 Details (History text)
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .neumorphicSunken(shape = RoundedCornerShape(14.dp))
                                .padding(12.dp)
                        ) {
                            Column {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        text = "الموضوع 1 : ${subject.projectType1}",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontWeight = FontWeight.Bold,
                                            color = NeuPrimary
                                        )
                                    )
                                    Text(
                                        text = subject.author1,
                                        style = MaterialTheme.typography.labelSmall.copy(color = NeuTextMuted, fontSize = 10.sp)
                                    )
                                }
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "« ${subject.title1} »",
                                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                                    color = NeuTextPrimary
                                )
                                if (isExpanded) {
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = subject.textExcerpt1,
                                        style = MaterialTheme.typography.bodySmall.copy(color = NeuTextSecondary),
                                        lineHeight = 20.sp
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        // Subject 2 Details (Debate / Appeal)
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .neumorphicSunken(shape = RoundedCornerShape(14.dp))
                                .padding(12.dp)
                        ) {
                            Column {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        text = "الموضوع 2 : ${subject.projectType2}",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontWeight = FontWeight.Bold,
                                            color = NeuBlue
                                        )
                                    )
                                    Text(
                                        text = subject.author2,
                                        style = MaterialTheme.typography.labelSmall.copy(color = NeuTextMuted, fontSize = 10.sp)
                                    )
                                }
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "« ${subject.title2} »",
                                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                                    color = NeuTextPrimary
                                )
                                if (isExpanded) {
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = subject.textExcerpt2,
                                        style = MaterialTheme.typography.bodySmall.copy(color = NeuTextSecondary),
                                        lineHeight = 20.sp
                                    )
                                }
                            }
                        }

                        if (isExpanded) {
                            Spacer(modifier = Modifier.height(12.dp))

                            Text(
                                text = "محاور القواعد وسلم التنقيط المعتمد :",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = NeuTextPrimary
                                )
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            subject.keyGrammarFocus.forEach { point ->
                                Text(
                                    text = "• $point",
                                    style = MaterialTheme.typography.bodySmall.copy(color = NeuTextSecondary),
                                    modifier = Modifier.padding(start = 6.dp, top = 2.dp)
                                )
                            }

                            Spacer(modifier = Modifier.height(14.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(42.dp)
                                        .neumorphicExtruded(
                                            shape = RoundedCornerShape(12.dp),
                                            backgroundColor = NeuPrimary,
                                            elevation = 2.dp
                                        )
                                        .clickable {
                                            onAskTeacherAboutSubject(
                                                "أريد مراجعة وحل موضوع بكالوريا ${subject.year} (${subject.title1}) مع شرح أسئلة الفهم والتقرير الموضوعي."
                                            )
                                        }
                                ) {
                                    Text(
                                        text = "تدرب مع الأستاذ الذكي",
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White,
                                        fontSize = 12.sp
                                    )
                                }

                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(42.dp)
                                        .neumorphicExtruded(
                                            shape = RoundedCornerShape(12.dp),
                                            backgroundColor = NeuSurface,
                                            elevation = 2.dp
                                        )
                                        .clickable {
                                            try {
                                                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(subject.officialCorrectionPdfUrl))
                                                context.startActivity(intent)
                                            } catch (e: Exception) {
                                                // ignore
                                            }
                                        }
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text(
                                            text = "التصحيح النموذجي",
                                            fontWeight = FontWeight.Bold,
                                            color = NeuPrimary,
                                            fontSize = 12.sp
                                        )
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Icon(Icons.Default.OpenInNew, contentDescription = null, tint = NeuPrimary, modifier = Modifier.size(14.dp))
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun FilterPill(
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .then(
                if (isSelected) Modifier.neumorphicSunken(shape = RoundedCornerShape(12.dp))
                else Modifier.neumorphicExtruded(shape = RoundedCornerShape(12.dp), elevation = 2.dp)
            )
            .clickable { onClick() }
            .padding(horizontal = 14.dp, vertical = 6.dp)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                color = if (isSelected) NeuPrimary else NeuTextPrimary
            )
        )
    }
}
