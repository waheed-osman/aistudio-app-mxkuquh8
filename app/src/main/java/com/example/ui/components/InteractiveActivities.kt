package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DirectionsBoat
import androidx.compose.material.icons.rounded.Eco
import androidx.compose.material.icons.rounded.Key
import androidx.compose.material.icons.rounded.LockOpen
import androidx.compose.material.icons.rounded.Park
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.ChapterInteraction

@Composable
fun ChapterInteractionCard(
    chapterId: Int,
    interaction: ChapterInteraction,
    isAlreadyCompleted: Boolean,
    onCompleted: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f)
        ),
        border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.5f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(
                    shape = MaterialTheme.shapes.small,
                    color = MaterialTheme.colorScheme.secondary
                ) {
                    Icon(
                        imageVector = when (interaction) {
                            is ChapterInteraction.DigOakTree -> Icons.Rounded.Key
                            is ChapterInteraction.BuildBoat -> Icons.Rounded.DirectionsBoat
                            is ChapterInteraction.WolfRiddle -> Icons.Rounded.Psychology
                            is ChapterInteraction.UnlockMountainDoor -> Icons.Rounded.LockOpen
                            is ChapterInteraction.PlantForestSeeds -> Icons.Rounded.Park
                        },
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSecondary,
                        modifier = Modifier
                            .padding(8.dp)
                            .size(22.dp)
                    )
                }
                Text(
                    text = "نشاط المغامرة التفاعلي",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                    fontWeight = FontWeight.Bold
                )
            }

            when (interaction) {
                is ChapterInteraction.DigOakTree -> DigOakTreeContent(
                    chapterId = chapterId,
                    interaction = interaction,
                    isAlreadyCompleted = isAlreadyCompleted,
                    onCompleted = onCompleted
                )
                is ChapterInteraction.BuildBoat -> BuildBoatContent(
                    chapterId = chapterId,
                    interaction = interaction,
                    isAlreadyCompleted = isAlreadyCompleted,
                    onCompleted = onCompleted
                )
                is ChapterInteraction.WolfRiddle -> WolfRiddleContent(
                    chapterId = chapterId,
                    interaction = interaction,
                    isAlreadyCompleted = isAlreadyCompleted,
                    onCompleted = onCompleted
                )
                is ChapterInteraction.UnlockMountainDoor -> UnlockDoorContent(
                    chapterId = chapterId,
                    interaction = interaction,
                    isAlreadyCompleted = isAlreadyCompleted,
                    onCompleted = onCompleted
                )
                is ChapterInteraction.PlantForestSeeds -> PlantSeedsContent(
                    chapterId = chapterId,
                    interaction = interaction,
                    isAlreadyCompleted = isAlreadyCompleted,
                    onCompleted = onCompleted
                )
            }
        }
    }
}

@Composable
private fun DigOakTreeContent(
    chapterId: Int,
    interaction: ChapterInteraction.DigOakTree,
    isAlreadyCompleted: Boolean,
    onCompleted: () -> Unit
) {
    var digCount by remember(chapterId, isAlreadyCompleted) {
        mutableIntStateOf(if (isAlreadyCompleted) 3 else 0)
    }
    val completed = digCount >= 3

    Text(
        text = interaction.prompt,
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurface
    )

    LinearProgressIndicator(
        progress = { digCount / 3f },
        modifier = Modifier
            .fillMaxWidth()
            .height(10.dp)
            .clip(MaterialTheme.shapes.small),
        color = MaterialTheme.colorScheme.secondary,
        trackColor = MaterialTheme.colorScheme.surface
    )

    if (!completed) {
        Button(
            onClick = {
                val next = digCount + 1
                digCount = next
                if (next >= 3) onCompleted()
            },
            modifier = Modifier
                .fillMaxWidth()
                .minimumInteractiveComponentSize()
                .testTag("dig_oak_button"),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.secondary,
                contentColor = MaterialTheme.colorScheme.onSecondary
            )
        ) {
            Icon(Icons.Rounded.AutoAwesome, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = when (digCount) {
                    0 -> "احفر في التراب (١ / ٣)"
                    1 -> "استمر بالحفر... هناك لمعان! (٢ / ٣)"
                    else -> "أزح التراب الأخير! (٣ / ٣)"
                },
                style = MaterialTheme.typography.labelLarge
            )
        }
    }

    AnimatedVisibility(
        visible = completed,
        enter = fadeIn() + scaleIn(spring(stiffness = Spring.StiffnessMediumLow))
    ) {
        SuccessBanner(text = interaction.successMessage)
    }
}

