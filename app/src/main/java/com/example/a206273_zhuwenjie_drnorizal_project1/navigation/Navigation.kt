package com.example.a206273_zhuwenjie_drnorizal_project1.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.a206273_zhuwenjie_drnorizal_project1.ui.screens.AddActionScreen
import com.example.a206273_zhuwenjie_drnorizal_project1.ui.screens.DashboardScreen
import com.example.a206273_zhuwenjie_drnorizal_project1.ui.screens.DetailScreen
import com.example.a206273_zhuwenjie_drnorizal_project1.ui.screens.LoginScreen
import com.example.a206273_zhuwenjie_drnorizal_project1.ui.screens.ProfileScreen
import com.example.a206273_zhuwenjie_drnorizal_project1.viewmodel.CarbonViewModel

object Routes {
    const val LOGIN = "login"
    const val DASHBOARD = "dashboard"
    const val ADD_ACTION = "add_action"
    const val DETAIL = "detail/{recordId}"
    const val PROFILE = "profile"

    fun detail(recordId: Int) = "detail/$recordId"
}

@Composable
fun CarbonNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    val viewModel: CarbonViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = Routes.LOGIN,
        modifier = modifier
    ) {
        composable(Routes.LOGIN) {
            LoginScreen(
                viewModel = viewModel,
                onLoginSuccess = {
                    navController.navigate(Routes.DASHBOARD) {
                        popUpTo(Routes.LOGIN) { inclusive = true }
                    }
                }
            )
        }

        composable(Routes.DASHBOARD) {
            DashboardScreen(
                viewModel = viewModel,
                onAddClick = { navController.navigate(Routes.ADD_ACTION) },
                onRecordClick = { recordId ->
                    navController.navigate(Routes.detail(recordId))
                },
                onProfileClick = { navController.navigate(Routes.PROFILE) },
                onLogout = {
                    viewModel.logout()
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }

        composable(Routes.ADD_ACTION) {
            AddActionScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Routes.DETAIL,
            arguments = listOf(navArgument("recordId") { type = NavType.IntType })
        ) { backStackEntry ->
            val recordId = backStackEntry.arguments?.getInt("recordId") ?: -1
            DetailScreen(
                recordId = recordId,
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }

        composable(Routes.PROFILE) {
            ProfileScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() },
                onLogout = {
                    viewModel.logout()
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
    }
}