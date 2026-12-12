package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.QuizQuestion
import com.example.data.ReadingProgressState

@Composable
fun MedalScreen(
    progress: ReadingProgressState,
    questions: List<QuizQuestion>,
    onQuizScoreSaved: (Int) -> Unit,
    onResetProgress: () -> Unit,
    onGoToStory: () -> Unit,
    modifier: Modifier = Modifier
) {
    val selectedAnswers = remember { mutableStateMapOf<Int, Int>() }
    var quizAttemptKey by remember { mutableIntStateOf(0) }

    val currentCorrectCount = questions.count { q ->
        selectedAnswers[q.id] == q.correctIndex
    }
    val allQuestionsAnswered = selectedAnswers.size == questions.size

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 640.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Spacer(modifier = Modifier.statusBarsPadding())
                Text(
                    text = "وسام البطل وتحدي الحكاية",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }

            item {
                HeroMedalShowcaseCard(
                    hasEarnedMedal = progress.hasEarnedMedal,
                    completedChapters = progress.completedChapters.size,
                    completedInteractions = progress.completedInteractions.size,
                    bestQuizScore = maxOf(progress.quizBestScore, currentCorrectCount),
                    totalQuestions = questions.size,
                    onGoToStory = onGoToStory
                )
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(
                            text = "تحدي أبطال الغابة",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = "أجب عن أسئلة القصة لتختبر ذاكرتك وذكاءك",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    if (selectedAnswers.isNotEmpty()) {
                        TextButton(
                            onClick = {
                                selectedAnswers.clear()
                                quizAttemptKey++
                            },
                            modifier = Modifier.testTag("reset_quiz_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Refresh,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("إعادة")
                        }
                    }
                }
            }

            items(questions.size, key = { idx -> "${quizAttemptKey}_${questions[idx].id}" }) { idx ->
                val question = questions[idx]
                QuizQuestionCard(
                    index = idx + 1,
                    question = question,
                    selectedIndex = selectedAnswers[question.id],
                    onSelectOption = { optIndex ->
                        if (!selectedAnswers.containsKey(question.id)) {
                            selectedAnswers[question.id] = optIndex
                            val updatedScore = questions.count { q -> selectedAnswers[q.id] == q.correctIndex }
                            if (selectedAnswers.size == questions.size) {
                                onQuizScoreSaved(updatedScore)
                            }
                        }
                    }
                )
            }

            if (allQuestionsAnswered) {
                item {
                    Surface(
                        shape = MaterialTheme.shapes.large,
                        color = MaterialTheme.colorScheme.secondaryContainer,
                        border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.secondary)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.AutoAwesome,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.size(32.dp)
                            )
                            Text(
                                text = "نتيجتك: $currentCorrectCount من ${questions.size}",
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                            Text(
                                text = if (currentCorrectCount >= 4) {
                                    "ممتاز يا بطل! أنت تعرف حكاية فلفول وتؤمن بأن الشجاعة الحقيقية في مساعدة الآخرين!"
                                } else {
                                    "محاولة جميلة! يمكنك قراءة الفصول مرة أخرى ثم إعادة التحدي."
                                },
                                style = MaterialTheme.typography.bodyMedium,
                                textAlign = TextAlign.Center,
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                        }
                    }
                }
            }

            item {
                if (progress.completedChapters.isNotEmpty() || progress.completedInteractions.isNotEmpty()) {
                    OutlinedButton(
                        onClick = {
                            selectedAnswers.clear()
                            onResetProgress()
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .minimumInteractiveComponentSize()
                            .testTag("reset_progress_button")
                    ) {
                        Icon(Icons.Rounded.Refresh, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("بدء المغامرة من الصفر", style = MaterialTheme.typography.labelLarge)
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun HeroMedalShowcaseCard(
    hasEarnedMedal: Boolean,
    completedChapters: Int,
    completedInteractions: Int,
    bestQuizScore: Int,
    totalQuestions: Int,
    onGoToStory: () -> Unit
) {
    val scale by animateFloatAsState(
        targetValue = if (hasEarnedMedal) 1.05f else 1f,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "medal_scale"
    )

    Card(
        shape = MaterialTheme.shapes.extraLarge,
        colors = CardDefaults.cardColors(
            containerColor = if (hasEarnedMedal) {
                MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f)
            } else {
                MaterialTheme.colorScheme.surface
            }
        ),
        border = BorderStroke(
            width = 1.5.dp,
            color = if (hasEarnedMedal) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.outline
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (hasEarnedMedal) {
                Image(
                    painter = painterResource(id = R.drawable.img_magic_garden),
                    contentDescription = "احتفال الغابة ببطل القصة فلفول",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(165.dp)
                        .clip(MaterialTheme.shapes.large)
                )
            }

            Surface(
                shape = CircleShape,
                color = if (hasEarnedMedal) {
                    MaterialTheme.colorScheme.secondary
                } else {
                    MaterialTheme.colorScheme.surfaceVariant
                },
                modifier = Modifier
                    .size(76.dp)
                    .scale(scale)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = if (hasEarnedMedal) Icons.Rounded.EmojiEvents else Icons.Rounded.Lock,
                        contentDescription = null,
                        tint = if (hasEarnedMedal) {
                            MaterialTheme.colorScheme.onSecondary
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        },
                        modifier = Modifier.size(38.dp)
                    )
                }
            }

            Text(
                text = if (hasEarnedMedal) {
                    "«الشجاعة والطيبة تصنعان الأبطال»"
                } else {
                    "وسام الشجاعة والطيبة مغلق"
                },
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurface
            )

            Text(
                text = if (hasEarnedMedal) {
                    "تهانينا! لقد أتممت رحلة الأرنب فلفول وأصدقائه وفتحت الكنز الحقيقي للغابة."
                } else {
                    "اقرأ جميع الفصول السبعة (أتممت $completedChapters من ٧) لتحصل على ميدالية فلفول الذهبية!"
                },
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                StatChip(
                    label = "الفصول",
                    value = "$completedChapters / 7",
                    modifier = Modifier.weight(1f)
                )
                StatChip(
                    label = "الأنشطة",
                    value = "$completedInteractions / 5",
                    modifier = Modifier.weight(1f)
                )
                StatChip(
                    label = "التحدي",
                    value = "$bestQuizScore / $totalQuestions",
                    modifier = Modifier.weight(1f)
                )
            }

            if (!hasEarnedMedal) {
                Button(
                    onClick = onGoToStory,
                    modifier = Modifier
                        .fillMaxWidth()
                        .minimumInteractiveComponentSize()
                        .testTag("medal_go_story_button"),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary
                    )
                ) {
                    Icon(Icons.Rounded.Star, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("أكمل قراءة القصة", style = MaterialTheme.typography.labelLarge)
                }
            }
        }
    }
}

@Composable
private fun StatChip(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f))
    ) {
        Column(
            modifier = Modifier.padding(vertical = 10.dp, horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun QuizQuestionCard(
    index: Int,
    question: QuizQuestion,
    selectedIndex: Int?,
    onSelectOption: (Int) -> Unit
) {
    val answered = selectedIndex != null
    val isCorrect = selectedIndex == question.correctIndex

    Card(
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = "السؤال $index: ${question.question}",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )

            question.options.forEachIndexed { optIdx, optionText ->
                val isThisSelected = selectedIndex == optIdx
                val isThisCorrect = optIdx == question.correctIndex
                val bgColor = when {
                    answered && isThisCorrect -> MaterialTheme.colorScheme.primaryContainer
                    answered && isThisSelected && !isThisCorrect -> MaterialTheme.colorScheme.tertiaryContainer
                    else -> MaterialTheme.colorScheme.background
                }
                val borderColor = when {
                    answered && isThisCorrect -> MaterialTheme.colorScheme.primary
                    answered && isThisSelected && !isThisCorrect -> MaterialTheme.colorScheme.tertiary
                    else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                }

                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(MaterialTheme.shapes.medium)
                        .minimumInteractiveComponentSize()
                        .clickable(enabled = !answered) { onSelectOption(optIdx) }
                        .testTag("quiz_q${question.id}_opt_$optIdx"),
                    shape = MaterialTheme.shapes.medium,
                    color = bgColor,
                    border = BorderStroke(1.2.dp, borderColor)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = optionText,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = if (isThisSelected || (answered && isThisCorrect)) {
                                FontWeight.Bold
                            } else {
                                FontWeight.Normal
                            },
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.weight(1f)
                        )
                        if (answered && isThisCorrect) {
                            Icon(
                                imageVector = Icons.Rounded.CheckCircle,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }

            AnimatedVisibility(visible = answered) {
                Surface(
                    shape = MaterialTheme.shapes.medium,
                    color = if (isCorrect) {
                        MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f)
                    } else {
                        MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f)
                    }
                ) {
                    Text(
                        text = question.explanation,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp)
                    )
                }
            }
        }
    }
}
