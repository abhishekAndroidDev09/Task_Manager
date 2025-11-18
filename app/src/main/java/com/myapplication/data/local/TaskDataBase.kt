package com.myapplication.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [TaskEntity::class], version = 2)
abstract class TaskDataBase  : RoomDatabase(){
    abstract fun taskDao(): TaskDao
}