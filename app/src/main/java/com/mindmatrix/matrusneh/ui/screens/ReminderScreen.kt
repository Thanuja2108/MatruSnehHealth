package com.mindmatrix.matrusneh.ui.screens

import android.app.DatePickerDialog
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mindmatrix.matrusneh.R
import com.mindmatrix.matrusneh.ui.components.InfoCard
import com.mindmatrix.matrusneh.ui.components.localizedText
import com.mindmatrix.matrusneh.ui.viewmodel.ReminderViewModel
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

@Composable
fun ReminderScreen(
    viewModel: ReminderViewModel,
    kannadaEnabled: Boolean,
    modifier: Modifier = Modifier,
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val selectedDate = state.appointmentDate ?: LocalDate.now().plusDays(7)
    val formatter = DateTimeFormatter.ofPattern("dd MMM yyyy", Locale.ENGLISH)

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item {
            Text(
                localizedText(kannadaEnabled, R.string.reminders, "ನೆನಪಿಕೆಗಳು"),
                style = MaterialTheme.typography.headlineMedium,
            )
        }
        item {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                ) {
                    Text(
                        text = localizedText(kannadaEnabled, R.string.next_appointment, "ಮುಂದಿನ ತಪಾಸಣೆ"),
                        style = MaterialTheme.typography.titleLarge,
                    )
                    Text(
                        text = state.appointmentDate?.format(formatter)
                            ?: localizedText(kannadaEnabled, R.string.no_date_selected, "ದಿನಾಂಕ ಆಯ್ಕೆ ಮಾಡಿಲ್ಲ"),
                        style = MaterialTheme.typography.headlineSmall,
                    )
                    Text(
                        text = when (val days = state.daysRemaining) {
                            null -> localizedText(kannadaEnabled, R.string.reminder_help, "ದಿನಾಂಕ ಉಳಿಸಿದ ನಂತರ ನೆನಪಿಕೆ ಆಫ್‌ಲೈನ್‌ನಲ್ಲೂ ಕೆಲಸ ಮಾಡುತ್ತದೆ.")
                            0L -> localizedText(kannadaEnabled, R.string.appointment_today, "ತಪಾಸಣೆ ಇಂದು ಇದೆ")
                            in Long.MIN_VALUE..-1L -> localizedText(kannadaEnabled, R.string.appointment_passed, "ದಿನಾಂಕ ಕಳೆದಿದೆ. ಮುಂದಿನ ತಪಾಸಣೆ ಆಯ್ಕೆ ಮಾಡಿ.")
                            else -> localizedText(
                                kannadaEnabled = kannadaEnabled,
                                englishRes = R.string.days_remaining,
                                days,
                                kannadaText = "$days ದಿನಗಳು ಬಾಕಿ",
                            )
                        },
                    )
                    Button(
                        onClick = {
                            DatePickerDialog(
                                context,
                                { _, year, month, day ->
                                    viewModel.saveAppointmentDate(LocalDate.of(year, month + 1, day))
                                },
                                selectedDate.year,
                                selectedDate.monthValue - 1,
                                selectedDate.dayOfMonth,
                            ).show()
                        },
                    ) {
                        Text(localizedText(kannadaEnabled, R.string.choose_date, "ದಿನಾಂಕ ಆಯ್ಕೆ ಮಾಡಿ"))
                    }
                }
            }
        }
        item {
            InfoCard(
                title = localizedText(kannadaEnabled, R.string.notification_channel_name, "ತಪಾಸಣೆ ನೆನಪಿಕೆಗಳು"),
                subtitle = localizedText(kannadaEnabled, R.string.reminder_help, "ದಿನಾಂಕ ಉಳಿಸಿದ ನಂತರ ನೆನಪಿಕೆ ಆಫ್‌ಲೈನ್‌ನಲ್ಲೂ ಕೆಲಸ ಮಾಡುತ್ತದೆ."),
                icon = Icons.Rounded.CalendarMonth,
            )
        }
    }
}
