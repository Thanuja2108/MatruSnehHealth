package com.mindmatrix.matrusneh.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface NutritionRecordDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(record: NutritionRecord)

    @Query("SELECT * FROM nutrition_records WHERE dateKey = :dateKey")
    fun observeForDate(dateKey: String): Flow<List<NutritionRecord>>
}
