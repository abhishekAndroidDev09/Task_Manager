package com.myapplication.presentation.viewModel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.myapplication.domain.model.Task
import com.myapplication.domain.usecase.AddTaskUseCase
import com.myapplication.domain.usecase.DeleteTaskUseCase
import com.myapplication.domain.usecase.GetTaskUseCase
import com.myapplication.domain.usecase.UpdateTaskUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TaskViewModel @Inject constructor(
    private val getTaskUseCase: GetTaskUseCase,
    private val deleteTaskUseCase: DeleteTaskUseCase,
    private val addTaskUseCase: AddTaskUseCase,
    private val editTaskUseCase: UpdateTaskUseCase,
)  : ViewModel(){

    val tasks = MutableLiveData<List<Task>>()
    val error = MutableLiveData<String>()
    private var allTasks: List<Task> = emptyList()
    private var searchJob: Job? = null

    fun addTask(task: Task) {
        viewModelScope.launch {
            val result = addTaskUseCase(task)
            result
                .onSuccess { loadTasks() }
                .onFailure { error.postValue(it.message) }
        }
    }

    fun editTask(task: Task) {
        viewModelScope.launch {
            val result = editTaskUseCase(task)
            result
                .onSuccess { loadTasks() }
                .onFailure { error.postValue(it.message) }
        }
    }

    fun loadTasks() {
        viewModelScope.launch {
            val result = getTaskUseCase()
            result.onSuccess {
                allTasks = it
                tasks.postValue(it)
            }
                .onFailure { error.postValue(it.message) }
        }
    }

    fun deleteNote(task: Task) {
        viewModelScope.launch {
            deleteTaskUseCase(task)
            loadTasks()
        }
    }


    fun search(query: String) {
        searchJob?.cancel()

        searchJob = viewModelScope.launch {
            delay(500)

            if (query.isEmpty()) {
                tasks.postValue(allTasks)
                return@launch
            }

            val filtered = allTasks.filter {
                it.title.contains(query, ignoreCase = true) ||
                        it.description.contains(query, ignoreCase = true)
            }

            tasks.postValue(filtered)
        }
    }


}