package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.EmojiEvents
import androidx.compose.material.icons.outlined.Groups
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.StoryRepository
import com.example.ui.StoryViewModel
import com.example.ui.screens.ChapterReaderScreen
import com.example.ui.screens.FriendsScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.MedalScreen
import com.example.ui.theme.FalfulStoryTheme

private const val ROUTE_HOME = "home"
private const val ROUTE_FRIENDS = "friends"
private const val ROUTE_MEDAL = "medal"
private const val ROUTE_CHAPTER = "chapter/{chapterId}"

private fun chapterRoute(chapterId: Int): String = "chapter/$chapterId"

private data class TopLevelDestination(
    val route: String,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

private val topLevelDestinations = listOf(
    TopLevelDestination(
        route = ROUTE_HOME,
        labelRes = R.string.nav_story,
        selectedIcon = Icons.Rounded.AutoStories,
        unselectedIcon = Icons.Outlined.AutoStories,
        testTag = "nav_story"
    ),
    TopLevelDestination(
        route = ROUTE_FRIENDS,
        labelRes = R.string.nav_friends,
        selectedIcon = Icons.Rounded.Groups,
        unselectedIcon = Icons.Outlined.Groups,
        testTag = "nav_friends"
    ),
    TopLevelDestination(
        route = ROUTE_MEDAL,
        labelRes = R.string.nav_medal,
        selectedIcon = Icons.Rounded.EmojiEvents,
        unselectedIcon = Icons.Outlined.EmojiEvents,
        testTag = "nav_medal"
    )
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: StoryViewModel = viewModel()
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()

            FalfulStoryTheme(nightMode = uiState.progress.isNightMode) {
                FalfulStoryApp(
                    viewModel = viewModel,
                    uiState = uiState
                )
            }
        }
    }
}

@Composable
private fun FalfulStoryApp(
    viewModel: StoryViewModel,
    uiState: com.example.ui.StoryUiState
) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val showTopLevelChrome = currentRoute in topLevelDestinations.map { it.route }

    fun navigateTopLevel(route: String) {
        viewModel.stopSpeaking()
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavRail = maxWidth >= 600.dp

        Scaffold(
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            containerColor = MaterialTheme.colorScheme.background,
            bottomBar = {
                if (showTopLevelChrome && !useNavRail) {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surface
                    ) {
                        topLevelDestinations.forEach { dest ->
                            val selected = currentRoute == dest.route
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navigateTopLevel(dest.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = stringResource(dest.labelRes)
                                    )
                                },
                                label = {
                                    Text(
                                        text = stringResource(dest.labelRes),
                                        style = MaterialTheme.typography.labelMedium
                                    )
                                },
                                modifier = Modifier.testTag(dest.testTag)
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (showTopLevelChrome && useNavRail) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surface,
                        modifier = Modifier.fillMaxHeight()
                    ) {
                        Spacer(modifier = Modifier.weight(1f))
                        topLevelDestinations.forEach { dest ->
                            val selected = currentRoute == dest.route
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateTopLevel(dest.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = stringResource(dest.labelRes)
                                    )
                                },
                                label = {
                                    Text(
                                        text = stringResource(dest.labelRes),
                                        style = MaterialTheme.typography.labelMedium
                                    )
                                },
                                modifier = Modifier.testTag(dest.testTag)
                            )
                        }
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }

                NavHost(
                    navController = navController,
                    startDestination = ROUTE_HOME,
                    modifier = Modifier.weight(1f)
                ) {
                    composable(ROUTE_HOME) {
                        HomeScreen(
                            chapters = uiState.chapters,
                            progress = uiState.progress,
                            onOpenChapter = { chapterId ->
                                viewModel.openChapter(chapterId)
                                navController.navigate(chapterRoute(chapterId))
                            },
                            onToggleNightMode = { viewModel.toggleNightMode() }
                        )
                    }

                    composable(ROUTE_FRIENDS) {
                        FriendsScreen(
                            characters = uiState.characters,
                            ttsState = uiState.ttsState,
                            onSpeakQuote = { quote -> viewModel.speakQuote(quote) }
                        )
                    }

                    composable(ROUTE_MEDAL) {
                        MedalScreen(
                            progress = uiState.progress,
                            questions = uiState.quizQuestions,
                            onQuizScoreSaved = { score -> viewModel.saveQuizScore(score) },
                            onResetProgress = { viewModel.resetAllProgress() },
                            onGoToStory = { navigateTopLevel(ROUTE_HOME) }
                        )
                    }

                    composable(
                        route = ROUTE_CHAPTER,
                        arguments = listOf(navArgument("chapterId") { type = NavType.IntType })
                    ) { entry ->
                        val chapterId = entry.arguments?.getInt("chapterId") ?: 1
                        val chapter = StoryRepository.chapterById(chapterId)
                        ChapterReaderScreen(
                            chapter = chapter,
                            totalChapters = uiState.chapters.size,
                            isChapterCompleted = chapter.id in uiState.progress.completedChapters,
                            isInteractionCompleted = chapter.id in uiState.progress.completedInteractions,
                            isNightMode = uiState.progress.isNightMode,
                            fontScaleLevel = uiState.progress.fontScaleLevel,
                            ttsState = uiState.ttsState,
                            onBack = { navController.popBackStack() },
                            onToggleNightMode = { viewModel.toggleNightMode() },
                            onIncreaseFont = { viewModel.increaseFontSize() },
                            onDecreaseFont = { viewModel.decreaseFontSize() },
                            onSpeakFromSegment = { idx -> viewModel.speakChapter(chapter, idx) },
                            onStopSpeaking = { viewModel.stopSpeaking() },
                            onToggleSpeed = { viewModel.toggleSpeechSpeed() },
                            onCompleteInteraction = { viewModel.markInteractionCompleted(chapter.id) },
                            onMarkCompletedAndNext = {
                                viewModel.markChapterCompleted(chapter.id)
                                if (chapter.id < uiState.chapters.size) {
                                    val nextId = chapter.id + 1
                                    viewModel.openChapter(nextId)
                                    navController.navigate(chapterRoute(nextId)) {
                                        popUpTo(ROUTE_HOME) { inclusive = false }
                                    }
                                }
                            },
                            onGoToPreviousChapter = {
                                if (chapter.id > 1) {
                                    val prevId = chapter.id - 1
                                    viewModel.openChapter(prevId)
                                    navController.navigate(chapterRoute(prevId)) {
                                        popUpTo(ROUTE_HOME) { inclusive = false }
                                    }
                                }
                            },
                            onOpenMedalScreen = {
                                navController.navigate(ROUTE_MEDAL) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}
