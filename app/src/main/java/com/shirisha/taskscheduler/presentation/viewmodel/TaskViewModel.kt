
package com.shirisha.taskscheduler.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shirisha.taskscheduler.data.local.TaskData
import com.shirisha.taskscheduler.data.repository.TaskRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@HiltViewModel
class TaskViewModel @Inject constructor(
    private val repository: TaskRepository
) : ViewModel() {

    /**
     * Stream of all tasks exposed to the UI, converted from Flow to StateFlow
     * with a 5-second timeout for upstream sharing when subscribers disappear.
     */
    val tasks: StateFlow<List<TaskData>> = repository.allTask
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    /**
     * Adds a new task after validating that the task name is not blank.
     */
    fun addTask(taskName: String, description: String) {
        if (taskName.isBlank()) return

        viewModelScope.launch {
            repository.insert(
                TaskData(
                    taskName = taskName.trim(),
                    description = description.trim()
                )
            )
        }
    }

    /**
     * Updates an existing task.
     */
    fun updateTask(task: TaskData) {
        viewModelScope.launch {
            repository.update(task)
        }
    }

    /**
     * Deletes a task.
     */
    fun deleteTask(task: TaskData) {
        viewModelScope.launch {
            repository.delete(task)
        }
    }
}
