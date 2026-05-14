package com.mindmatrix.matrusneh.notification

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import com.mindmatrix.matrusneh.R
import com.mindmatrix.matrusneh.worker.CheckupReminderWorker
import java.time.Duration
import java.time.LocalDate
import java.time.LocalTime
import java.time.ZoneId
import java.util.concurrent.TimeUnit

object ReminderScheduler {
    const val CHANNEL_ID = "matru_sneh_checkups"
    private const val DAILY_WORK_NAME = "daily_checkup_reminder"
    private const val APPOINTMENT_WORK_NAME = "appointment_checkup_reminder"

    fun createNotificationChannel(context: Context) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return

        val channel = NotificationChannel(
            CHANNEL_ID,
            context.getString(R.string.notification_channel_name),
            NotificationManager.IMPORTANCE_DEFAULT,
        ).apply {
            description = context.getString(R.string.notification_channel_description)
        }
        context.getSystemService(NotificationManager::class.java).createNotificationChannel(channel)
    }

    fun scheduleDailyReminder(context: Context) {
        val request = PeriodicWorkRequestBuilder<CheckupReminderWorker>(1, TimeUnit.DAYS)
            .setInitialDelay(6, TimeUnit.HOURS)
            .build()
        WorkManager.getInstance(context).enqueueUniquePeriodicWork(
            DAILY_WORK_NAME,
            ExistingPeriodicWorkPolicy.UPDATE,
            request,
        )
    }

    fun scheduleAppointmentReminder(context: Context, appointmentDate: LocalDate) {
        val reminderDateTime = appointmentDate
            .minusDays(1)
            .atTime(LocalTime.of(8, 0))
            .atZone(ZoneId.systemDefault())
        val delay = Duration.between(
            java.time.ZonedDateTime.now(),
            reminderDateTime,
        ).toMillis().coerceAtLeast(TimeUnit.MINUTES.toMillis(1))

        val request = OneTimeWorkRequestBuilder<CheckupReminderWorker>()
            .setInitialDelay(delay, TimeUnit.MILLISECONDS)
            .build()

        WorkManager.getInstance(context).enqueueUniqueWork(
            APPOINTMENT_WORK_NAME,
            ExistingWorkPolicy.REPLACE,
            request,
        )
    }
}
