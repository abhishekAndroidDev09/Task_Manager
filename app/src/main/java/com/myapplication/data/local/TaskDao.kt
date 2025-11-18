package com.myapplication.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.myapplication.domain.model.Task

@Dao
interface TaskDao {

    @Query("SELECT * FROM task ORDER BY id DESC")
    suspend fun getTask(): List<TaskEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTask(note: TaskEntity)

    @Update
    suspend fun updateTask(note: TaskEntity)

    @Delete
    suspend fun deleteTask(note: TaskEntity)

}