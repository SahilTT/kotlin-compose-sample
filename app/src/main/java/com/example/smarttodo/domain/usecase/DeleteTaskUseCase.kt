package com.example.smarttodo.domain.usecase

import com.example.smarttodo.domain.model.Task
import com.example.smarttodo.domain.repository.TaskRepository

class DeleteTaskUseCase(private val repository: TaskRepository) {
    suspend operator fun invoke(task: Task) {
        repository.deleteTask(task)
    }
}
