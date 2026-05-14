package com.mindmatrix.matrusneh.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "reminder_data")
data class ReminderData(
    @PrimaryKey val id: Long = 1,
    val appointmentDateEpochDay: Long?,
    val updatedAtMillis: Long,
)
