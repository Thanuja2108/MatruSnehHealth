package com.mindmatrix.matrusneh.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mindmatrix.matrusneh.data.repository.NutritionRepository
import com.mindmatrix.matrusneh.domain.FoodItem
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter

data class NutritionUiState(
    val consumedFoods: Set<FoodItem> = emptySet(),
)

class NutritionViewModel(
    private val repository: NutritionRepository,
) : ViewModel() {
    private val dateKey = LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE)

    val uiState: StateFlow<NutritionUiState> = repository.observeForDate(dateKey)
        .map { records ->
            NutritionUiState(
                consumedFoods = records
                    .filter { it.consumed }
                    .mapNotNull { runCatching { FoodItem.valueOf(it.foodName) }.getOrNull() }
                    .toSet(),
            )
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = NutritionUiState(),
        )

    fun setConsumed(foodItem: FoodItem, consumed: Boolean) {
        viewModelScope.launch {
            repository.setConsumed(dateKey, foodItem.name, consumed)
        }
    }
}
