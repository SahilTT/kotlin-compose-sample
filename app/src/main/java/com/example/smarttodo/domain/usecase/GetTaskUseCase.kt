package com.example.smarttodo.domain.usecase

import com.example.smarttodo.domain.model.Task
import com.example.smarttodo.domain.repository.TaskRepository

class GetTaskUseCase(private val repository: TaskRepository) {
    suspend operator fun invoke(id: Int): Task? {
        return repository.getTask(id)
    }
}
