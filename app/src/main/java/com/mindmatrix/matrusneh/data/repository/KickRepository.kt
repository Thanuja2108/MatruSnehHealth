package com.mindmatrix.matrusneh.data.repository

import com.mindmatrix.matrusneh.data.local.KickRecord
import com.mindmatrix.matrusneh.data.local.KickRecordDao
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate
import java.time.ZoneId

class KickRepository(
    private val dao: KickRecordDao,
) {
    fun observeLastSevenDays(): Flow<List<KickRecord>> {
        val startMillis = LocalDate.now()
            .minusDays(6)
            .atStartOfDay(ZoneId.systemDefault())
            .toInstant()
            .toEpochMilli()
        return dao.observeSince(startMillis)
    }

    fun observeTodayCount(): Flow<Int> {
        val startMillis = LocalDate.now()
            .atStartOfDay(ZoneId.systemDefault())
            .toInstant()
            .toEpochMilli()
        return dao.observeCountSince(startMillis)
    }

    suspend fun recordKick(timestampMillis: Long = System.currentTimeMillis()) {
        dao.insert(KickRecord(timestampMillis = timestampMillis))
    }
}
