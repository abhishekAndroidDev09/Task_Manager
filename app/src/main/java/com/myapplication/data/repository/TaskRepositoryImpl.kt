package com.myapplication.data.repository

import com.myapplication.data.local.TaskDao
import com.myapplication.data.local.TaskEntity
import com.myapplication.domain.model.Task
import com.myapplication.domain.repository.TaskRepository
/**
 * TaskRepositoryImpl
 *
 * This class talks to the TaskDao (Room) and handles all database operations.
 * It also converts between TaskEntity (database model) and Task (app/domain model).
 *
 * All functions return Result<> so the ViewModel can handle success or failure
 * without crashing the app.
 */
class TaskRepositoryImpl(
    private val dao: TaskDao
) : TaskRepository {

    // Get all tasks from the database
    // Room returns TaskEntity, so we convert them into Task before sending them back
    override suspend fun getTask(): Result<List<Task>> = try {
        val tasks = dao.getTask().map { entity ->
            Task(
                id = entity.id,
                title = entity.title,
                description = entity.description
            )
        }
        Result.success(tasks)
    } catch (e: Exception) {
        Result.failure(e)
    }

    // Add a new task
    // Convert Task → TaskEntity before saving to Room
    override suspend fun addTask(task: Task): Result<Unit> = try {
        dao.insertTask(
            TaskEntity(
                id = task.id,
                title = task.title,
                description = task.description
            )
        )
        Result.success(Unit)
    } catch (e: Exception) {
        Result.failure(e)
    }

    // Update an existing task
    override suspend fun updateTask(task: Task): Result<Unit> = try {
        dao.updateTask(
            TaskEntity(
                id = task.id,
                title = task.title,
                description = task.description
            )
        )
        Result.success(Unit)
    } catch (e: Exception) {
        Result.failure(e)
    }

    // Delete a task
    override suspend fun deleteTask(task: Task): Result<Unit> = try {
        dao.deleteTask(
            TaskEntity(
                id = task.id,
                title = task.title,
                description = task.description
            )
        )
        Result.success(Unit)
    } catch (e: Exception) {
        Result.failure(e)
    }
}
