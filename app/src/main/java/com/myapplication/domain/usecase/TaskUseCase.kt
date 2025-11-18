package com.myapplication.domain.usecase

import androidx.room.Query
import com.myapplication.domain.model.Task
import com.myapplication.domain.repository.TaskRepository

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