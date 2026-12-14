package com.shirisha.taskscheduler.data.repository

//
//class TaskRepository() {
//    private val taskList = mutableListOf(
//        TaskData(1, "Learn Kotlin",""),
//        TaskData(4, "Learn Kotlin_flow",""),
//        TaskData(5, "Learn coroutines",""),
//
//    )
////toList() creates a new list snapshot.
////
////If you return the original mutable list, ViewModel and Repository can refer to the same list object. StateFlow may not emit a new value when you assign that same mutated list again.
////
////toList() helps ensure that ViewModel receives a new list after deletion.
//    fun getTasks(): List<TaskData> {
//        return taskList.toList()
//    }
//    fun deleteTask(id: Int) {
//        taskList.removeAll { it.taskId == id }
//    }
//}