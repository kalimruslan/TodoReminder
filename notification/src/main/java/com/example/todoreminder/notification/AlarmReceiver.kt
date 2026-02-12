package com.example.todoreminder.notification

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.example.todoreminder.core.common.util.Constants

class AlarmReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val taskId = intent.getLongExtra(Constants.EXTRA_TASK_ID, -1L)
        val taskTitle = intent.getStringExtra(Constants.EXTRA_TASK_TITLE) ?: "Task Reminder"

        val notificationHelper = NotificationHelper(context)
        notificationHelper.showNotification(
            taskId = taskId,
            title = "Напоминание",
            message = taskTitle
        )
    }
}
