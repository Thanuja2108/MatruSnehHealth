package com.mindmatrix.matrusneh

import android.app.Application
import com.mindmatrix.matrusneh.notification.ReminderScheduler

class MatruSnehApp : Application() {
    lateinit var container: MatruSnehContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = MatruSnehContainer(this)
        ReminderScheduler.createNotificationChannel(this)
    }
}
