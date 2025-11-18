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

/**
 * AppModule
 *
 * This Hilt module provides all the core dependencies for the app:
 * - Room database
 * - DAO
 * - Repository
 * - All use cases
 *
 * Everything here is created only once (Singleton scope),
 * so the whole app shares the same instances.
 */

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    /**
     * Builds the Room database.
     * This runs only once and gives us a single shared database instance.
     */
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context) =
        Room.databaseBuilder(
            context,
            TaskDataBase::class.java,
            "task_db"
        ).build()

    /**
     * Returns the TaskDao from the database.
     * DAO is used for all database queries.
     */
    @Provides
    fun provideNoteDao(db: TaskDataBase) = db.taskDao()

    /**
     * Provides the repository implementation.
     * The ViewModel depends on the repository, not the DAO directly.
     */
    @Provides
    fun provideRepository(dao: TaskDao): TaskRepository = TaskRepositoryImpl(dao)

    /**
     * Provide all use cases.
     * Keeping them separate lets ViewModel use only what it needs.
     */
    @Provides fun provideGetNotesUseCase(repo: TaskRepository) = GetTaskUseCase(repo)

    @Provides fun provideAddNoteUseCase(repo: TaskRepository) = AddTaskUseCase(repo)

    @Provides fun provideUpdateNoteUseCase(repo: TaskRepository) = UpdateTaskUseCase(repo)

    @Provides fun provideDeleteNoteUseCase(repo: TaskRepository) = DeleteTaskUseCase(repo)
}
