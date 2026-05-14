package com.mindmatrix.matrusneh.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.mindmatrix.matrusneh.data.repository.AppSettings
import com.mindmatrix.matrusneh.data.repository.SettingsRepository
import kotlinx.coroutines.flow.StateFlow

class SettingsViewModel(
    private val repository: SettingsRepository,
) : ViewModel() {
    val settings: StateFlow<AppSettings> = repository.observeSettings()

    fun setDarkMode(enabled: Boolean) {
        repository.setDarkMode(enabled)
    }

    fun setKannadaEnabled(enabled: Boolean) {
        repository.setKannadaEnabled(enabled)
    }

    fun setPregnancyWeek(week: Int) {
        repository.setPregnancyWeek(week)
    }
}
