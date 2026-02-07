package uz.clicktask3.presentation.home

import kotlinx.coroutines.flow.StateFlow
import uz.clicktask3.domain.param.TodoParam

interface HomeViewModel {
    val todos: StateFlow<List<TodoParam>>
    val todoCount: StateFlow<Int>
    val completedCount: StateFlow<Int>

    fun deleteTodo(todo: TodoParam)
    fun toggleComplete(todo: TodoParam)
}