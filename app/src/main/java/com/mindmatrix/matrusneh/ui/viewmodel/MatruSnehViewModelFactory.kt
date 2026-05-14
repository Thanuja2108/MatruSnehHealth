package com.mindmatrix.matrusneh.ui.viewmodel

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.mindmatrix.matrusneh.MatruSnehApp

class MatruSnehViewModelFactory(
    private val application: Application,
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val container = (application as MatruSnehApp).container
        return when {
            modelClass.isAssignableFrom(SettingsViewModel::class.java) ->
                SettingsViewModel(container.settingsRepository) as T
            modelClass.isAssignableFrom(KickCounterViewModel::class.java) ->
                KickCounterViewModel(container.kickRepository) as T
            modelClass.isAssignableFrom(NutritionViewModel::class.java) ->
                NutritionViewModel(container.nutritionRepository) as T
            modelClass.isAssignableFrom(ReminderViewModel::class.java) ->
                ReminderViewModel(application, container.reminderRepository) as T
            else -> error("Unknown ViewModel class: ${modelClass.name}")
        }
    }
}
