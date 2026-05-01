package com.hadiyarajesh.composetemplate.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.hadiyarajesh.composetemplate.ui.components.reverseSlideIntoContainerAnimation
import com.hadiyarajesh.composetemplate.ui.components.reverseSlideOutOfContainerAnimation
import com.hadiyarajesh.composetemplate.ui.components.slideIntoContainerAnimation
import com.hadiyarajesh.composetemplate.ui.components.slideOutOfContainerAnimation
import com.hadiyarajesh.composetemplate.ui.tracker.TrackerHistoryScreenRoute
import com.hadiyarajesh.composetemplate.ui.tracker.TrackerInputScreenRoute

@Composable
fun AppNavigation(
    modifier: Modifier = Modifier,
    navController: NavHostController
) {
    NavHost(
        modifier = modifier,
        navController = navController,
        startDestination = NavDestination.Input
    ) {
        composable<NavDestination.Input>(
            enterTransition = { slideIntoContainerAnimation() },
            exitTransition = { slideOutOfContainerAnimation() }
        ) {
            TrackerInputScreenRoute(navController = navController)
        }

        composable<NavDestination.History>(
            enterTransition = { reverseSlideIntoContainerAnimation() },
            exitTransition = { reverseSlideOutOfContainerAnimation() }
        ) {
            TrackerHistoryScreenRoute(navController = navController)
        }
    }
}
