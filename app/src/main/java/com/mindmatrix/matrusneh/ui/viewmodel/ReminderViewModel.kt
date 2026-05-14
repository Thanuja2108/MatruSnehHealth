package com.mindmatrix.matrusneh.ui.viewmodel

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mindmatrix.matrusneh.data.repository.ReminderRepository
import com.mindmatrix.matrusneh.notification.ReminderScheduler
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.temporal.ChronoUnit

data class ReminderUiState(
    val appointmentDate: LocalDate? = null,
    val daysRemaining: Long? = null,
)

class ReminderViewModel(
    private val application: Application,
    private val repository: ReminderRepository,
) : ViewModel() {
    val uiState: StateFlow<ReminderUiState> = repository.observeReminder()
        .map { reminder ->
            val date = reminder?.appointmentDateEpochDay?.let(LocalDate::ofEpochDay)
            ReminderUiState(
                appointmentDate = date,
                daysRemaining = date?.let { ChronoUnit.DAYS.between(LocalDate.now(), it) },
            )
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = ReminderUiState(),
        )

    fun saveAppointmentDate(date: LocalDate) {
        viewModelScope.launch {
            repository.saveAppointmentDate(date)
            ReminderScheduler.scheduleDailyReminder(application)
            ReminderScheduler.scheduleAppointmentReminder(application, date)
        }
    }
}
