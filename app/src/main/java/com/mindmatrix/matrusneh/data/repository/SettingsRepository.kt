package com.mindmatrix.matrusneh.data.repository

import android.content.Context
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class AppSettings(
    val darkMode: Boolean = false,
    val kannadaEnabled: Boolean = false,
    val pregnancyWeek: Int = 28,
)

class SettingsRepository(context: Context) {
    private val prefs = context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    private val settings = MutableStateFlow(readSettings())

    fun observeSettings(): StateFlow<AppSettings> = settings.asStateFlow()

    fun setDarkMode(enabled: Boolean) {
        prefs.edit().putBoolean(KEY_DARK_MODE, enabled).apply()
        settings.value = readSettings()
    }

    fun setKannadaEnabled(enabled: Boolean) {
        prefs.edit().putBoolean(KEY_KANNADA, enabled).apply()
        settings.value = readSettings()
    }

    fun setPregnancyWeek(week: Int) {
        prefs.edit().putInt(KEY_PREGNANCY_WEEK, week.coerceIn(1, 42)).apply()
        settings.value = readSettings()
    }

    private fun readSettings(): AppSettings {
        return AppSettings(
            darkMode = prefs.getBoolean(KEY_DARK_MODE, false),
            kannadaEnabled = prefs.getBoolean(KEY_KANNADA, false),
            pregnancyWeek = prefs.getInt(KEY_PREGNANCY_WEEK, 28).coerceIn(1, 42),
        )
    }

    private companion object {
        const val PREFS_NAME = "matru_sneh_settings"
        const val KEY_DARK_MODE = "dark_mode"
        const val KEY_KANNADA = "kannada_enabled"
        const val KEY_PREGNANCY_WEEK = "pregnancy_week"
    }
}
