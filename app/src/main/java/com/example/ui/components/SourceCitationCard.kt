package com.example.ui.components

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.OpenInNew
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.repository.SourceCitation
import com.example.domain.models.Branch
import com.example.ui.theme.*

@Composable
fun SourceCitationCard(
    citation: SourceCitation,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    Box(
        modifier = modifier
            .fillMaxWidth()
            .neumorphicSunken(shape = RoundedCornerShape(16.dp))
            .clickable {
                try {
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(citation.url))
                    context.startActivity(intent)
                } catch (e: Exception) {
                    // Ignore
                }
            }
            .padding(14.dp)
            .testTag("card_source_citation")
    ) {
        Column {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.MenuBook,
                        contentDescription = null,
                        tint = NeuPrimary,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "المصدر : ${citation.sourceSite}",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = NeuPrimary
                        )
                    )
                }

                Box(
                    modifier = Modifier
                        .neumorphicExtruded(shape = RoundedCornerShape(6.dp), elevation = 1.dp)
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = citation.resourceType,
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = NeuPrimaryDark,
                            fontWeight = FontWeight.Bold
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = citation.title,
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                color = NeuTextPrimary
            )

            citation.excerpt?.let { excerpt ->
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "« $excerpt »",
                    style = MaterialTheme.typography.bodySmall.copy(color = NeuTextSecondary),
                    maxLines = 2
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.End,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "فتح الوثيقة الرسمية من موقع دراسة",
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = NeuPrimary,
                        fontWeight = FontWeight.SemiBold
                    )
                )
                Spacer(modifier = Modifier.width(4.dp))
                Icon(
                    imageVector = Icons.Default.OpenInNew,
                    contentDescription = null,
                    tint = NeuPrimary,
                    modifier = Modifier.size(14.dp)
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BranchSelectorSheet(
    currentBranch: Branch,
    onBranchSelected: (Branch) -> Unit,
    onDismiss: () -> Unit
) {
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = NeuSurface,
        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 8.dp)
        ) {
            Text(
                text = "اختر شعبتك في البكالوريا 🇩🇿",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = NeuTextPrimary
                )
            )
            Text(
                text = "جميع شعب التعليم الثانوي - الجزائر (السنة الثالثة ثانوي 3AS)",
                style = MaterialTheme.typography.bodySmall.copy(color = NeuTextSecondary)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Branch.entries.forEach { branch ->
                val isSelected = branch == currentBranch

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 5.dp)
                        .then(
                            if (isSelected) {
                                Modifier.neumorphicSunken(shape = RoundedCornerShape(18.dp))
                            } else {
                                Modifier.neumorphicExtruded(shape = RoundedCornerShape(18.dp), elevation = 3.dp)
                            }
                        )
                        .clickable {
                            onBranchSelected(branch)
                            onDismiss()
                        }
                        .padding(14.dp)
                        .testTag("branch_item_${branch.code}")
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier
                                        .size(34.dp)
                                        .then(
                                            if (isSelected) Modifier.neumorphicExtruded(shape = RoundedCornerShape(8.dp), backgroundColor = NeuPrimary, elevation = 2.dp)
                                            else Modifier.neumorphicSunken(shape = RoundedCornerShape(8.dp))
                                        )
                                ) {
                                    Text(
                                        text = branch.code,
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontWeight = FontWeight.Bold,
                                            color = if (isSelected) Color.White else NeuTextPrimary
                                        )
                                    )
                                }
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(
                                    text = branch.arabicName,
                                    style = MaterialTheme.typography.bodyMedium.copy(
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                        color = NeuTextPrimary
                                    )
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "${branch.frenchName} • معامل مادة الفرنسية : ${branch.coefficientFrench}",
                                style = MaterialTheme.typography.bodySmall.copy(color = NeuTextSecondary)
                            )
                        }

                        if (isSelected) {
                            Icon(
                                imageVector = Icons.Default.CheckCircle,
                                contentDescription = "محدد",
                                tint = NeuPrimary
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
