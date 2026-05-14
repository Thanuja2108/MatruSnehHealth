package com.mindmatrix.matrusneh.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mindmatrix.matrusneh.R
import com.mindmatrix.matrusneh.ui.components.localizedText
import com.mindmatrix.matrusneh.ui.viewmodel.KickCounterViewModel

@Composable
fun KickCounterScreen(
    viewModel: KickCounterViewModel,
    kannadaEnabled: Boolean,
    modifier: Modifier = Modifier,
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }
    val debounceMessage = localizedText(
        kannadaEnabled,
        R.string.debounce_message,
        "ಒಮ್ಮೆ ಉಳಿಸಲಾಗಿದೆ. ಮತ್ತೆ ಟ್ಯಾಪ್ ಮಾಡಲು ಸ್ವಲ್ಪ ಕಾಯಿರಿ.",
    )

    LaunchedEffect(state.isDebounced) {
        if (state.isDebounced) {
            snackbarHostState.showSnackbar(debounceMessage)
            viewModel.clearDebounceMessage()
        }
    }

    Box(modifier = modifier.fillMaxSize()) {
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            item {
                Text(
                    localizedText(kannadaEnabled, R.string.kick_counter, "ಮಗು ಚಲನೆ ಎಣಿಕೆ"),
                    style = MaterialTheme.typography.headlineMedium,
                )
            }
            item {
                Button(
                    onClick = viewModel::recordKick,
                    shape = CircleShape,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                ) {
                    Text(
                        text = localizedText(kannadaEnabled, R.string.tap_for_kick, "ಮಗು ಚಲಿಸಿದಾಗ ಟ್ಯಾಪ್ ಮಾಡಿ"),
                        style = MaterialTheme.typography.headlineSmall,
                        textAlign = TextAlign.Center,
                    )
                }
            }
            item {
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Text(
                            localizedText(
                                kannadaEnabled = kannadaEnabled,
                                englishRes = R.string.today_kicks,
                                state.todayCount,
                                kannadaText = "ಇಂದು: ${state.todayCount} ಚಲನೆಗಳು",
                            ),
                        )
                        Text(
                            localizedText(
                                kannadaEnabled = kannadaEnabled,
                                englishRes = R.string.weekly_kicks,
                                state.weeklyCount,
                                kannadaText = "ಈ ವಾರ: ${state.weeklyCount} ಚಲನೆಗಳು",
                            ),
                        )
                        Text(
                            if (state.lastKickLabel.isBlank()) {
                                localizedText(kannadaEnabled, R.string.no_kicks_yet, "ಇನ್ನೂ ಚಲನೆ ಉಳಿಸಿಲ್ಲ")
                            } else {
                                localizedText(
                                    kannadaEnabled = kannadaEnabled,
                                    englishRes = R.string.last_kick,
                                    state.lastKickLabel,
                                    kannadaText = "ಕೊನೆಯದು: ${state.lastKickLabel}",
                                )
                            },
                        )
                    }
                }
            }
            item {
                Text(
                    localizedText(kannadaEnabled, R.string.daily_statistics, "ದೈನಂದಿನ ಅಂಕಿಅಂಶಗಳು"),
                    style = MaterialTheme.typography.titleLarge,
                )
            }
            items(state.dailyStats) { stat ->
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(stringResource(R.string.stat_count, stat.label, stat.count))
                    LinearProgressIndicator(
                        progress = { (stat.count / 20f).coerceIn(0f, 1f) },
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            }
        }
        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier.align(Alignment.BottomCenter),
        )
    }
}
