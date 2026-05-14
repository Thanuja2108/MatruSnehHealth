package com.mindmatrix.matrusneh.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.LocalDining
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mindmatrix.matrusneh.R
import com.mindmatrix.matrusneh.navigation.Route
import com.mindmatrix.matrusneh.ui.components.InfoCard
import com.mindmatrix.matrusneh.ui.components.localizedText
import com.mindmatrix.matrusneh.ui.viewmodel.KickCounterViewModel
import com.mindmatrix.matrusneh.ui.viewmodel.ReminderViewModel
import com.mindmatrix.matrusneh.ui.viewmodel.SettingsViewModel

@Composable
fun HomeScreen(
    settingsViewModel: SettingsViewModel,
    kickCounterViewModel: KickCounterViewModel,
    reminderViewModel: ReminderViewModel,
    onOpenRoute: (Route) -> Unit,
    modifier: Modifier = Modifier,
) {
    val settings by settingsViewModel.settings.collectAsStateWithLifecycle()
    val kickState by kickCounterViewModel.uiState.collectAsStateWithLifecycle()
    val reminderState by reminderViewModel.uiState.collectAsStateWithLifecycle()
    var weekText by remember(settings.pregnancyWeek) { mutableStateOf(settings.pregnancyWeek.toString()) }
    val kannada = settings.kannadaEnabled

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    localizedText(kannada, R.string.hello_mother, "ನಮಸ್ತೆ ಅಮ್ಮ"),
                    style = MaterialTheme.typography.headlineMedium,
                )
                Text(
                    localizedText(kannada, R.string.today_care_summary, "ಇಂದಿನ ಆರೈಕೆ ಸಾರಾಂಶ"),
                    style = MaterialTheme.typography.bodyLarge,
                )
            }
        }
        item {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Text(
                        localizedText(kannada, R.string.pregnancy_week, "ಗರ್ಭಧಾರಣೆಯ ವಾರ"),
                        style = MaterialTheme.typography.titleMedium,
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        OutlinedTextField(
                            value = weekText,
                            onValueChange = { weekText = it.filter(Char::isDigit).take(2) },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            singleLine = true,
                            modifier = Modifier.weight(1f),
                        )
                        Button(
                            onClick = {
                                weekText.toIntOrNull()?.let(settingsViewModel::setPregnancyWeek)
                            },
                        ) {
                            Text(localizedText(kannada, R.string.save_week, "ವಾರ ಉಳಿಸಿ"))
                        }
                    }
                    Text(
                        localizedText(
                            kannadaEnabled = kannada,
                            englishRes = R.string.week_value,
                            settings.pregnancyWeek,
                            kannadaText = "ವಾರ ${settings.pregnancyWeek}",
                        ),
                    )
                }
            }
        }
        item {
            InfoCard(
                title = localizedText(kannada, R.string.kick_counter, "ಮಗು ಚಲನೆ ಎಣಿಕೆ"),
                subtitle = localizedText(
                    kannadaEnabled = kannada,
                    englishRes = R.string.today_kicks,
                    kickState.todayCount,
                    kannadaText = "ಇಂದು: ${kickState.todayCount} ಚಲನೆಗಳು",
                ),
                icon = Icons.Rounded.Favorite,
                onClick = { onOpenRoute(Route.KickCounter) },
            )
        }
        item {
            InfoCard(
                title = localizedText(kannada, R.string.nutrition, "ಆಹಾರ"),
                subtitle = localizedText(kannada, R.string.nutrition_subtitle, "ಇಂದು ತಿಂದ ಆಹಾರ ಗುರುತು ಮಾಡಿ"),
                icon = Icons.Rounded.LocalDining,
                onClick = { onOpenRoute(Route.Nutrition) },
            )
        }
        item {
            val reminderSubtitle = reminderState.daysRemaining?.let {
                if (it >= 0) {
                    localizedText(
                        kannadaEnabled = kannada,
                        englishRes = R.string.days_remaining,
                        it,
                        kannadaText = "$it ದಿನಗಳು ಬಾಕಿ",
                    )
                } else {
                    localizedText(kannada, R.string.appointment_passed, "ದಿನಾಂಕ ಕಳೆದಿದೆ. ಮುಂದಿನ ತಪಾಸಣೆ ಆಯ್ಕೆ ಮಾಡಿ.")
                }
            } ?: localizedText(kannada, R.string.no_date_selected, "ದಿನಾಂಕ ಆಯ್ಕೆ ಮಾಡಿಲ್ಲ")
            InfoCard(
                title = localizedText(kannada, R.string.reminders, "ನೆನಪಿಕೆಗಳು"),
                subtitle = reminderSubtitle,
                icon = Icons.Rounded.Notifications,
                onClick = { onOpenRoute(Route.Reminder) },
            )
        }
        item {
            InfoCard(
                title = localizedText(kannada, R.string.danger_signs, "ಅಪಾಯ ಸೂಚನೆಗಳು"),
                subtitle = localizedText(
                    kannada,
                    R.string.danger_advice,
                    "ಯಾವುದೇ ಲಕ್ಷಣ ಕಂಡರೆ ತಕ್ಷಣ ಆಶಾ ಕಾರ್ಯಕರ್ತೆ, ವೈದ್ಯರು ಅಥವಾ ತುರ್ತು ಸೇವೆಯನ್ನು ಸಂಪರ್ಕಿಸಿ.",
                ),
                icon = Icons.Rounded.Warning,
                onClick = { onOpenRoute(Route.DangerSigns) },
            )
        }
    }
}
