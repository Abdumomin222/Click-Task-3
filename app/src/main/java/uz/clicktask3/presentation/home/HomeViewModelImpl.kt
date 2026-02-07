package uz.clicktask3.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import uz.clicktask3.domain.param.TodoParam
import uz.clicktask3.domain.repository.TodoRepository
import javax.inject.Inject

@HiltViewModel
class HomeViewModelImpl @Inject constructor(
    private val repository: TodoRepository
) : HomeViewModel, ViewModel() {

    override val todos: StateFlow<List<TodoParam>> =
        repository.getAllTodos()
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = emptyList()
            )

    override val todoCount: StateFlow<Int> =
        repository.getTodoCount()
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = 0
            )

    override val completedCount: StateFlow<Int> =
        repository.getCompletedCount()
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = 0
            )

    override fun deleteTodo(todo: TodoParam) {
        viewModelScope.launch {
            repository.deleteTodo(todo)
        }
    }

    override fun toggleComplete(todo: TodoParam) {
        viewModelScope.launch {
            val updatedTodo = todo.copy(isCompleted = !todo.isCompleted)
            repository.updateTodo(updatedTodo)
        }
    }
}