package com.example.cia3.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.cia3.data.Task
import com.example.cia3.data.TaskDatabase
import com.example.cia3.data.TaskRepository
import com.example.cia3.ui.notifications.NotificationHelper
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class TaskViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: TaskRepository
    val allTasks: Flow<List<Task>>

    private val _isDarkMode = MutableStateFlow(true) // Default to dark mode (Elon style)
    val isDarkMode: StateFlow<Boolean> = _isDarkMode

    init {
        val taskDao = TaskDatabase.getDatabase(application).taskDao()
        repository = TaskRepository(taskDao)
        allTasks = repository.allTasks
    }

    fun toggleDarkMode() {
        _isDarkMode.value = !_isDarkMode.value
    }

    fun insert(task: Task) = viewModelScope.launch {
        repository.insert(task)
        NotificationHelper.scheduleNotification(getApplication(), task)
    }

    fun update(task: Task) = viewModelScope.launch {
        repository.update(task)
        NotificationHelper.scheduleNotification(getApplication(), task)
    }

    fun delete(task: Task) = viewModelScope.launch {
        repository.delete(task)
        NotificationHelper.cancelNotification(getApplication(), task.taskId)
    }
}
