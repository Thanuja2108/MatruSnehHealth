package com.mindmatrix.matrusneh.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        KickRecord::class,
        NutritionRecord::class,
        ReminderData::class,
    ],
    version = 1,
    exportSchema = false,
)
abstract class MatruSnehDatabase : RoomDatabase() {
    abstract fun kickRecordDao(): KickRecordDao
    abstract fun nutritionRecordDao(): NutritionRecordDao
    abstract fun reminderDao(): ReminderDao

    companion object {
        @Volatile
        private var instance: MatruSnehDatabase? = null

        fun getInstance(context: Context): MatruSnehDatabase {
            return instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    MatruSnehDatabase::class.java,
                    "matru_sneh_health.db",
                ).build()
                    .also { instance = it }
            }
        }
    }
}
