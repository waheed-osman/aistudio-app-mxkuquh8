package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.storyDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "falful_story_prefs"
)

data class ReadingProgressState(
    val completedChapters: Set<Int> = emptySet(),
    val completedInteractions: Set<Int> = emptySet(),
    val lastReadChapterId: Int = 1,
    val isNightMode: Boolean = false,
    val fontScaleLevel: Int = 1,
    val quizBestScore: Int = 0
) {
    val hasEarnedMedal: Boolean
        get() = completedChapters.size >= 7
}

class ReadingPreferencesRepository(private val context: Context) {

    private object Keys {
        val COMPLETED_CHAPTERS = stringSetPreferencesKey("completed_chapters")
        val COMPLETED_INTERACTIONS = stringSetPreferencesKey("completed_interactions")
        val LAST_READ_CHAPTER = intPreferencesKey("last_read_chapter")
        val NIGHT_MODE = booleanPreferencesKey("night_mode")
        val FONT_SCALE_LEVEL = intPreferencesKey("font_scale_level")
        val QUIZ_BEST_SCORE = intPreferencesKey("quiz_best_score")
    }

    val progressFlow: Flow<ReadingProgressState> = context.storyDataStore.data.map { prefs ->
        val completedChapters = prefs[Keys.COMPLETED_CHAPTERS]
            ?.mapNotNull { it.toIntOrNull() }
            ?.toSet()
            ?: emptySet()

        val completedInteractions = prefs[Keys.COMPLETED_INTERACTIONS]
            ?.mapNotNull { it.toIntOrNull() }
            ?.toSet()
            ?: emptySet()

        ReadingProgressState(
            completedChapters = completedChapters,
            completedInteractions = completedInteractions,
            lastReadChapterId = prefs[Keys.LAST_READ_CHAPTER] ?: 1,
            isNightMode = prefs[Keys.NIGHT_MODE] ?: false,
            fontScaleLevel = (prefs[Keys.FONT_SCALE_LEVEL] ?: 1).coerceIn(0, 2),
            quizBestScore = prefs[Keys.QUIZ_BEST_SCORE] ?: 0
        )
    }

    suspend fun markChapterCompleted(chapterId: Int) {
        context.storyDataStore.edit { prefs ->
            val current = prefs[Keys.COMPLETED_CHAPTERS]?.toMutableSet() ?: mutableSetOf()
            current.add(chapterId.toString())
            prefs[Keys.COMPLETED_CHAPTERS] = current
            prefs[Keys.LAST_READ_CHAPTER] = chapterId
        }
    }

    suspend fun setLastReadChapter(chapterId: Int) {
        context.storyDataStore.edit { prefs ->
            prefs[Keys.LAST_READ_CHAPTER] = chapterId
        }
    }

    suspend fun markInteractionCompleted(chapterId: Int) {
        context.storyDataStore.edit { prefs ->
            val current = prefs[Keys.COMPLETED_INTERACTIONS]?.toMutableSet() ?: mutableSetOf()
            current.add(chapterId.toString())
            prefs[Keys.COMPLETED_INTERACTIONS] = current
        }
    }

    suspend fun setNightMode(enabled: Boolean) {
        context.storyDataStore.edit { prefs ->
            prefs[Keys.NIGHT_MODE] = enabled
        }
    }

    suspend fun setFontScaleLevel(level: Int) {
        context.storyDataStore.edit { prefs ->
            prefs[Keys.FONT_SCALE_LEVEL] = level.coerceIn(0, 2)
        }
    }

    suspend fun updateQuizBestScore(score: Int) {
        context.storyDataStore.edit { prefs ->
            val existing = prefs[Keys.QUIZ_BEST_SCORE] ?: 0
            if (score > existing) {
                prefs[Keys.QUIZ_BEST_SCORE] = score
            }
        }
    }

    suspend fun resetProgress() {
        context.storyDataStore.edit { prefs ->
            prefs.remove(Keys.COMPLETED_CHAPTERS)
            prefs.remove(Keys.COMPLETED_INTERACTIONS)
            prefs[Keys.LAST_READ_CHAPTER] = 1
            prefs[Keys.QUIZ_BEST_SCORE] = 0
        }
    }
}
