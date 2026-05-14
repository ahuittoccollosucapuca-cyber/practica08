package com.example.lab08_ejercicio1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.room.Room

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = Room.databaseBuilder(
            applicationContext,
            TaskDatabase::class.java, "todoist_db"
        ).build()

        val viewModel = TaskViewModel(db.taskDao())

        setContent {
            TaskScreen(viewModel)
        }
    }
}