@Composable
private fun BuildBoatContent(
    chapterId: Int,
    interaction: ChapterInteraction.BuildBoat,
    isAlreadyCompleted: Boolean,
    onCompleted: () -> Unit
) {
    val completedSteps = remember(chapterId, isAlreadyCompleted) {
        mutableStateListOf<Boolean>().apply {
            repeat(interaction.steps.size) { add(isAlreadyCompleted) }
        }
    }
    val allDone = completedSteps.all { it }

    Text(
        text = interaction.prompt,
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurface
    )

    interaction.steps.forEachIndexed { index, stepLabel ->
        val done = completedSteps.getOrElse(index) { false }
        val cardColor by animateColorAsState(
            targetValue = if (done) {
                MaterialTheme.colorScheme.primaryContainer
            } else {
                MaterialTheme.colorScheme.surface
            },
            label = "boat_step_color"
        )
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .clip(MaterialTheme.shapes.medium)
                .minimumInteractiveComponentSize()
                .clickable(enabled = !done) {
                    completedSteps[index] = true
                    if (completedSteps.all { it }) {
                        onCompleted()
                    }
                }
                .testTag("boat_step_$index"),
            color = cardColor,
            shape = MaterialTheme.shapes.medium,
            border = BorderStroke(
                1.dp,
                if (done) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
            )
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Icon(
                    imageVector = if (done) Icons.Rounded.CheckCircle else Icons.Rounded.RadioButtonUnchecked,
                    contentDescription = null,
                    tint = if (done) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = stepLabel,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = if (done) FontWeight.Bold else FontWeight.Normal,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }

    AnimatedVisibility(visible = allDone) {
        SuccessBanner(text = interaction.successMessage)
    }
}

@Composable
private fun WolfRiddleContent(
    chapterId: Int,
    interaction: ChapterInteraction.WolfRiddle,
    isAlreadyCompleted: Boolean,
    onCompleted: () -> Unit
) {
    var selectedOption by remember(chapterId, isAlreadyCompleted) {
        mutableIntStateOf(if (isAlreadyCompleted) interaction.correctIndex else -1)
    }
    val solved = selectedOption == interaction.correctIndex

    Text(
        text = interaction.question,
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.onSurface
    )

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        interaction.options.forEachIndexed { index, option ->
            val isSelected = selectedOption == index
            val isCorrectOption = index == interaction.correctIndex
            OutlinedButton(
                onClick = {
                    selectedOption = index
                    if (isCorrectOption) {
                        onCompleted()
                    }
                },
                modifier = Modifier
                    .weight(1f)
                    .minimumInteractiveComponentSize()
                    .testTag("wolf_riddle_option_$index"),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = when {
                        isSelected && isCorrectOption -> MaterialTheme.colorScheme.primaryContainer
                        isSelected && !isCorrectOption -> MaterialTheme.colorScheme.tertiaryContainer
                        else -> MaterialTheme.colorScheme.surface
                    }
                ),
                border = BorderStroke(
                    1.5.dp,
                    when {
                        isSelected && isCorrectOption -> MaterialTheme.colorScheme.primary
                        isSelected && !isCorrectOption -> MaterialTheme.colorScheme.tertiary
                        else -> MaterialTheme.colorScheme.outline
                    }
                )
            ) {
                Text(
                    text = option,
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }

    if (selectedOption != -1 && !solved) {
        Surface(
            color = MaterialTheme.colorScheme.tertiaryContainer,
            shape = MaterialTheme.shapes.medium
        ) {
            Text(
                text = interaction.wrongHint,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onTertiaryContainer,
                modifier = Modifier.padding(12.dp)
            )
        }
    }

    AnimatedVisibility(visible = solved) {
        SuccessBanner(text = interaction.successMessage)
    }
}

@Composable
private fun UnlockDoorContent(
    chapterId: Int,
    interaction: ChapterInteraction.UnlockMountainDoor,
    isAlreadyCompleted: Boolean,
    onCompleted: () -> Unit
) {
    var unlocked by remember(chapterId, isAlreadyCompleted) {
        mutableStateOf(isAlreadyCompleted)
    }
    val keyRotation by animateFloatAsState(
        targetValue = if (unlocked) 90f else 0f,
        animationSpec = spring(stiffness = Spring.StiffnessLow),
        label = "key_turn"
    )

    Text(
        text = interaction.prompt,
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurface
    )

    if (!unlocked) {
        Button(
            onClick = {
                unlocked = true
                onCompleted()
            },
            modifier = Modifier
                .fillMaxWidth()
                .minimumInteractiveComponentSize()
                .testTag("unlock_mountain_door_button"),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.secondary,
                contentColor = MaterialTheme.colorScheme.onSecondary
            )
        ) {
            Icon(
                imageVector = Icons.Rounded.Key,
                contentDescription = null,
                modifier = Modifier.rotate(keyRotation)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text("أدخل المفتاح وأدره ببطء", style = MaterialTheme.typography.labelLarge)
        }
    }

    AnimatedVisibility(visible = unlocked) {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Surface(
                color = MaterialTheme.colorScheme.surface,
                shape = MaterialTheme.shapes.medium,
                border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.secondary)
            ) {
                Text(
                    text = interaction.plaqueText,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp)
                )
            }
            SuccessBanner(text = interaction.successMessage)
        }
    }
}

