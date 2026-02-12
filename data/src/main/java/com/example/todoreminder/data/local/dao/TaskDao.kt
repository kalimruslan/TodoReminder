package com.example.todoreminder.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.todoreminder.data.local.entity.CategoryEntity
import com.example.todoreminder.data.local.entity.TaskCategoryCrossRef
import com.example.todoreminder.data.local.entity.TaskEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTask(task: TaskEntity): Long

    @Update
    suspend fun updateTask(task: TaskEntity)

    @Delete
    suspend fun deleteTask(task: TaskEntity)

    @Query("DELETE FROM tasks WHERE id = :taskId")
    suspend fun deleteTaskById(taskId: Long)

    @Query("SELECT * FROM tasks ORDER BY createdAt DESC")
    fun getAllTasks(): Flow<List<TaskEntity>>

    @Query("SELECT * FROM tasks WHERE id = :taskId")
    fun getTaskFlowById(taskId: Long): Flow<TaskEntity?>

    @Query("""
        SELECT c.* FROM categories c
        INNER JOIN task_category_cross_ref tcr ON c.id = tcr.categoryId
        WHERE tcr.taskId = :taskId
    """)
    suspend fun getCategoriesForTask(taskId: Long): List<CategoryEntity>

    @Query("UPDATE tasks SET isCompleted = :isCompleted WHERE id = :taskId")
    suspend fun setTaskCompleted(taskId: Long, isCompleted: Boolean)

    @Query("SELECT * FROM tasks WHERE isReminderSet = 1 AND isCompleted = 0")
    suspend fun getTasksWithActiveReminders(): List<TaskEntity>

    @Query("SELECT * FROM tasks WHERE id = :taskId")
    suspend fun getTaskById(taskId: Long): TaskEntity?

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertTaskCategoryCrossRef(crossRef: TaskCategoryCrossRef)

    @Query("DELETE FROM task_category_cross_ref WHERE taskId = :taskId")
    suspend fun deleteTaskCategoryCrossRefs(taskId: Long)
}
