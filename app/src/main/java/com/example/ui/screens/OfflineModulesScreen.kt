package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.CloudDone
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.db.entities.SavedModuleEntity
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OfflineModulesScreen(
    savedModules: List<SavedModuleEntity>,
    onBack: () -> Unit,
    onRemoveModule: (String) -> Unit,
    onBrowseCurriculum: () -> Unit
) {
    val totalSizeKb = savedModules.sumOf { it.sizeKilobytes }
    val sizeText = if (totalSizeKb > 1024) String.format("%.1f ميغابايت", totalSizeKb / 1024f) else "$totalSizeKb كيلوبايت"

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "الدروس المحفوظة للمراجعة بدون إنترنت",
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
                .testTag("screen_offline_modules"),
            contentPadding = PaddingValues(top = 16.dp, bottom = 96.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .neumorphicExtruded(shape = RoundedCornerShape(24.dp), elevation = 5.dp)
                        .padding(18.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(46.dp)
                                .neumorphicSunken(shape = CircleShape)
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.CloudDone,
                                contentDescription = null,
                                tint = NeuPrimary,
                                modifier = Modifier.size(24.dp)
                            )
                        }

                        Spacer(modifier = Modifier.width(14.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "${savedModules.size} درس محفوظ وجاهز للدراسة بدون إنترنت",
                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                color = NeuTextPrimary
                            )
                            Text(
                                text = "المساحة الإجمالية المستهلكة : $sizeText",
                                style = MaterialTheme.typography.bodySmall.copy(color = NeuPrimary)
                            )
                        }
                    }
                }
            }

            if (savedModules.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .neumorphicSunken(shape = RoundedCornerShape(24.dp))
                            .padding(28.dp)
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "لا توجد دروس محفوظة حالياً",
                                style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold),
                                color = NeuTextPrimary
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "يمكنك حفظ أي درس أو ملخص أو موضوع من البرنامج السنوي لمراجعته في أي وقت بدون الحاجة للاتصال بالإنترنت.",
                                style = MaterialTheme.typography.bodySmall.copy(color = NeuTextSecondary),
                                textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                                lineHeight = 20.sp
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .neumorphicExtruded(
                                        shape = RoundedCornerShape(14.dp),
                                        backgroundColor = NeuPrimary,
                                        elevation = 3.dp
                                    )
                                    .clickable { onBrowseCurriculum() }
                                    .padding(horizontal = 20.dp, vertical = 10.dp)
                            ) {
                                Text("تصفح دروس المنهاج", fontWeight = FontWeight.Bold, color = Color.White)
                            }
                        }
                    }
                }
            } else {
                items(savedModules) { module ->
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .neumorphicExtruded(shape = RoundedCornerShape(20.dp), elevation = 4.dp)
                            .padding(16.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .size(42.dp)
                                    .neumorphicSunken(shape = RoundedCornerShape(12.dp))
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Description,
                                    contentDescription = null,
                                    tint = NeuPrimary,
                                    modifier = Modifier.size(20.dp)
                                )
                            }

                            Spacer(modifier = Modifier.width(14.dp))

                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = module.arabicTitle.ifBlank { module.title },
                                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                                    color = NeuTextPrimary
                                )
                                Text(
                                    text = "المشروع ${module.projectNumber} • ${module.sizeKilobytes} KB",
                                    style = MaterialTheme.typography.labelSmall.copy(color = NeuTextSecondary),
                                    fontSize = 11.sp
                                )
                            }

                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .size(36.dp)
                                    .neumorphicSunken(shape = CircleShape)
                                    .clickable { onRemoveModule(module.moduleId) }
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.DeleteOutline,
                                    contentDescription = "حذف من الذاكرة",
                                    tint = NeuCoral,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
