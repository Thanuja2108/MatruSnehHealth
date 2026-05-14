package com.mindmatrix.matrusneh.worker

import android.Manifest
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.mindmatrix.matrusneh.MainActivity
import com.mindmatrix.matrusneh.MatruSnehApp
import com.mindmatrix.matrusneh.R
import com.mindmatrix.matrusneh.notification.ReminderScheduler
import java.time.LocalDate
import java.time.temporal.ChronoUnit

class CheckupReminderWorker(
    private val context: Context,
    params: WorkerParameters,
) : CoroutineWorker(context, params) {
    override suspend fun doWork(): Result {
        val app = context.applicationContext as MatruSnehApp
        val reminder = app.container.reminderRepository.getReminder() ?: return Result.success()
        val appointmentDate = reminder.appointmentDateEpochDay?.let(LocalDate::ofEpochDay)
            ?: return Result.success()
        val daysLeft = ChronoUnit.DAYS.between(LocalDate.now(), appointmentDate)

        if (daysLeft in 0..3) {
            showNotification(daysLeft)
        }
        return Result.success()
    }

    private fun showNotification(daysLeft: Long) {
        if (
            Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
        ) {
            return
        }

        val pendingIntent = PendingIntent.getActivity(
            context,
            0,
            Intent(context, MainActivity::class.java),
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
        )
        val message = when (daysLeft) {
            0L -> context.getString(R.string.notification_visit_today)
            1L -> context.getString(R.string.notification_visit_tomorrow)
            else -> context.getString(R.string.notification_visit_soon, daysLeft)
        }

        val notification = NotificationCompat.Builder(context, ReminderScheduler.CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle(context.getString(R.string.notification_title))
            .setContentText(message)
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)
            .build()

        NotificationManagerCompat.from(context).notify(NOTIFICATION_ID, notification)
    }

    private companion object {
        const val NOTIFICATION_ID = 91
    }
}
