package com.example.lab08_ejercicio1

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tasks")
data class Task(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val description: String,
    val isCompleted: Boolean = false,
    // Prioridad: 1 (Alta/Rojo), 2 (Media/Naranja), 3 (Baja/Azul)
    val priority: Int = 3
)