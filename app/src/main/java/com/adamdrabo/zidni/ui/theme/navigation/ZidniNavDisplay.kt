package com.adamdrabo.zidni.ui.theme.navigation

import androidx.activity.compose.BackHandler
import androidx.compose.animation.ContentTransform
import androidx.compose.animation.core.VisibilityThreshold
import androidx.compose.animation.core.spring
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.adamdrabo.zidni.ui.navigation.BottomBar
import com.adamdrabo.zidni.ui.navigation.TabDampingRatio
import com.adamdrabo.zidni.ui.navigation.TabStiffness
import com.adamdrabo.zidni.ui.navigation.TopLevelTab

@Composable
fun ZidniNavDisplay(modifier: Modifier = Modifier) {
    val homeStack = rememberNavBackStack(HomeRoute)
    val lessonsStack = rememberNavBackStack(LessonsRoute)
    val glossaryStack = rememberNavBackStack(GlossaryRoute)
    var currentTab by rememberSaveable { mutableStateOf(TopLevelTab.HOME) }
    var tabSlideDirection by remember { mutableIntStateOf(0) }

    val currentStack = when (currentTab) {
        TopLevelTab.HOME -> homeStack
        TopLevelTab.LESSONS -> lessonsStack
        TopLevelTab.GLOSSARY -> glossaryStack
    }
    val goBack: () -> Unit = { currentStack.removeLastOrNull() }
    val showBottomBar = currentStack.size == 1 ||
            (currentTab == TopLevelTab.GLOSSARY && currentStack.lastOrNull() is WordDetailRoute)

    val selectTab: (TopLevelTab) -> Unit = { tab ->
        tabSlideDirection = if (tab.ordinal > currentTab.ordinal) 1 else -1
        currentTab = tab
    }

    LaunchedEffect(currentTab) {
        tabSlideDirection = 0
    }

    BackHandler(enabled = currentTab != TopLevelTab.HOME && currentStack.size == 1) {
        selectTab(TopLevelTab.HOME)
    }

    Box(modifier = modifier) {
        NavDisplay(
            backStack = currentStack,
            onBack = goBack,
            modifier = Modifier.fillMaxSize(),
            transitionSpec = { horizontalSlide(fromRight = tabSlideDirection >= 0) },
            popTransitionSpec = { horizontalSlide(fromRight = tabSlideDirection > 0) },
            entryProvider = entryProvider {
                entry<OnboardingRoute> {
                    PlaceholderScreen(
                        title = "Onboarding",
                        actions = listOf(
                            PlaceholderAction("J'ai compris") {
                                homeStack.clear()
                                homeStack.add(HomeRoute)
                            },
                        ),
                    )
                }
                entry<HomeRoute> {
                    PlaceholderScreen(
                        title = "Accueil",
                        actions = listOf(
                            PlaceholderAction("Continuer") { currentStack.add(ReadingRoutes("lesson-1")) },
                            PlaceholderAction("Réglages") { currentStack.add(SettingsRoute) },
                            PlaceholderAction("Onboarding (test)") { currentStack.add(OnboardingRoute) },
                        ),
                    )
                }
                entry<LessonsRoute> {
                    PlaceholderScreen(
                        title = "Leçons",
                        actions = listOf(
                            PlaceholderAction("Ouvrir la leçon 1") { currentStack.add(ReadingRoutes("lesson-1")) },
                        ),
                    )
                }
                entry<ReadingRoutes> { key ->
                    PlaceholderScreen(
                        title = "Lecture : ${key.lessonId}",
                        actions = listOf(
                            PlaceholderAction("Passer au quiz") { currentStack.add(QuizRoute(key.lessonId)) },
                            PlaceholderAction("Voir plus : riba") { currentStack.add(WordDetailRoute("riba")) },
                        ),
                        onBack = goBack,
                    )
                }
                entry<QuizRoute> { key ->
                    PlaceholderScreen(
                        title = "Quiz : ${key.lessonId}",
                        actions = listOf(
                            PlaceholderAction("Relire la leçon") { goBack() },
                        ),
                        onBack = goBack,
                    )
                }
                entry<GlossaryRoute> {
                    PlaceholderScreen(
                        title = "Glossaire",
                        actions = listOf(
                            PlaceholderAction("Ouvrir : riba") { currentStack.add(WordDetailRoute("riba")) },
                        ),
                    )
                }
                entry<WordDetailRoute> { key ->
                    PlaceholderScreen(
                        title = "Fiche du mot : ${key.wordId}",
                        actions = emptyList(),
                        onBack = goBack,
                    )
                }
                entry<SettingsRoute> {
                    PlaceholderScreen(
                        title = "Réglages",
                        actions = listOf(
                            PlaceholderAction("À propos") { currentStack.add(AboutRoute) },
                        ),
                        onBack = goBack,
                    )
                }
                entry<AboutRoute> {
                    PlaceholderScreen(
                        title = "À propos",
                        actions = emptyList(),
                        onBack = goBack,
                    )
                }
            },
        )

        if (showBottomBar) {
            BottomBar(
                selectedTab = currentTab,
                onTabSelected = { tab ->
                    if (tab == currentTab) {
                        while (currentStack.size > 1) {
                            currentStack.removeLastOrNull()
                        }
                    } else {
                        selectTab(tab)
                    }
                },
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .navigationBarsPadding()
                    .padding(start = 24.dp, end = 24.dp, bottom = 24.dp),
            )
        }
    }
}

private fun horizontalSlide(fromRight: Boolean): ContentTransform {
    val slideSpec = spring(
        dampingRatio = TabDampingRatio,
        stiffness = TabStiffness,
        visibilityThreshold = IntOffset.VisibilityThreshold,
    )
    return if (fromRight) {
        slideInHorizontally(slideSpec) { fullWidth -> fullWidth } togetherWith
                slideOutHorizontally(slideSpec) { fullWidth -> -fullWidth }
    } else {
        slideInHorizontally(slideSpec) { fullWidth -> -fullWidth } togetherWith
                slideOutHorizontally(slideSpec) { fullWidth -> fullWidth }
    }
}