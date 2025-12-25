package com.example.smarttodo

import android.app.Application
import android.content.Context
import androidx.room.Room
import com.example.smarttodo.data.local.TaskDatabase
import com.example.smarttodo.data.preference.UserPreferences
import com.example.smarttodo.data.repository.TaskRepository

class SmartToDoApplication : Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}

class AppContainer(private val context: Context) {
    private val database by lazy {
        Room.databaseBuilder(
            context,
            TaskDatabase::class.java,
            "task_database"
        ).build()
    }

    val taskRepository by lazy {
        TaskRepository(database.taskDao())
    }

    val userPreferences by lazy {
        UserPreferences(context)
    }
}

