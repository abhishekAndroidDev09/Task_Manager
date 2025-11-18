package com.myapplication.domain.usecase

import com.myapplication.domain.model.Task
import com.myapplication.domain.repository.TaskRepository

// Each use case wraps a single action from the repository.
// All functions are suspend because repo calls usually hit a database.

class GetTaskUseCase(private val repo: TaskRepository) {
    suspend operator fun invoke() = repo.getTask()
}

class AddTaskUseCase(private val repo: TaskRepository) {
    suspend operator fun invoke(task: Task) = repo.addTask(task)
}

class UpdateTaskUseCase(private val repo: TaskRepository) {
    suspend operator fun invoke(task: Task) = repo.updateTask(task)
}

class DeleteTaskUseCase(private val repo: TaskRepository) {
    suspend operator fun invoke(task: Task) = repo.deleteTask(task)

}