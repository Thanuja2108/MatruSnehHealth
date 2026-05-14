package com.mindmatrix.matrusneh.data.repository

import com.mindmatrix.matrusneh.data.local.NutritionRecord
import com.mindmatrix.matrusneh.data.local.NutritionRecordDao
import kotlinx.coroutines.flow.Flow

class NutritionRepository(
    private val dao: NutritionRecordDao,
) {
    fun observeForDate(dateKey: String): Flow<List<NutritionRecord>> = dao.observeForDate(dateKey)

    suspend fun setConsumed(dateKey: String, foodName: String, consumed: Boolean) {
        dao.upsert(
            NutritionRecord(
                dateKey = dateKey,
                foodName = foodName,
                consumed = consumed,
                updatedAtMillis = System.currentTimeMillis(),
            ),
        )
    }
}
