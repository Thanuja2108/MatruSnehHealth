package com.mindmatrix.matrusneh.data.local

import androidx.room.Entity

@Entity(tableName = "nutrition_records", primaryKeys = ["dateKey", "foodName"])
data class NutritionRecord(
    val dateKey: String,
    val foodName: String,
    val consumed: Boolean,
    val updatedAtMillis: Long,
)
