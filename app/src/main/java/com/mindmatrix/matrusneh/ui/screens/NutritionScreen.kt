package com.mindmatrix.matrusneh.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mindmatrix.matrusneh.R
import com.mindmatrix.matrusneh.domain.FoodItem
import com.mindmatrix.matrusneh.ui.components.InfoCard
import com.mindmatrix.matrusneh.ui.components.localizedText
import com.mindmatrix.matrusneh.ui.viewmodel.NutritionViewModel

@Composable
fun NutritionScreen(
    viewModel: NutritionViewModel,
    kannadaEnabled: Boolean,
    modifier: Modifier = Modifier,
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val foodItems = FoodItem.entries

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    localizedText(kannadaEnabled, R.string.nutrition, "ಆಹಾರ"),
                    style = MaterialTheme.typography.headlineMedium,
                )
                Text(
                    localizedText(kannadaEnabled, R.string.nutrition_subtitle, "ಇಂದು ತಿಂದ ಆಹಾರ ಗುರುತು ಮಾಡಿ"),
                    style = MaterialTheme.typography.bodyLarge,
                )
            }
        }
        items(foodItems) { food ->
            val checked = food in state.consumedFoods
            Card(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(end = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = androidx.compose.ui.Alignment.CenterVertically,
                ) {
                    Checkbox(
                        checked = checked,
                        onCheckedChange = { viewModel.setConsumed(food, it) },
                    )
                    Text(
                        text = if (kannadaEnabled) food.kannadaLabel else stringResource(food.stringRes),
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.weight(1f),
                    )
                    Icon(
                        imageVector = if (checked) Icons.Rounded.CheckCircle else Icons.Rounded.RadioButtonUnchecked,
                        contentDescription = null,
                        tint = if (checked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline,
                    )
                }
            }
        }
        item {
            InfoCard(
                title = localizedText(kannadaEnabled, R.string.today_care_summary, "ಇಂದಿನ ಆರೈಕೆ ಸಾರಾಂಶ"),
                subtitle = localizedText(kannadaEnabled, R.string.nutrition_subtitle, "ಇಂದು ತಿಂದ ಆಹಾರ ಗುರುತು ಮಾಡಿ"),
                icon = Icons.Rounded.CheckCircle,
            )
        }
    }
}

private val FoodItem.stringRes: Int
    get() = when (this) {
        FoodItem.Ragi -> R.string.food_ragi
        FoodItem.Greens -> R.string.food_greens
        FoodItem.Pulses -> R.string.food_pulses
        FoodItem.Milk -> R.string.food_milk
        FoodItem.Fruits -> R.string.food_fruits
    }

private val FoodItem.kannadaLabel: String
    get() = when (this) {
        FoodItem.Ragi -> "ರಾಗಿ"
        FoodItem.Greens -> "ಸೊಪ್ಪು"
        FoodItem.Pulses -> "ಬೇಳೆ"
        FoodItem.Milk -> "ಹಾಲು"
        FoodItem.Fruits -> "ಹಣ್ಣುಗಳು"
    }
