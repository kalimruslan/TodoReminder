package com.example.todoreminder.data.local.converter

import androidx.room.TypeConverter
import com.example.todoreminder.domain.model.Priority
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneId

class Converters {

    @TypeConverter
    fun fromLocalDateTime(value: LocalDateTime?): Long? =
        value?.atZone(ZoneId.systemDefault())?.toInstant()?.toEpochMilli()

    @TypeConverter
    fun toLocalDateTime(value: Long?): LocalDateTime? =
        value?.let {
            LocalDateTime.ofInstant(Instant.ofEpochMilli(it), ZoneId.systemDefault())
        }

    @TypeConverter
    fun fromPriority(priority: Priority): Int = priority.level

    @TypeConverter
    fun toPriority(level: Int): Priority =
        Priority.entries.first { it.level == level }
}
