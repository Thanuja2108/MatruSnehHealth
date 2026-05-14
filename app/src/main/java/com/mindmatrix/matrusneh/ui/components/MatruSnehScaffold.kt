package com.mindmatrix.matrusneh.ui.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.LocalDining
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.mindmatrix.matrusneh.R
import com.mindmatrix.matrusneh.navigation.Route

private data class BottomItem(
    val route: Route,
    val labelRes: Int,
    val labelKn: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
)

private val bottomItems = listOf(
    BottomItem(Route.Home, R.string.home, "ಮುಖಪುಟ", Icons.Rounded.Home),
    BottomItem(Route.KickCounter, R.string.kick_counter, "ಮಗು ಚಲನೆ", Icons.Rounded.Favorite),
    BottomItem(Route.Nutrition, R.string.nutrition, "ಆಹಾರ", Icons.Rounded.LocalDining),
    BottomItem(Route.Reminder, R.string.reminders, "ನೆನಪಿಕೆ", Icons.Rounded.Notifications),
    BottomItem(Route.DangerSigns, R.string.danger_signs, "ಅಪಾಯ", Icons.Rounded.Warning),
    BottomItem(Route.Settings, R.string.settings, "ಸೆಟ್ಟಿಂಗ್ಸ್", Icons.Rounded.Settings),
)

@Composable
fun MatruSnehScaffold(
    currentRoute: Route,
    kannadaEnabled: Boolean,
    onNavigate: (Route) -> Unit,
    content: @Composable (PaddingValues) -> Unit,
) {
    Scaffold(
        bottomBar = {
            NavigationBar {
                bottomItems.forEach { item ->
                    NavigationBarItem(
                        selected = item.route.value == currentRoute.value,
                        onClick = { onNavigate(item.route) },
                        icon = { Icon(item.icon, contentDescription = null) },
                        label = {
                            Text(
                                localizedText(
                                    kannadaEnabled = kannadaEnabled,
                                    englishRes = item.labelRes,
                                    kannadaText = item.labelKn,
                                ),
                            )
                        },
                    )
                }
            }
        },
        content = content,
    )
}