@Composable
private fun PlantSeedsContent(
    chapterId: Int,
    interaction: ChapterInteraction.PlantForestSeeds,
    isAlreadyCompleted: Boolean,
    onCompleted: () -> Unit
) {
    val planted = remember(chapterId, isAlreadyCompleted) {
        mutableStateListOf<Boolean>().apply {
            repeat(interaction.seeds.size) { add(isAlreadyCompleted) }
        }
    }
    val allPlanted = planted.all { it }

    Text(
        text = interaction.prompt,
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurface
    )

    interaction.seeds.forEachIndexed { index, seedLabel ->
        val isPlanted = planted.getOrElse(index) { false }
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .clip(MaterialTheme.shapes.medium)
                .minimumInteractiveComponentSize()
                .clickable(enabled = !isPlanted) {
                    planted[index] = true
                    if (planted.all { it }) {
                        onCompleted()
                    }
                }
                .testTag("plant_seed_$index"),
            color = if (isPlanted) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface,
            shape = MaterialTheme.shapes.medium,
            border = BorderStroke(
                1.dp,
                if (isPlanted) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
            )
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Icon(
                    imageVector = if (isPlanted) Icons.Rounded.Park else Icons.Rounded.Eco,
                    contentDescription = null,
                    tint = if (isPlanted) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondary
                )
                Text(
                    text = if (isPlanted) "تمت الزراعة: $seedLabel" else "ازرع: $seedLabel",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = if (isPlanted) FontWeight.Bold else FontWeight.Normal,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }

    AnimatedVisibility(visible = allPlanted) {
        SuccessBanner(text = interaction.successMessage)
    }
}

@Composable
private fun SuccessBanner(text: String) {
    Surface(
        color = MaterialTheme.colorScheme.primaryContainer,
        shape = MaterialTheme.shapes.medium,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.45f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Icon(
                imageVector = Icons.Rounded.CheckCircle,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary
            )
            Text(
                text = text,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
        }
    }
}
