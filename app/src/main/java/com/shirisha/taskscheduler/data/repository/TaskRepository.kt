package com.shirisha.taskscheduler.data.repository

import com.shirisha.taskscheduler.data.local.TaskDao
import com.shirisha.taskscheduler.data.local.TaskData
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow

class TaskRepository @Inject constructor(
    private val dao: TaskDao
) {
    val allTask: Flow<List<TaskData>> = dao.getAllTasks()

    suspend fun insert(task: TaskData) = dao.insertAll(task)

    suspend fun update(task: TaskData) = dao.updateTask(task)

    suspend fun delete(task: TaskData) = dao.deleteTask(task)
}