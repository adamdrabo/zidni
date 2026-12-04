package com.adamdrabo.zidni.ui.theme.navigation

import  androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
data object OnboardingRoute: NavKey

@Serializable
data object HomeRoute : NavKey

@Serializable
data object LessonsRoute : NavKey

@Serializable
data class  ReadingRoutes(val lessonId: String) : NavKey

@Serializable
data class QuizRoute(val lessonId: String) : NavKey

@Serializable
data object GlossaryRoute : NavKey

@Serializable
data class WordDetailRoute(val wordId: String) : NavKey

@Serializable
data object SettingsRoute : NavKey

@Serializable
data object AboutRoute : NavKey
