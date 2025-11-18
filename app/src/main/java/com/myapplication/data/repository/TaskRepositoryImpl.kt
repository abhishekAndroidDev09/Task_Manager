package com.myapplication.data.repository

import androidx.room.Query
import com.myapplication.data.local.TaskDao
import com.myapplication.data.local.TaskEntity
import com.myapplication.domain.model.Task
import com.myapplication.domain.repository.TaskRepository

class TaskRepositoryImpl(
    private val dao: TaskDao
): TaskRepository {

    override suspend fun getTask(): Result<List<Task>> = try {
        val task = dao.getTask().map {
            Task(it.id, it.title, it.description)
        }
        Result.success(task)
    } catch (e: Exception) {
        Result.failure(e)
    }

    override suspend fun addTask(task: Task): Result<Unit> = try {
        dao.insertTask(TaskEntity(task.id, task.title, task.description))
        Result.success(Unit)
    } catch (e: Exception) {
        Result.failure(e)
    }

    override suspend fun updateTask(task: Task): Result<Unit> = try {
        dao.updateTask(TaskEntity(task.id, task.title, task.description))
        Result.success(Unit)
    } catch (e: Exception) {
        Result.failure(e)
    }

    override suspend fun deleteTask(task: Task): Result<Unit> = try {
        dao.deleteTask(TaskEntity(task.id, task.title, task.description))
        Result.success(Unit)
    } catch (e: Exception) {
        Result.failure(e)
    }

}