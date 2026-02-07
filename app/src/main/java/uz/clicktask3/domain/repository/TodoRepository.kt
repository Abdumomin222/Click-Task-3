package uz.clicktask3.domain.repository

import kotlinx.coroutines.flow.Flow
import uz.clicktask3.domain.param.TodoParam

interface TodoRepository {
    fun getAllTodos(): Flow<List<TodoParam>>

    suspend fun insertTodo(todo: TodoParam)

    suspend fun updateTodo(todo: TodoParam)

    suspend fun deleteTodo(todo: TodoParam)

    suspend fun deleteTodoById(id: Int)

    fun getTodoCount(): Flow<Int>

    fun getCompletedCount(): Flow<Int>
}