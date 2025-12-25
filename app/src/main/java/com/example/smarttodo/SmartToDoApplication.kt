package com.example.smarttodo

import android.app.Application
import android.content.Context
import androidx.room.Room

import com.example.smarttodo.data.repository.TaskRepositoryImpl
import com.example.smarttodo.domain.repository.TaskRepository
import com.example.smarttodo.domain.usecase.*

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

    val taskRepository: TaskRepository by lazy {
        TaskRepositoryImpl(database.taskDao())
    }

    val getTasksUseCase by lazy { GetTasksUseCase(taskRepository) }
    val getTaskUseCase by lazy { GetTaskUseCase(taskRepository) }
    val addTaskUseCase by lazy { AddTaskUseCase(taskRepository) }
    val updateTaskUseCase by lazy { UpdateTaskUseCase(taskRepository) }
    val deleteTaskUseCase by lazy { DeleteTaskUseCase(taskRepository) }
    val toggleTaskCompletionUseCase by lazy { ToggleTaskCompletionUseCase(taskRepository) }

    val userPreferences by lazy {
        UserPreferences(context)
    }
}

