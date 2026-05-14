package com.mindmatrix.matrusneh

import android.content.Context
import com.mindmatrix.matrusneh.data.local.MatruSnehDatabase
import com.mindmatrix.matrusneh.data.repository.KickRepository
import com.mindmatrix.matrusneh.data.repository.NutritionRepository
import com.mindmatrix.matrusneh.data.repository.ReminderRepository
import com.mindmatrix.matrusneh.data.repository.SettingsRepository

class MatruSnehContainer(context: Context) {
    private val database = MatruSnehDatabase.getInstance(context)

    val kickRepository = KickRepository(database.kickRecordDao())
    val nutritionRepository = NutritionRepository(database.nutritionRecordDao())
    val reminderRepository = ReminderRepository(database.reminderDao())
    val settingsRepository = SettingsRepository(context)
}
