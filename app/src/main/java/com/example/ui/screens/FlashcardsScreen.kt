package com.example.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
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
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.domain.models.Flashcard
import com.example.domain.models.FlashcardDeck
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FlashcardsScreen(
    decks: List<FlashcardDeck>,
    onBack: () -> Unit
) {
    var selectedDeck by remember { mutableStateOf<FlashcardDeck?>(null) }
    var currentCardIndex by remember { mutableIntStateOf(0) }
    var isCardFlipped by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = selectedDeck?.titleArabic ?: "بطاقات الاستذكار السريع (Flashcards)",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = NeuTextPrimary
                        ),
                        maxLines = 1
                    )
                },
                navigationIcon = {
                    IconButton(onClick = {
                        if (selectedDeck != null) {
                            selectedDeck = null
                            currentCardIndex = 0
                            isCardFlipped = false
                        } else {
                            onBack()
                        }
                    }) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "رجوع")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = NeuSurface)
            )
        }
    ) { padding ->
        val activeDeck = selectedDeck
        if (activeDeck == null) {
            // Deck Selection View
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .background(NeuCanvas)
                    .padding(horizontal = 20.dp)
                    .testTag("screen_flashcards_decks"),
                contentPadding = PaddingValues(top = 14.dp, bottom = 96.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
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
                                        imageVector = Icons.Default.Style,
                                        contentDescription = null,
                                        tint = NeuPrimary,
                                        modifier = Modifier.size(22.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Column {
                                    Text(
                                        text = "المراجعة التفاعلية بنظام التكرار المتباعد",
                                        style = MaterialTheme.typography.titleSmall.copy(
                                            fontWeight = FontWeight.Bold,
                                            color = NeuTextPrimary
                                        )
                                    )
                                    Text(
                                        text = "تثبيت روابط المعنى والمصطلحات الأساسية لاختبار البكالوريا",
                                        style = MaterialTheme.typography.labelSmall.copy(color = NeuTextSecondary)
                                    )
                                }
                            }
                        }
                    }
                }

                items(decks) { deck ->
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .neumorphicExtruded(shape = RoundedCornerShape(22.dp), elevation = 4.dp)
                            .clickable {
                                selectedDeck = deck
                                currentCardIndex = 0
                                isCardFlipped = false
                            }
                            .padding(18.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .size(50.dp)
                                    .neumorphicSunken(shape = RoundedCornerShape(16.dp))
                            ) {
                                Icon(
                                    imageVector = when (deck.iconName) {
                                        "link" -> Icons.Default.Link
                                        "psychology" -> Icons.Default.Psychology
                                        else -> Icons.Default.MenuBook
                                    },
                                    contentDescription = null,
                                    tint = NeuPrimary,
                                    modifier = Modifier.size(24.dp)
                                )
                            }

                            Spacer(modifier = Modifier.width(14.dp))

                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = deck.titleArabic,
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                    color = NeuTextPrimary
                                )
                                Text(
                                    text = deck.titleFrench,
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = NeuPrimary,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = deck.description,
                                    style = MaterialTheme.typography.bodySmall.copy(color = NeuTextSecondary),
                                    maxLines = 2
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Box(
                                    modifier = Modifier
                                        .neumorphicSunken(shape = RoundedCornerShape(6.dp))
                                        .padding(horizontal = 8.dp, vertical = 2.dp)
                                ) {
                                    Text(
                                        text = "${deck.cards.size} بطاقات تفاعلية",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            color = NeuTextMuted,
                                            fontSize = 10.sp
                                        )
                                    )
                                }
                            }

                            Icon(Icons.Default.ChevronRight, contentDescription = null, tint = NeuTextMuted)
                        }
                    }
                }
            }
        } else {
            // Interactive 3D Card Review View
            val cards = activeDeck.cards
            val currentCard = cards[currentCardIndex]

            val rotation by animateFloatAsState(
                targetValue = if (isCardFlipped) 180f else 0f,
                animationSpec = tween(durationMillis = 400),
                label = "cardFlip"
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .background(NeuCanvas)
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Header progress
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "البطاقة ${currentCardIndex + 1} من ${cards.size}",
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = NeuPrimary
                        )
                    )
                    Text(
                        text = "اضغط على البطاقة لقلبها 👆",
                        style = MaterialTheme.typography.labelSmall.copy(color = NeuTextMuted)
                    )
                }

                Spacer(modifier = Modifier.height(18.dp))

                // The 3D Flip Card
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .graphicsLayer {
                            rotationY = rotation
                            cameraDistance = 12f * density
                        }
                        .neumorphicExtruded(
                            shape = RoundedCornerShape(28.dp),
                            elevation = 8.dp,
                            backgroundColor = NeuSurface
                        )
                        .clickable { isCardFlipped = !isCardFlipped }
                        .padding(24.dp)
                ) {
                    if (rotation <= 90f) {
                        // Front Face (French term)
                        Column(
                            modifier = Modifier.fillMaxSize(),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Box(
                                modifier = Modifier
                                    .neumorphicSunken(shape = RoundedCornerShape(8.dp))
                                    .padding(horizontal = 10.dp, vertical = 4.dp)
                            ) {
                                Text(
                                    text = currentCard.category,
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = NeuPrimary,
                                        fontWeight = FontWeight.Bold
                                    )
                                )
                            }

                            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                                Text(
                                    text = currentCard.frontFrench,
                                    style = MaterialTheme.typography.headlineSmall.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = NeuTextPrimary
                                    ),
                                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = currentCard.grammaticalRole,
                                    style = MaterialTheme.typography.bodyMedium.copy(
                                        color = NeuPrimary,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                )
                            }

                            Text(
                                text = "اضغط لرؤية المعنى بالعربية وسؤال البكالوريا 🔄",
                                style = MaterialTheme.typography.labelSmall.copy(color = NeuTextMuted),
                                modifier = Modifier.align(Alignment.CenterHorizontally)
                            )
                        }
                    } else {
                        // Back Face (Arabic meaning & BAC tip)
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .graphicsLayer { rotationY = 180f },
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Box(
                                    modifier = Modifier
                                        .neumorphicSunken(shape = RoundedCornerShape(8.dp))
                                        .padding(horizontal = 10.dp, vertical = 4.dp)
                                ) {
                                    Text(
                                        text = "المعنى والاستخدام بالبكالوريا 🇩🇿",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            color = NeuPrimary,
                                            fontWeight = FontWeight.Bold
                                        )
                                    )
                                }

                                Spacer(modifier = Modifier.height(14.dp))

                                Text(
                                    text = currentCard.backArabic,
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = NeuTextPrimary
                                    )
                                )

                                Spacer(modifier = Modifier.height(12.dp))

                                Text(
                                    text = "مثال في الجملة :",
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, color = NeuTextSecondary)
                                )
                                Text(
                                    text = "« ${currentCard.exampleSentence} »",
                                    style = MaterialTheme.typography.bodySmall.copy(color = NeuPrimaryDark, lineHeight = 20.sp)
                                )

                                Spacer(modifier = Modifier.height(10.dp))

                                Text(
                                    text = "💡 تنبيه البكالوريا : ${currentCard.bacTip}",
                                    style = MaterialTheme.typography.bodySmall.copy(color = NeuTextSecondary, lineHeight = 20.sp)
                                )
                            }

                            Text(
                                text = "اضغط للعودة إلى وجه البطاقة 🔄",
                                style = MaterialTheme.typography.labelSmall.copy(color = NeuTextMuted),
                                modifier = Modifier.align(Alignment.CenterHorizontally)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Mastery Action Buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .neumorphicExtruded(shape = RoundedCornerShape(14.dp), elevation = 3.dp)
                            .clickable {
                                isCardFlipped = false
                                if (currentCardIndex + 1 < cards.size) {
                                    currentCardIndex += 1
                                } else {
                                    currentCardIndex = 0
                                }
                            }
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Refresh, contentDescription = null, tint = NeuCoral, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("أحتاج مراجعتها", fontWeight = FontWeight.Bold, color = NeuCoral)
                        }
                    }

                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .neumorphicExtruded(
                                shape = RoundedCornerShape(14.dp),
                                backgroundColor = NeuPrimary,
                                elevation = 3.dp
                            )
                            .clickable {
                                isCardFlipped = false
                                if (currentCardIndex + 1 < cards.size) {
                                    currentCardIndex += 1
                                } else {
                                    currentCardIndex = 0
                                }
                            }
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("أتقنتها بنجاح", fontWeight = FontWeight.Bold, color = Color.White)
                        }
                    }
                }
            }
        }
    }
}
