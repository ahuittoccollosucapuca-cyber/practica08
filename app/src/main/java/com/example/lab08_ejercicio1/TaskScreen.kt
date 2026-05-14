package com.example.lab08_ejercicio1

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun TaskScreen(viewModel: TaskViewModel) {
    val tasks by viewModel.tasks.collectAsState()
    var showDialog by remember { mutableStateOf(false) }
    var taskText by remember { mutableStateOf("") }
    var priority by remember { mutableStateOf(3) } // 1: Alta, 2: Media, 3: Baja

    Scaffold(
        topBar = {
            Text(
                "Bandeja de entrada",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(16.dp)
            )
        },
        floatingActionButton = {
            // El famoso botón rojo de las capturas
            FloatingActionButton(
                onClick = { showDialog = true },
                containerColor = Color(0xFFE44232),
                contentColor = Color.White
            ) {
                Icon(Icons.Default.Add, contentDescription = "Añadir")
            }
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).fillMaxSize()) {
            if (tasks.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Captura ahora, planifica después", color = Color.Gray)
                }
            } else {
                LazyColumn {
                    items(tasks) { task ->
                        TaskItemRow(
                            task = task,
                            onToggle = { viewModel.toggleTask(task) },
                            onDelete = { viewModel.deleteTask(task) }
                        )
                        HorizontalDivider(thickness = 0.5.dp, color = Color.LightGray)
                    }
                }
            }
        }
    }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text("Nueva tarea") },
            text = {
                Column {
                    OutlinedTextField(
                        value = taskText,
                        onValueChange = { taskText = it },
                        label = { Text("¿Qué hay que hacer?") }
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("Prioridad (Característica 7):")
                    Row {
                        IconButton(onClick = { priority = 1 }) { Icon(Icons.Default.Flag, "Alta", tint = Color.Red) }
                        IconButton(onClick = { priority = 2 }) { Icon(Icons.Default.Flag, "Media", tint = Color(0xFFFFA500)) }
                        IconButton(onClick = { priority = 3 }) { Icon(Icons.Default.Flag, "Baja", tint = Color.Blue) }
                    }
                }
            },
            confirmButton = {
                Button(onClick = {
                    if (taskText.isNotBlank()) {
                        viewModel.addTask(taskText, priority)
                        taskText = ""; showDialog = false
                    }
                }) { Text("Guardar") }
            }
        )
    }
}

@Composable
fun TaskItemRow(task: Task, onToggle: () -> Unit, onDelete: () -> Unit) {
    val pColor = when(task.priority) {
        1 -> Color.Red
        2 -> Color(0xFFFFA500)
        else -> Color.Blue
    }

    Row(
        modifier = Modifier.fillMaxWidth().padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onToggle) {
            Icon(
                imageVector = if (task.isCompleted) Icons.Default.CheckCircle else Icons.Default.RadioButtonUnchecked,
                contentDescription = null,
                tint = if (task.isCompleted) Color.Gray else pColor
            )
        }
        Text(
            text = task.description,
            modifier = Modifier.weight(1f),
            style = if (task.isCompleted) {
                androidx.compose.ui.text.TextStyle(textDecoration = TextDecoration.LineThrough, color = Color.Gray)
            } else {
                androidx.compose.ui.text.TextStyle(fontSize = 16.sp)
            }
        )
        IconButton(onClick = onDelete) {
            Icon(Icons.Default.Delete, contentDescription = "Eliminar", tint = Color.LightGray)
        }
    }
}