package com.shirisha.taskscheduler.data.local


import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "tasks")
data class TaskData(
    @PrimaryKey(autoGenerate = true)
    val taskId: Int = 0,
    val taskName: String,
    val description: String
)
