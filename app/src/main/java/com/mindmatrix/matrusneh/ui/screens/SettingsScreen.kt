package com.mindmatrix.matrusneh.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mindmatrix.matrusneh.R
import com.mindmatrix.matrusneh.ui.components.localizedText
import com.mindmatrix.matrusneh.ui.viewmodel.SettingsViewModel

@Composable
fun SettingsScreen(
    viewModel: SettingsViewModel,
    modifier: Modifier = Modifier,
) {
    val settings by viewModel.settings.collectAsStateWithLifecycle()

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item {
            Text(
                localizedText(settings.kannadaEnabled, R.string.settings, "ಸೆಟ್ಟಿಂಗ್ಸ್"),
                style = MaterialTheme.typography.headlineMedium,
            )
        }
        item {
            SettingToggle(
                title = localizedText(settings.kannadaEnabled, R.string.dark_mode, "ಡಾರ್ಕ್ ಮೋಡ್"),
                checked = settings.darkMode,
                onCheckedChange = viewModel::setDarkMode,
            )
        }
        item {
            SettingToggle(
                title = localizedText(settings.kannadaEnabled, R.string.kannada_placeholder, "ಕನ್ನಡ ಭಾಷೆ"),
                checked = settings.kannadaEnabled,
                onCheckedChange = viewModel::setKannadaEnabled,
            )
        }
        item {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                    Text(
                        localizedText(settings.kannadaEnabled, R.string.about_app, "ಆಪ್ ಬಗ್ಗೆ"),
                        style = MaterialTheme.typography.titleLarge,
                    )
                    Text(
                        localizedText(
                            settings.kannadaEnabled,
                            R.string.about_text,
                            "ಮಗು ಚಲನೆ, ಆಹಾರ, ನೆನಪಿಕೆಗಳು ಮತ್ತು ಅಪಾಯ ಸೂಚನೆಗಳಿಗೆ ಆಫ್‌ಲೈನ್ ತಾಯಿ ಆರೋಗ್ಯ ಸಹಾಯಕ.",
                        ),
                        style = MaterialTheme.typography.bodyLarge,
                    )
                }
            }
        }
    }
}

@Composable
private fun SettingToggle(
    title: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            Switch(checked = checked, onCheckedChange = onCheckedChange)
        }
    }
}
