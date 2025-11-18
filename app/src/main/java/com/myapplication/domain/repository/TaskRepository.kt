package com.myapplication.domain.repository

import androidx.room.Query
import com.myapplication.domain.model.Task

interface TaskRepository {
    suspend fun getTask(): Result<List<Task>>
    suspend fun addTask(task: Task): Result<Unit>
    suspend fun updateTask(task: Task): Result<Unit>
    suspend fun deleteTask(task: Task): Result<Unit>
}