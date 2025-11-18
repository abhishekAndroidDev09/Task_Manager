package com.myapplication.di

import android.content.Context
import androidx.room.Room
import com.myapplication.data.local.TaskDao
import com.myapplication.data.local.TaskDataBase
import com.myapplication.data.repository.TaskRepositoryImpl
import com.myapplication.domain.repository.TaskRepository
import com.myapplication.domain.usecase.AddTaskUseCase
import com.myapplication.domain.usecase.DeleteTaskUseCase
import com.myapplication.domain.usecase.GetTaskUseCase
import com.myapplication.domain.usecase.UpdateTaskUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context) =
        Room.databaseBuilder(context, TaskDataBase::class.java, "task_db").build()

    @Provides
    fun provideNoteDao(db: TaskDataBase) = db.taskDao()

    @Provides
    fun provideRepository(dao: TaskDao): TaskRepository = TaskRepositoryImpl(dao)

    @Provides fun provideGetNotesUseCase(repo: TaskRepository) = GetTaskUseCase(repo)
    @Provides fun provideAddNoteUseCase(repo: TaskRepository) = AddTaskUseCase(repo)
    @Provides fun provideUpdateNoteUseCase(repo: TaskRepository) = UpdateTaskUseCase(repo)
    @Provides fun provideDeleteNoteUseCase(repo: TaskRepository) = DeleteTaskUseCase(repo)
}