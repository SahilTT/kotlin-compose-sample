package com.example.smarttodo.ui.task

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.smarttodo.SmartToDoApplication
import com.example.smarttodo.domain.model.Task
import com.example.smarttodo.domain.usecase.*
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TaskViewModel(
    getTasksUseCase: GetTasksUseCase,
    private val getTaskUseCase: GetTaskUseCase,
    private val addTaskUseCase: AddTaskUseCase,
    private val updateTaskUseCase: UpdateTaskUseCase,
    private val deleteTaskUseCase: DeleteTaskUseCase,
    private val toggleTaskCompletionUseCase: ToggleTaskCompletionUseCase
) : ViewModel() {

    val allTasks: StateFlow<List<Task>> = getTasksUseCase()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun addTask(title: String, description: String, category: String, priority: Int) {
        viewModelScope.launch {
            val newTask = Task(
                title = title,
                description = description,
                category = category,
                priority = priority
            )
            addTaskUseCase(newTask)
        }
    }

    fun updateTask(task: Task) {
        viewModelScope.launch {
            updateTaskUseCase(task)
        }
    }

    fun deleteTask(task: Task) {
        viewModelScope.launch {
            deleteTaskUseCase(task)
        }
    }

    fun toggleTaskCompletion(task: Task) {
        viewModelScope.launch {
            toggleTaskCompletionUseCase(task)
        }
    }

    suspend fun getTask(id: Int): Task? {
        return getTaskUseCase(id)
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as SmartToDoApplication)
                TaskViewModel(
                    getTasksUseCase = application.container.getTasksUseCase,
                    getTaskUseCase = application.container.getTaskUseCase,
                    addTaskUseCase = application.container.addTaskUseCase,
                    updateTaskUseCase = application.container.updateTaskUseCase,
                    deleteTaskUseCase = application.container.deleteTaskUseCase,
                    toggleTaskCompletionUseCase = application.container.toggleTaskCompletionUseCase
                )
            }
        }
    }
}
