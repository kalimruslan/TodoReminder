package com.example.todoreminder.notification

interface AlarmScheduler {
    fun scheduleAlarm(taskId: Long, triggerAtMillis: Long, title: String)
    fun cancelAlarm(taskId: Long)
}
