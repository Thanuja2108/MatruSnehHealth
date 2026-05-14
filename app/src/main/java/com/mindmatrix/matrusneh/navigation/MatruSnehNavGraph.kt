package com.mindmatrix.matrusneh.navigation

import android.app.Application
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.mindmatrix.matrusneh.ui.components.MatruSnehScaffold
import com.mindmatrix.matrusneh.ui.screens.DangerSignsScreen
import com.mindmatrix.matrusneh.ui.screens.HomeScreen
import com.mindmatrix.matrusneh.ui.screens.KickCounterScreen
import com.mindmatrix.matrusneh.ui.screens.NutritionScreen
import com.mindmatrix.matrusneh.ui.screens.ReminderScreen
import com.mindmatrix.matrusneh.ui.screens.SettingsScreen
import com.mindmatrix.matrusneh.ui.screens.SplashScreen
import com.mindmatrix.matrusneh.ui.viewmodel.KickCounterViewModel
import com.mindmatrix.matrusneh.ui.viewmodel.MatruSnehViewModelFactory
import com.mindmatrix.matrusneh.ui.viewmodel.NutritionViewModel
import com.mindmatrix.matrusneh.ui.viewmodel.ReminderViewModel
import com.mindmatrix.matrusneh.ui.viewmodel.SettingsViewModel

@Composable
fun MatruSnehNavGraph(
    navController: NavHostController,
    application: Application,
) {
    val factory = MatruSnehViewModelFactory(application)
    val settingsViewModel: SettingsViewModel = viewModel(factory = factory)
    val kickCounterViewModel: KickCounterViewModel = viewModel(factory = factory)
    val nutritionViewModel: NutritionViewModel = viewModel(factory = factory)
    val reminderViewModel: ReminderViewModel = viewModel(factory = factory)
    val settings by settingsViewModel.settings.collectAsStateWithLifecycle()

    NavHost(
        navController = navController,
        startDestination = Route.Splash.value,
    ) {
        composable(Route.Splash.value) {
            SplashScreen(
                onTimeout = {
                    navController.navigate(Route.Home.value) {
                        popUpTo(Route.Splash.value) { inclusive = true }
                    }
                },
            )
        }
        composable(Route.Home.value) {
            MatruSnehScaffoldContent(navController, Route.Home, settings.kannadaEnabled) { modifier ->
                HomeScreen(
                    settingsViewModel = settingsViewModel,
                    kickCounterViewModel = kickCounterViewModel,
                    reminderViewModel = reminderViewModel,
                    onOpenRoute = { navController.navigate(it.value) },
                    modifier = modifier,
                )
            }
        }
        composable(Route.KickCounter.value) {
            MatruSnehScaffoldContent(navController, Route.KickCounter, settings.kannadaEnabled) { modifier ->
                KickCounterScreen(
                    viewModel = kickCounterViewModel,
                    kannadaEnabled = settings.kannadaEnabled,
                    modifier = modifier,
                )
            }
        }
        composable(Route.Nutrition.value) {
            MatruSnehScaffoldContent(navController, Route.Nutrition, settings.kannadaEnabled) { modifier ->
                NutritionScreen(
                    viewModel = nutritionViewModel,
                    kannadaEnabled = settings.kannadaEnabled,
                    modifier = modifier,
                )
            }
        }
        composable(Route.Reminder.value) {
            MatruSnehScaffoldContent(navController, Route.Reminder, settings.kannadaEnabled) { modifier ->
                ReminderScreen(
                    viewModel = reminderViewModel,
                    kannadaEnabled = settings.kannadaEnabled,
                    modifier = modifier,
                )
            }
        }
        composable(Route.DangerSigns.value) {
            MatruSnehScaffoldContent(navController, Route.DangerSigns, settings.kannadaEnabled) { modifier ->
                DangerSignsScreen(kannadaEnabled = settings.kannadaEnabled, modifier = modifier)
            }
        }
        composable(Route.Settings.value) {
            MatruSnehScaffoldContent(navController, Route.Settings, settings.kannadaEnabled) { modifier ->
                SettingsScreen(viewModel = settingsViewModel, modifier = modifier)
            }
        }
    }
}

@Composable
private fun MatruSnehScaffoldContent(
    navController: NavHostController,
    route: Route,
    kannadaEnabled: Boolean,
    content: @Composable (Modifier) -> Unit,
) {
    MatruSnehScaffold(
        currentRoute = route,
        kannadaEnabled = kannadaEnabled,
        onNavigate = { target ->
            if (target.value != route.value) {
                navController.navigate(target.value) {
                    launchSingleTop = true
                    popUpTo(Route.Home.value)
                }
            }
        },
    ) { innerPadding ->
        content(Modifier.padding(innerPadding))
    }
}
