package com.example.data

import androidx.annotation.DrawableRes

sealed interface StorySegment {
    val speechText: String

    data class Narration(val text: String) : StorySegment {
        override val speechText: String get() = text
    }

    data class Dialogue(
        val speaker: String,
        val text: String,
        val speakerRole: SpeakerRole
    ) : StorySegment {
        override val speechText: String get() = "$speaker: $text"
    }

    data class QuotePlaque(
        val text: String
    ) : StorySegment {
        override val speechText: String get() = text
    }
}

enum class SpeakerRole {
    FALFUL,
    MOTHER,
    OWL,
    MONKEY,
    TURTLE,
    WOLF
}

sealed interface ChapterInteraction {
    data class DigOakTree(
        val prompt: String,
        val successMessage: String
    ) : ChapterInteraction

    data class BuildBoat(
        val prompt: String,
        val steps: List<String>,
        val successMessage: String
    ) : ChapterInteraction

    data class WolfRiddle(
        val question: String,
        val options: List<String>,
        val correctIndex: Int,
        val wrongHint: String,
        val successMessage: String
    ) : ChapterInteraction

    data class UnlockMountainDoor(
        val prompt: String,
        val plaqueText: String,
        val successMessage: String
    ) : ChapterInteraction

    data class PlantForestSeeds(
        val prompt: String,
        val seeds: List<String>,
        val successMessage: String
    ) : ChapterInteraction
}

data class StoryChapter(
    val id: Int,
    val numberLabel: String,
    val title: String,
    val summary: String,
    val badgeLabel: String,
    @DrawableRes val illustrationRes: Int,
    val segments: List<StorySegment>,
    val interaction: ChapterInteraction? = null
)

data class StoryCharacter(
    val id: String,
    val name: String,
    val roleLabel: String,
    val description: String,
    val signatureQuote: String,
    val speakerRole: SpeakerRole,
    val emojiBadge: String
)

data class QuizQuestion(
    val id: Int,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)
