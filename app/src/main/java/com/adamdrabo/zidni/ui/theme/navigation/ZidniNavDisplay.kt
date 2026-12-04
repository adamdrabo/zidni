package com.adamdrabo.zidni.ui.theme.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay

@Composable
fun ZidniNavDisplay(modifier: Modifier = Modifier) {
    val backStack = rememberNavBackStack(HomeRoute)
    val goBack: () -> Unit = { backStack.removeLastOrNull() }

    NavDisplay(
        backStack = backStack,
        onBack = goBack,
        modifier = modifier,
        entryProvider = entryProvider {
            entry<OnboardingRoute> {
                PlaceholderScreen(
                    title = "Onboarding",
                    actions = listOf(
                        PlaceholderAction("J'ai compris") {
                            backStack.clear()
                            backStack.add(HomeRoute)
                        },
                    ),
                )
            }
            entry<HomeRoute> {
                PlaceholderScreen(
                    title = "Accueil",
                    actions = listOf(
                        PlaceholderAction("Continuer") { backStack.add(ReadingRoutes("lesson-1")) },
                        PlaceholderAction("Leçons") { backStack.add(LessonsRoute) },
                        PlaceholderAction("Glossaire") { backStack.add(GlossaryRoute) },
                        PlaceholderAction("Réglages") { backStack.add(SettingsRoute) },
                        PlaceholderAction("Onboarding (test)") { backStack.add(OnboardingRoute) },
                    ),
                )
            }
            entry<LessonsRoute> {
                PlaceholderScreen(
                    title = "Leçons",
                    actions = listOf(
                        PlaceholderAction("Ouvrir la leçon 1") { backStack.add(ReadingRoutes("lesson-1")) },
                    ),
                    onBack = goBack,
                )
            }
            entry<ReadingRoutes> { key ->
                PlaceholderScreen(
                    title = "Lecture : ${key.lessonId}",
                    actions = listOf(
                        PlaceholderAction("Passer au quiz") { backStack.add(QuizRoute(key.lessonId)) },
                        PlaceholderAction("Voir plus : riba") { backStack.add(WordDetailRoute("riba")) },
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
                        PlaceholderAction("Ouvrir : riba") { backStack.add(WordDetailRoute("riba")) },
                    ),
                    onBack = goBack,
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
                        PlaceholderAction("À propos") { backStack.add(AboutRoute) },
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
}