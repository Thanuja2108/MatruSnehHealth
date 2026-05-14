package com.mindmatrix.matrusneh.data.repository

import com.mindmatrix.matrusneh.data.local.ReminderDao
import com.mindmatrix.matrusneh.data.local.ReminderData
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

class ReminderRepository(
    private val dao: ReminderDao,
) {
    fun observeReminder(): Flow<ReminderData?> = dao.observeReminder()

    suspend fun getReminder(): ReminderData? = dao.getReminder()

    suspend fun saveAppointmentDate(date: LocalDate) {
        dao.upsert(
            ReminderData(
                appointmentDateEpochDay = date.toEpochDay(),
                updatedAtMillis = System.currentTimeMillis(),
            ),
        )
    }
}
