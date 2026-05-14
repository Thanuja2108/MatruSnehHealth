package com.mindmatrix.matrusneh.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.mindmatrix.matrusneh.R
import com.mindmatrix.matrusneh.domain.DangerSign
import com.mindmatrix.matrusneh.ui.components.InfoCard
import com.mindmatrix.matrusneh.ui.components.localizedText

@Composable
fun DangerSignsScreen(
    kannadaEnabled: Boolean,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.errorContainer)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Icon(Icons.Rounded.Warning, contentDescription = null, tint = MaterialTheme.colorScheme.error)
                Text(
                    text = localizedText(kannadaEnabled, R.string.danger_title, "ಅಪಾಯ ಸೂಚನೆಗಳು"),
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.error,
                )
                Text(
                    text = localizedText(
                        kannadaEnabled,
                        R.string.danger_advice,
                        "ಯಾವುದೇ ಲಕ್ಷಣ ಕಂಡರೆ ತಕ್ಷಣ ಆಶಾ ಕಾರ್ಯಕರ್ತೆ, ವೈದ್ಯರು ಅಥವಾ ತುರ್ತು ಸೇವೆಯನ್ನು ಸಂಪರ್ಕಿಸಿ.",
                    ),
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.Unspecified,
                )
            }
        }
        items(DangerSign.entries) { sign ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = if (kannadaEnabled) sign.kannadaLabel else stringResource(sign.stringRes),
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.padding(18.dp),
                    color = MaterialTheme.colorScheme.error,
                )
            }
        }
        item {
            InfoCard(
                title = localizedText(
                    kannadaEnabled,
                    R.string.danger_advice,
                    "ಯಾವುದೇ ಲಕ್ಷಣ ಕಂಡರೆ ತಕ್ಷಣ ಸಹಾಯ ಪಡೆಯಿರಿ.",
                ),
                subtitle = localizedText(kannadaEnabled, R.string.danger_call_help, "ಲಕ್ಷಣಗಳು ತಾನೇ ಕಡಿಮೆಯಾಗುತ್ತವೆ ಎಂದು ಕಾಯಬೇಡಿ."),
                icon = Icons.Rounded.Call,
            )
        }
    }
}

private val DangerSign.stringRes: Int
    get() = when (this) {
        DangerSign.HighSwelling -> R.string.danger_high_swelling
        DangerSign.Bleeding -> R.string.danger_bleeding
        DangerSign.SevereHeadache -> R.string.danger_headache
        DangerSign.ReducedMovement -> R.string.danger_reduced_movement
    }

private val DangerSign.kannadaLabel: String
    get() = when (this) {
        DangerSign.HighSwelling -> "ಹೆಚ್ಚು ಊತ"
        DangerSign.Bleeding -> "ರಕ್ತಸ್ರಾವ"
        DangerSign.SevereHeadache -> "ತೀವ್ರ ತಲೆನೋವು"
        DangerSign.ReducedMovement -> "ಮಗು ಚಲನೆ ಕಡಿಮೆ"
    }
