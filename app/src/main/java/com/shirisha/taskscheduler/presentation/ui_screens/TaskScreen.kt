package com.shirisha.taskscheduler.presentation.ui_screens

import com.shirisha.taskscheduler.data.local.TaskData
import com.shirisha.taskscheduler.presentation.viewmodel.TaskViewModel
import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FabPosition
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlin.text.replaceFirstChar


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskScreen(
    viewModel: TaskViewModel = hiltViewModel()
) {

    val context = LocalContext.current
    val _tasks by viewModel.tasks.collectAsStateWithLifecycle()
    var showDialog by remember { mutableStateOf(false) }
    var taskToEdit by remember { mutableStateOf<TaskData?>(null) }

    Scaffold(

        modifier = Modifier.fillMaxSize(),


        // 1. Top App Bar
        topBar = {
            TopAppBar(
                title = {
                    Text("List of Tasks")
                },
            )

        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    taskToEdit = null
                    showDialog = true
                }
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add item"
                )
            }
        },
        // Optional: Change position (Defaults to FabPosition.End)
        floatingActionButtonPosition = FabPosition.End

    )

    { innerPadding ->

        // 6. Main Content
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            Log.i("size of list", _tasks.size.toString())
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .padding(8.dp)

            ) {
                items(
                    items = _tasks,
                ) { task ->

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp)
                    ) {
                        Row(
                            Modifier.padding(18.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = task.taskName.replaceFirstChar {
                                    it.uppercase()
                                },
                                fontSize = 16.sp,
                                modifier = Modifier.weight(0.6f),
                            )
                            Button(
                                modifier = Modifier.weight(0.2f),
                                onClick = {
                                    viewModel.deleteTask(task)

                                }) {
                                Text("D")
                            }
                            Spacer(modifier = Modifier.weight(0.01f))
                            Button(
                                modifier = Modifier.weight(0.2f),
                                onClick = {
                                    taskToEdit = task
                                    showDialog = true
                                }) {
                                Text("U")
                            }
                        }
                        Spacer(modifier = Modifier.fillMaxWidth())
                    }
                }
            }
        }

        if (showDialog) {
            AddTaskDialog(
                taskToEdit = taskToEdit,
                onDismiss = {
                    showDialog = false
                    taskToEdit = null
                },
                onConfirm = { name, description ->
                    if (taskToEdit == null) {
                        viewModel.addTask(name, description)
                    } else {
                        viewModel.updateTask(
                            taskToEdit!!.copy(
                                taskName = name,
                                description = description
                            )
                        )
                    }
                    taskToEdit = null
                }
            )
        }
    }
}

@Composable
fun AddTaskDialog(
    taskToEdit: TaskData? = null,
    onDismiss: () -> Unit,
    onConfirm: (name: String, description: String) -> Unit
) {
    var taskName by remember { mutableStateOf(taskToEdit?.taskName ?: "") }
    var taskDescription by remember { mutableStateOf(taskToEdit?.description ?: "") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(text = if (taskToEdit == null) "Add New Task" else "Update Task") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = taskName,
                    onValueChange = { taskName = it },
                    label = { Text("Task Name") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = taskDescription,
                    onValueChange = { taskDescription = it },
                    label = { Text("Task Description") },
                    minLines = 3,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (taskName.isNotBlank()) {
                        onConfirm(taskName.trim(), taskDescription.trim())
                        onDismiss()
                    }
                },
                enabled = taskName.isNotBlank() // Prevents saving empty tasks
            ) {
                Text(if (taskToEdit == null) "Add" else "Update")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}
