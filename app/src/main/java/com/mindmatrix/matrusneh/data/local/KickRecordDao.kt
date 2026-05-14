package com.mindmatrix.matrusneh.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface KickRecordDao {
    @Insert
    suspend fun insert(record: KickRecord): Long

    @Query("SELECT * FROM kick_records WHERE timestampMillis >= :fromMillis ORDER BY timestampMillis DESC")
    fun observeSince(fromMillis: Long): Flow<List<KickRecord>>

    @Query("SELECT COUNT(*) FROM kick_records WHERE timestampMillis >= :fromMillis")
    fun observeCountSince(fromMillis: Long): Flow<Int>
}
