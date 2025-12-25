package com.example.smarttodo.domain.usecase

import com.example.smarttodo.domain.model.Task
import com.example.smarttodo.domain.repository.TaskRepository

class ToggleTaskCompletionUseCase(private val repository: TaskRepository) {
    suspend operator fun invoke(task: Task) {
        repository.updateTask(task.copy(isCompleted = !task.isCompleted))
    }
}
