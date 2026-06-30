package com.pmschemes.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.navArgument
import com.pmschemes.analytics.AnalyticsManager
import com.pmschemes.domain.content.SchemeCategory
import com.pmschemes.presentation.ui.screens.utility.*

sealed class Screen(val route: String) {
    data object Disclaimer : Screen("disclaimer")
    data object Home : Screen("home")
    data object Category : Screen("category/{cat}") { fun create(cat: String) = "category/$cat" }
    data object Scheme : Screen("scheme/{id}") { fun create(id: String) = "scheme/$id" }
    data object Search : Screen("search")
}

@Composable
fun PMSchemesNavHost(
    navController: NavHostController,
    analyticsManager: AnalyticsManager,
    startDestination: String
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    DisposableEffect(navBackStackEntry?.destination?.route) {
        navBackStackEntry?.destination?.route?.let { analyticsManager.logScreenView(it) }
        onDispose { }
    }
    NavHost(navController, startDestination) {
        composable(Screen.Disclaimer.route) {
            DisclaimerScreen(onAccept = {
                navController.navigate(Screen.Home.route) { popUpTo(Screen.Disclaimer.route) { inclusive = true } }
            })
        }
        composable(Screen.Home.route) {
            PMSchemesHomeScreen(
                onCategory = { navController.navigate(Screen.Category.create(it.name)) },
                onScheme = { navController.navigate(Screen.Scheme.create(it)) },
                onSearch = { navController.navigate(Screen.Search.route) }
            )
        }
        composable(Screen.Category.route, arguments = listOf(navArgument("cat") { type = NavType.StringType })) {
            val cat = it.arguments?.getString("cat") ?: return@composable
            val category = runCatching { SchemeCategory.valueOf(cat) }.getOrNull() ?: return@composable
            CategoryListScreen(
                category = category,
                onScheme = { id -> navController.navigate(Screen.Scheme.create(id)) },
                onBack = { navController.popBackStack() }
            )
        }
        composable(Screen.Scheme.route, arguments = listOf(navArgument("id") { type = NavType.StringType })) {
            val id = it.arguments?.getString("id") ?: return@composable
            SchemeDetailScreen(id, onBack = { navController.popBackStack() })
        }
        composable(Screen.Search.route) {
            SearchScreen(
                onScheme = { id -> navController.navigate(Screen.Scheme.create(id)) },
                onBack = { navController.popBackStack() }
            )
        }
    }
}
