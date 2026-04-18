package com.joko.financeapp.ui.navigation

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import com.joko.financeapp.di.AppContainer
import com.joko.financeapp.ui.components.BottomNavBar
import com.joko.financeapp.ui.screens.AddEditTransactionScreen
import com.joko.financeapp.ui.screens.AllTransactionsScreen
import com.joko.financeapp.ui.screens.CategoriesScreen
import com.joko.financeapp.ui.screens.HomeScreen
import com.joko.financeapp.ui.screens.SettingsScreen
import com.joko.financeapp.ui.screens.StatisticsScreen

sealed class Screen(val route: String) {
    data object Home : Screen("home")
    data object Statistics : Screen("statistics")
    data object Categories : Screen("categories")
    data object Settings : Screen("settings")
    data object AddTransaction : Screen("add_transaction")
    data object AllTransactions : Screen("all_transactions")
    data object EditTransaction : Screen("edit_transaction/{transactionId}") {
        fun createRoute(transactionId: Long) = "edit_transaction/$transactionId"
    }
}

@Composable
fun NavGraph(
    navController: NavHostController,
    appContainer: AppContainer,
    modifier: Modifier = Modifier
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val bottomBarScreens = listOf(
        Screen.Home,
        Screen.Statistics,
        Screen.Categories,
        Screen.Settings
    )

    val showBottomBar = currentRoute in bottomBarScreens.map { it.route }

    Scaffold(
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        bottomBar = {
            if (showBottomBar) {
                BottomNavBar(
                    screens = bottomBarScreens,
                    currentRoute = currentRoute,
                    onNavigate = { route ->
                        navController.navigate(route) {
                            popUpTo(navController.graph.startDestinationId) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = modifier.padding(paddingValues)
        ) {
            composable(Screen.Home.route) {
                HomeScreen(
                    repository = appContainer.repository,
                    onNavigateToAdd = { navController.navigate(Screen.AddTransaction.route) },
                    onNavigateToEdit = { transactionId ->
                        navController.navigate(Screen.EditTransaction.createRoute(transactionId))
                    },
                    onNavigateToAllTransactions = {
                        navController.navigate(Screen.AllTransactions.route)
                    }
                )
            }
            composable(Screen.Statistics.route) {
                StatisticsScreen(repository = appContainer.repository)
            }
            composable(Screen.Categories.route) {
                CategoriesScreen(repository = appContainer.repository)
            }
            composable(Screen.Settings.route) {
                SettingsScreen(repository = appContainer.repository)
            }
            composable(Screen.AddTransaction.route) {
                AddEditTransactionScreen(
                    repository = appContainer.repository,
                    onNavigateBack = { navController.popBackStack() }
                )
            }
            composable(Screen.AllTransactions.route) {
                AllTransactionsScreen(
                    repository = appContainer.repository,
                    onNavigateBack = { navController.popBackStack() },
                    onNavigateToEdit = { transactionId ->
                        navController.navigate(Screen.EditTransaction.createRoute(transactionId))
                    }
                )
            }
            composable(Screen.EditTransaction.route) { backStackEntry ->
                val transactionId = backStackEntry.arguments?.getString("transactionId")?.toLongOrNull()
                    ?: return@composable
                AddEditTransactionScreen(
                    repository = appContainer.repository,
                    transactionId = transactionId,
                    onNavigateBack = { navController.popBackStack() }
                )
            }
        }
    }
}