package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.TextDecrease
import androidx.compose.material.icons.rounded.TextIncrease
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.audio.TtsPlaybackState
import com.example.data.SpeakerRole
import com.example.data.StoryChapter
import com.example.data.StorySegment
import com.example.ui.components.ChapterInteractionCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChapterReaderScreen(
    chapter: StoryChapter,
    totalChapters: Int,
    isChapterCompleted: Boolean,
    isInteractionCompleted: Boolean,
    isNightMode: Boolean,
    fontScaleLevel: Int,
    ttsState: TtsPlaybackState,
    onBack: () -> Unit,
    onToggleNightMode: () -> Unit,
    onIncreaseFont: () -> Unit,
    onDecreaseFont: () -> Unit,
    onSpeakFromSegment: (Int) -> Unit,
    onStopSpeaking: () -> Unit,
    onToggleSpeed: () -> Unit,
    onCompleteInteraction: () -> Unit,
    onMarkCompletedAndNext: () -> Unit,
    onGoToPreviousChapter: () -> Unit,
    onOpenMedalScreen: () -> Unit
) {
    BackHandler {
        onStopSpeaking()
        onBack()
    }

    val listState = rememberLazyListState()
    LaunchedEffect(chapter.id) {
        listState.scrollToItem(0)
    }

    val bodyFontSize = when (fontScaleLevel) {
        0 -> 18.sp
        2 -> 25.sp
        else -> 21.sp
    }
    val bodyLineHeight = when (fontScaleLevel) {
        0 -> 30.sp
        2 -> 42.sp
        else -> 36.sp
    }

    Scaffold(
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = chapter.numberLabel,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = chapter.title,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = {
                            onStopSpeaking()
                            onBack()
                        },
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("reader_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = stringResource(R.string.cd_back)
                        )
                    }
                },
                actions = {
                    IconButton(
                        onClick = onDecreaseFont,
                        enabled = fontScaleLevel > 0,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("font_decrease_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.TextDecrease,
                            contentDescription = stringResource(R.string.cd_font_decrease)
                        )
                    }
                    IconButton(
                        onClick = onIncreaseFont,
                        enabled = fontScaleLevel < 2,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("font_increase_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.TextIncrease,
                            contentDescription = stringResource(R.string.cd_font_increase)
                        )
                    }
                    IconButton(
                        onClick = onToggleNightMode,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("toggle_night_mode_button")
                    ) {
                        Icon(
                            imageVector = if (isNightMode) Icons.Rounded.LightMode else Icons.Rounded.DarkMode,
                            contentDescription = stringResource(R.string.cd_toggle_theme)
                        )
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        },
        bottomBar = {
            Surface(
                tonalElevation = 4.dp,
                shadowElevation = 6.dp,
                color = MaterialTheme.colorScheme.surface
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (chapter.id > 1) {
                        OutlinedButton(
                            onClick = {
                                onStopSpeaking()
                                onGoToPreviousChapter()
                            },
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("prev_chapter_button")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(text = "السابق", style = MaterialTheme.typography.labelLarge)
                        }
                    }

                    Button(
                        onClick = {
                            onStopSpeaking()
                            if (chapter.id >= totalChapters) {
                                onMarkCompletedAndNext()
                                onOpenMedalScreen()
                            } else {
                                onMarkCompletedAndNext()
                            }
                        },
                        modifier = Modifier
                            .weight(1f)
                            .minimumInteractiveComponentSize()
                            .testTag("next_or_complete_button"),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary,
                            contentColor = MaterialTheme.colorScheme.onPrimary
                        )
                    ) {
                        Icon(
                            imageVector = if (chapter.id >= totalChapters) {
                                Icons.Rounded.EmojiEvents
                            } else if (isChapterCompleted) {
                                Icons.AutoMirrored.Rounded.ArrowForward
                            } else {
                                Icons.Rounded.CheckCircle
                            },
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = when {
                                chapter.id >= totalChapters -> "ختم القصة واستلام الوسام"
                                isChapterCompleted -> "الفصل التالي"
                                else -> "أتممت الفصل • التالي"
                            },
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 640.dp),
                contentPadding = PaddingValues(horizontal = 18.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    ChapterHeroCard(chapter = chapter)
                }

                item {
                    AudioNarrationBar(
                        ttsState = ttsState,
                        onPlayToggle = {
                            if (ttsState.isSpeaking) {
                                onStopSpeaking()
                            } else {
                                onSpeakFromSegment(0)
                            }
                        },
                        onToggleSpeed = onToggleSpeed
                    )
                }

                itemsIndexed(chapter.segments) { index, segment ->
                    val isBeingSpoken = ttsState.isSpeaking && ttsState.currentSegmentIndex == index
                    when (segment) {
                        is StorySegment.Narration -> NarrationParagraph(
                            text = segment.text,
                            fontSize = bodyFontSize,
                            lineHeight = bodyLineHeight,
                            isHighlighted = isBeingSpoken,
                            onTapToRead = {
                                if (ttsState.isArabicAvailable) {
                                    onSpeakFromSegment(index)
                                }
                            }
                        )
                        is StorySegment.Dialogue -> DialogueBubbleCard(
                            dialogue = segment,
                            fontSize = bodyFontSize,
                            lineHeight = bodyLineHeight,
                            isHighlighted = isBeingSpoken,
                            onTapToRead = {
                                if (ttsState.isArabicAvailable) {
                                    onSpeakFromSegment(index)
                                }
                            }
                        )
                        is StorySegment.QuotePlaque -> QuotePlaqueCard(
                            text = segment.text,
                            isHighlighted = isBeingSpoken
                        )
                    }
                }

                if (chapter.interaction != null) {
                    item {
                        Spacer(modifier = Modifier.height(4.dp))
                        ChapterInteractionCard(
                            chapterId = chapter.id,
                            interaction = chapter.interaction,
                            isAlreadyCompleted = isInteractionCompleted,
                            onCompleted = onCompleteInteraction
                        )
                    }
                }

                item {
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}

@Composable
private fun ChapterHeroCard(chapter: StoryChapter) {
    Surface(
        shape = MaterialTheme.shapes.large,
        tonalElevation = 2.dp,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f))
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(210.dp)
        ) {
            Image(
                painter = painterResource(id = chapter.illustrationRes),
                contentDescription = stringResource(R.string.cd_chapter_illustration),
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.Transparent,
                                Color.Black.copy(alpha = 0.68f)
                            )
                        )
                    )
            )
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.secondary,
                    shape = MaterialTheme.shapes.small
                ) {
                    Text(
                        text = "${chapter.numberLabel} • ${chapter.badgeLabel}",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSecondary,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
                Text(
                    text = chapter.title,
                    style = MaterialTheme.typography.headlineMedium,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
private fun AudioNarrationBar(
    ttsState: TtsPlaybackState,
    onPlayToggle: () -> Unit,
    onToggleSpeed: () -> Unit
) {
    Surface(
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Button(
                    onClick = onPlayToggle,
                    enabled = ttsState.isReady && ttsState.isArabicAvailable,
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("tts_play_button"),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (ttsState.isSpeaking) {
                            MaterialTheme.colorScheme.tertiary
                        } else {
                            MaterialTheme.colorScheme.primary
                        }
                    )
                ) {
                    Icon(
                        imageVector = if (ttsState.isSpeaking) Icons.Rounded.Stop else Icons.Rounded.VolumeUp,
                        contentDescription = stringResource(R.string.cd_tts_toggle)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (ttsState.isSpeaking) {
                            stringResource(R.string.btn_stop_listening)
                        } else {
                            stringResource(R.string.btn_listen)
                        },
                        style = MaterialTheme.typography.labelLarge
                    )
                }

                FilterChip(
                    selected = ttsState.isSlowSpeed,
                    onClick = onToggleSpeed,
                    enabled = ttsState.isArabicAvailable,
                    modifier = Modifier.testTag("tts_speed_chip"),
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Rounded.Speed,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                    },
                    label = {
                        Text(
                            text = if (ttsState.isSlowSpeed) {
                                stringResource(R.string.speed_slow)
                            } else {
                                stringResource(R.string.speed_normal)
                            },
                            style = MaterialTheme.typography.labelMedium
                        )
                    }
                )
            }

            if (ttsState.isReady && !ttsState.isArabicAvailable) {
                Text(
                    text = stringResource(R.string.tts_unavailable),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun NarrationParagraph(
    text: String,
    fontSize: androidx.compose.ui.unit.TextUnit,
    lineHeight: androidx.compose.ui.unit.TextUnit,
    isHighlighted: Boolean,
    onTapToRead: () -> Unit
) {
    val bgColor by animateColorAsState(
        targetValue = if (isHighlighted) {
            MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f)
        } else {
            Color.Transparent
        },
        label = "narration_highlight"
    )
    Text(
        text = text,
        style = MaterialTheme.typography.bodyLarge.copy(
            fontSize = fontSize,
            lineHeight = lineHeight
        ),
        color = MaterialTheme.colorScheme.onBackground,
        modifier = Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.small)
            .background(bgColor)
            .clickable { onTapToRead() }
            .padding(horizontal = 8.dp, vertical = 4.dp)
    )
}

@Composable
private fun DialogueBubbleCard(
    dialogue: StorySegment.Dialogue,
    fontSize: androidx.compose.ui.unit.TextUnit,
    lineHeight: androidx.compose.ui.unit.TextUnit,
    isHighlighted: Boolean,
    onTapToRead: () -> Unit
) {
    val (emoji, containerColor) = when (dialogue.speakerRole) {
        SpeakerRole.FALFUL -> "🐰" to MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.75f)
        SpeakerRole.MOTHER -> "🌸" to MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.7f)
        SpeakerRole.OWL -> "🦉" to MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.75f)
        SpeakerRole.MONKEY -> "🐒" to MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.65f)
        SpeakerRole.TURTLE -> "🐢" to MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f)
        SpeakerRole.WOLF -> "🐺" to MaterialTheme.colorScheme.surfaceVariant
    }

    Surface(
        shape = MaterialTheme.shapes.medium,
        color = containerColor,
        border = BorderStroke(
            width = if (isHighlighted) 2.dp else 1.dp,
            color = if (isHighlighted) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)
        ),
        modifier = Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.medium)
            .clickable { onTapToRead() }
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(text = emoji, fontSize = 18.sp)
                Text(
                    text = dialogue.speaker,
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
            }
            Text(
                text = "«${dialogue.text}»",
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontSize = fontSize,
                    lineHeight = lineHeight
                ),
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
private fun QuotePlaqueCard(
    text: String,
    isHighlighted: Boolean
) {
    Surface(
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.secondaryContainer,
        border = BorderStroke(
            width = if (isHighlighted) 2.5.dp else 1.5.dp,
            color = MaterialTheme.colorScheme.secondary
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                imageVector = Icons.Rounded.AutoStories,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.secondary,
                modifier = Modifier.size(26.dp)
            )
            Text(
                text = text,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSecondaryContainer,
                textAlign = TextAlign.Center
            )
        }
    }
}
