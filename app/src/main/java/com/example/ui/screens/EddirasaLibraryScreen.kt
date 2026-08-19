package com.example.ui.screens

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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.domain.models.BacSubjectId
import com.example.domain.models.EddirasaCategory
import com.example.domain.models.EddirasaDocument
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EddirasaLibraryScreen(
    documents: List<EddirasaDocument>,
    savedOfflineIds: Set<String>,
    onSelectDocument: (EddirasaDocument) -> Unit,
    onToggleSaveOffline: (EddirasaDocument) -> Unit,
    onAskTeacherAboutDoc: (EddirasaDocument) -> Unit,
    onBack: () -> Unit
) {
    var selectedSubject by remember { mutableStateOf<BacSubjectId?>(null) }
    var selectedCategory by remember { mutableStateOf<EddirasaCategory?>(null) }
    var selectedTrimester by remember { mutableStateOf<Int?>(null) }
    var searchQuery by remember { mutableStateOf("") }

    val filteredDocuments = documents.filter { doc ->
        val matchesSubject = selectedSubject == null || doc.subject == selectedSubject
        val matchesCategory = selectedCategory == null || doc.category == selectedCategory
        val matchesTrimester = selectedTrimester == null || doc.trimester == selectedTrimester
        val matchesQuery = searchQuery.isBlank() ||
                doc.titleArabic.contains(searchQuery, ignoreCase = true) ||
                doc.titleFrench.contains(searchQuery, ignoreCase = true) ||
                doc.keySummaryPoints.any { it.contains(searchQuery, ignoreCase = true) }
        matchesSubject && matchesCategory && matchesTrimester && matchesQuery
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "مكتبة موقع الدراسة الجزائري eddirasa.com",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = AcrylicTextPrimary
                            )
                        )
                        Text(
                            text = "فروض، دروس، ملخصات وحوليات 3AS لجميع المواد المقررة",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = AcrylicEmerald,
                                fontSize = 11.sp
                            )
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "رجوع", tint = AcrylicTextPrimary)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = AcrylicGlassWhite)
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(AcrylicBackgroundBrush)
                .padding(horizontal = 18.dp)
                .testTag("screen_eddirasa_library"),
            contentPadding = PaddingValues(top = 14.dp, bottom = 96.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Search & Direct Category Portal Card
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .acrylicCard(elevation = 5.dp)
                        .padding(16.dp)
                ) {
                    Column {
                        // Search Bar
                        OutlinedTextField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            placeholder = {
                                Text("ابحث عن فرض، ملخص، كتاب، أو منهجية...", color = AcrylicTextMuted, fontSize = 13.sp)
                            },
                            leadingIcon = {
                                Icon(Icons.Default.Search, contentDescription = null, tint = AcrylicEmerald)
                            },
                            trailingIcon = {
                                if (searchQuery.isNotEmpty()) {
                                    IconButton(onClick = { searchQuery = "" }) {
                                        Icon(Icons.Default.Clear, contentDescription = null, tint = AcrylicTextSecondary)
                                    }
                                }
                            },
                            singleLine = true,
                            shape = RoundedCornerShape(16.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = AcrylicEmerald,
                                unfocusedBorderColor = Color(0x3364748B),
                                focusedContainerColor = Color.White,
                                unfocusedContainerColor = Color(0xF5FFFFFF)
                            ),
                            modifier = Modifier.fillMaxWidth()
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        // Subject Filter Chips (All Subjects - باقي المواد)
                        Text(
                            text = "المادة الدراسية :",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, color = AcrylicEmeraldDark)
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            contentPadding = PaddingValues(vertical = 2.dp)
                        ) {
                            item {
                                AcrylicCategoryChip(
                                    label = "جميع المواد",
                                    isSelected = selectedSubject == null,
                                    onClick = { selectedSubject = null }
                                )
                            }
                            BacSubjectId.entries.forEach { subj ->
                                item {
                                    AcrylicCategoryChip(
                                        label = subj.arabicName,
                                        isSelected = selectedSubject == subj,
                                        onClick = { selectedSubject = if (selectedSubject == subj) null else subj }
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        // Category Chips (Horizontal Scrollable)
                        Text(
                            text = "نوع الوثيقة :",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, color = AcrylicTextSecondary)
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            contentPadding = PaddingValues(vertical = 2.dp)
                        ) {
                            item {
                                AcrylicCategoryChip(
                                    label = "كل الأقسام (${documents.size})",
                                    isSelected = selectedCategory == null,
                                    onClick = {
                                        selectedCategory = null
                                        selectedTrimester = null
                                    }
                                )
                            }
                            EddirasaCategory.entries.forEach { cat ->
                                item {
                                    AcrylicCategoryChip(
                                        label = cat.arabicTitle,
                                        isSelected = selectedCategory == cat,
                                        onClick = {
                                            selectedCategory = if (selectedCategory == cat) null else cat
                                            if (cat != EddirasaCategory.EXAMS) selectedTrimester = null
                                        }
                                    )
                                }
                            }
                        }

                        // Trimester Sub-Filter (If Exams selected)
                        if (selectedCategory == EddirasaCategory.EXAMS || selectedCategory == null) {
                            Spacer(modifier = Modifier.height(10.dp))
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "الفصل :",
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, color = AcrylicTextSecondary)
                                )
                                listOf(1 to "الفصل 1", 2 to "الفصل 2", 3 to "الفصل 3 (بكالوريا تجريبية)").forEach { (tNum, tLabel) ->
                                    Box(
                                        modifier = Modifier
                                            .then(
                                                if (selectedTrimester == tNum) Modifier.acrylicButton(shape = RoundedCornerShape(10.dp), color = AcrylicEmerald, elevation = 2.dp)
                                                else Modifier.acrylicSunken(shape = RoundedCornerShape(10.dp), backgroundColor = Color(0x1F64748B))
                                            )
                                            .clickable { selectedTrimester = if (selectedTrimester == tNum) null else tNum }
                                            .padding(horizontal = 10.dp, vertical = 4.dp)
                                    ) {
                                        Text(
                                            text = tLabel,
                                            style = MaterialTheme.typography.labelSmall.copy(
                                                color = if (selectedTrimester == tNum) Color.White else AcrylicTextPrimary,
                                                fontWeight = if (selectedTrimester == tNum) FontWeight.Bold else FontWeight.Normal,
                                                fontSize = 11.sp
                                            )
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Document Count
            item {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "الوثائق المتاحة (${filteredDocuments.size}) :",
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = AcrylicTextPrimary
                        )
                    )
                    Text(
                        text = "${savedOfflineIds.size} وثيقة محملة بدون إنترنت",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = AcrylicEmerald,
                            fontWeight = FontWeight.Bold
                        )
                    )
                }
            }

            // Documents List Cards
            items(filteredDocuments) { doc ->
                val isSaved = savedOfflineIds.contains(doc.id)

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .acrylicCard(elevation = 4.dp)
                        .clickable { onSelectDocument(doc) }
                        .padding(16.dp)
                        .testTag("doc_item_${doc.id}")
                ) {
                    Column {
                        Row(
                            verticalAlignment = Alignment.Top,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier
                                        .size(44.dp)
                                        .acrylicSunken(
                                            shape = RoundedCornerShape(14.dp),
                                            backgroundColor = when (doc.category) {
                                                EddirasaCategory.EXAMS -> AcrylicRoseSoft
                                                EddirasaCategory.LESSONS -> AcrylicEmeraldSoft
                                                EddirasaCategory.BOOKS -> AcrylicCyanSoft
                                                EddirasaCategory.TOOLS -> AcrylicAmberSoft
                                                EddirasaCategory.OTHER -> AcrylicIndigoSoft
                                            }
                                        )
                                ) {
                                    Icon(
                                        imageVector = when (doc.category) {
                                            EddirasaCategory.EXAMS -> Icons.Default.Quiz
                                            EddirasaCategory.LESSONS -> Icons.Default.MenuBook
                                            EddirasaCategory.BOOKS -> Icons.Default.LibraryBooks
                                            EddirasaCategory.TOOLS -> Icons.Default.Build
                                            EddirasaCategory.OTHER -> Icons.Default.FolderSpecial
                                        },
                                        contentDescription = null,
                                        tint = when (doc.category) {
                                            EddirasaCategory.EXAMS -> AcrylicRose
                                            EddirasaCategory.LESSONS -> AcrylicEmerald
                                            EddirasaCategory.BOOKS -> AcrylicCyan
                                            EddirasaCategory.TOOLS -> AcrylicAmber
                                            EddirasaCategory.OTHER -> AcrylicIndigo
                                        },
                                        modifier = Modifier.size(22.dp)
                                    )
                                }

                                Spacer(modifier = Modifier.width(12.dp))

                                Column {
                                    Text(
                                        text = doc.titleArabic,
                                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                        color = AcrylicTextPrimary,
                                        maxLines = 2
                                    )
                                    Text(
                                        text = doc.titleFrench,
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            color = AcrylicEmerald,
                                            fontWeight = FontWeight.SemiBold
                                        ),
                                        maxLines = 1
                                    )
                                }
                            }

                            // Download / Saved offline button
                            IconButton(onClick = { onToggleSaveOffline(doc) }) {
                                Icon(
                                    imageVector = if (isSaved) Icons.Default.CheckCircle else Icons.Outlined.CloudDownload,
                                    contentDescription = if (isSaved) "محفوظ" else "تحميل",
                                    tint = if (isSaved) AcrylicEmerald else AcrylicTextMuted
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        // Key points preview
                        if (doc.keySummaryPoints.isNotEmpty()) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .acrylicSunken(shape = RoundedCornerShape(12.dp), backgroundColor = Color(0x29E2E8F0))
                                    .padding(10.dp)
                            ) {
                                Column {
                                    doc.keySummaryPoints.take(2).forEach { pt ->
                                        Text(
                                            text = "• $pt",
                                            style = MaterialTheme.typography.bodySmall.copy(
                                                color = AcrylicTextSecondary,
                                                fontSize = 11.sp
                                            ),
                                            maxLines = 1
                                        )
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        // Footer with Page count, Size, and Action buttons
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "${doc.pageCount} صفحات • ${doc.fileSizeFormatted}",
                                style = MaterialTheme.typography.labelSmall.copy(color = AcrylicTextMuted, fontSize = 11.sp)
                            )

                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                // Ask Teacher action
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier
                                        .acrylicSunken(shape = RoundedCornerShape(10.dp), backgroundColor = AcrylicEmeraldSoft)
                                        .clickable { onAskTeacherAboutDoc(doc) }
                                        .padding(horizontal = 10.dp, vertical = 6.dp)
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(Icons.Default.Psychology, contentDescription = null, tint = AcrylicEmeraldDark, modifier = Modifier.size(14.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("استشر الأستاذ", style = MaterialTheme.typography.labelSmall.copy(color = AcrylicEmeraldDark, fontWeight = FontWeight.Bold))
                                    }
                                }

                                // Open In-App PDF Reader
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier
                                        .acrylicButton(shape = RoundedCornerShape(10.dp), color = AcrylicEmerald, elevation = 2.dp)
                                        .clickable { onSelectDocument(doc) }
                                        .padding(horizontal = 12.dp, vertical = 6.dp)
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text("عرض الوثيقة", style = MaterialTheme.typography.labelSmall.copy(color = Color.White, fontWeight = FontWeight.Bold))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Icon(Icons.Default.Visibility, contentDescription = null, tint = Color.White, modifier = Modifier.size(14.dp))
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
private fun AcrylicCategoryChip(
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .then(
                if (isSelected) Modifier.acrylicButton(shape = RoundedCornerShape(12.dp), color = AcrylicEmerald, elevation = 2.dp)
                else Modifier.acrylicSunken(shape = RoundedCornerShape(12.dp), backgroundColor = Color(0x2964748B))
            )
            .clickable { onClick() }
            .padding(horizontal = 14.dp, vertical = 8.dp)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                color = if (isSelected) Color.White else AcrylicTextPrimary
            )
        )
    }
}
