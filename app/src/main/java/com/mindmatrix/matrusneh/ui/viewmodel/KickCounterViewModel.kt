package com.mindmatrix.matrusneh.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mindmatrix.matrusneh.data.local.KickRecord
import com.mindmatrix.matrusneh.data.repository.KickRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale

data class KickCounterUiState(
    val todayCount: Int = 0,
    val weeklyCount: Int = 0,
    val lastKickLabel: String = "",
    val dailyStats: List<KickStat> = emptyList(),
    val isDebounced: Boolean = false,
)

data class KickStat(
    val label: String,
    val count: Int,
)

class KickCounterViewModel(
    private val repository: KickRepository,
) : ViewModel() {
    private val debounced = MutableStateFlow(false)
    private var lastTapMillis = 0L

    val uiState: StateFlow<KickCounterUiState> = combine(
        repository.observeTodayCount(),
        repository.observeLastSevenDays(),
        debounced,
    ) { todayCount, weekRecords, isDebounced ->
        KickCounterUiState(
            todayCount = todayCount,
            weeklyCount = weekRecords.size,
            lastKickLabel = weekRecords.firstOrNull()?.toTimeLabel().orEmpty(),
            dailyStats = weekRecords.toDailyStats(),
            isDebounced = isDebounced,
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = KickCounterUiState(),
    )

    fun recordKick() {
        val now = System.currentTimeMillis()
        if (now - lastTapMillis < DEBOUNCE_WINDOW_MILLIS) {
            debounced.value = true
            return
        }
        lastTapMillis = now
        debounced.value = false
        viewModelScope.launch {
            repository.recordKick(now)
        }
    }

    fun clearDebounceMessage() {
        debounced.value = false
    }

    private fun KickRecord.toTimeLabel(): String {
        val formatter = DateTimeFormatter.ofPattern("dd MMM, h:mm a", Locale.ENGLISH)
        return Instant.ofEpochMilli(timestampMillis)
            .atZone(ZoneId.systemDefault())
            .toLocalDateTime()
            .format(formatter)
    }

    private fun List<KickRecord>.toDailyStats(): List<KickStat> {
        val formatter = DateTimeFormatter.ofPattern("EEE, dd MMM", Locale.ENGLISH)
        return (0L..6L).map { offset ->
            val day = LocalDate.now().minusDays(6 - offset)
            val count = count { record ->
                Instant.ofEpochMilli(record.timestampMillis)
                    .atZone(ZoneId.systemDefault())
                    .toLocalDate() == day
            }
            KickStat(label = day.format(formatter), count = count)
        }
    }

    private companion object {
        const val DEBOUNCE_WINDOW_MILLIS = 1_500L
    }
}
