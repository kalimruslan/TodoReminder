package com.example.todoreminder.notification

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.example.todoreminder.domain.repository.TaskRepository
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.time.ZoneId
import javax.inject.Inject

@AndroidEntryPoint
class BootReceiver : BroadcastReceiver() {

    @Inject lateinit var taskRepository: TaskRepository
    @Inject lateinit var alarmScheduler: AlarmScheduler

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_BOOT_COMPLETED) {
            val pendingResult = goAsync()
            CoroutineScope(Dispatchers.IO).launch {
                try {
                    val tasks = taskRepository.getTasksWithActiveReminders()
                    val now = System.currentTimeMillis()
                    tasks.forEach { task ->
                        task.reminderDateTime?.let { reminderDt ->
                            val millis = reminderDt
                                .atZone(ZoneId.systemDefault())
                                .toInstant().toEpochMilli()
                            if (millis > now) {
                                alarmScheduler.scheduleAlarm(task.id, millis, task.title)
                            }
                        }
                    }
                } finally {
                    pendingResult.finish()
                }
            }
        }
    }
}
