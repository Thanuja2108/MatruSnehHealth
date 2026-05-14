package com.mindmatrix.matrusneh.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ReminderDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(data: ReminderData)

    @Query("SELECT * FROM reminder_data WHERE id = 1")
    fun observeReminder(): Flow<ReminderData?>

    @Query("SELECT * FROM reminder_data WHERE id = 1")
    suspend fun getReminder(): ReminderData?
}
