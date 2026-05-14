package com.mindmatrix.matrusneh.navigation

sealed class Route(val value: String) {
    data object Splash : Route("splash")
    data object Home : Route("home")
    data object KickCounter : Route("kick_counter")
    data object Nutrition : Route("nutrition")
    data object Reminder : Route("reminder")
    data object DangerSigns : Route("danger_signs")
    data object Settings : Route("settings")
}
