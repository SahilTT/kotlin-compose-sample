package com.example.smarttodo.domain.usecase

import com.example.smarttodo.domain.model.Task
import com.example.smarttodo.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow

class GetTasksUseCase(private val repository: TaskRepository) {
    operator fun invoke(): Flow<List<Task>> {
        return repository.allTasks
    }
}
