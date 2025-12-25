package com.example.smarttodo.data.repository

import com.example.smarttodo.data.local.TaskDao
import com.example.smarttodo.domain.model.Task
import com.example.smarttodo.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow

class TaskRepositoryImpl(private val taskDao: TaskDao) : TaskRepository {
    override val allTasks: Flow<List<Task>> = taskDao.getTasks()

    override suspend fun getTask(id: Int): Task? {
        return taskDao.getTaskById(id)
    }

    override suspend fun insertTask(task: Task) {
        taskDao.insertTask(task)
    }

    override suspend fun updateTask(task: Task) {
        taskDao.updateTask(task)
    }

    override suspend fun deleteTask(task: Task) {
        taskDao.deleteTask(task)
    }
}
