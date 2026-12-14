package com.shirisha.taskscheduler.data.local
import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query
import androidx.room3.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {

    @Query("SELECT * FROM tasks")
    fun getAllTasks(): Flow<List<TaskData>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(tasks: TaskData)

    @Delete
    suspend fun deleteTask(task: TaskData)

    // UPDATE
    @Update
    suspend fun updateTask(task: TaskData)

}