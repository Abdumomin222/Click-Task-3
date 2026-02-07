package uz.clicktask3.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import uz.clicktask3.data.source.local.dao.TodoDao
import uz.clicktask3.data.source.local.entity.TodoData
import uz.clicktask3.domain.param.TodoParam
import uz.clicktask3.domain.repository.TodoRepository
import javax.inject.Inject

class TodoRepositoryImpl @Inject constructor(
    private val todoDao: TodoDao
) : TodoRepository {

    override fun getAllTodos(): Flow<List<TodoParam>> {
        return todoDao.getAllTodos().map { list ->
            list.map { it.toParam() }
        }
    }

    override suspend fun insertTodo(todo: TodoParam) {
        todoDao.insertTodo(todo.toData())
    }

    override suspend fun updateTodo(todo: TodoParam) {
        todoDao.updateTodo(todo.toData())
    }

    override suspend fun deleteTodo(todo: TodoParam) {
        todoDao.deleteTodo(todo.toData())
    }

    override suspend fun deleteTodoById(id: Int) {
        todoDao.deleteTodoById(id)
    }

    override fun getTodoCount(): Flow<Int> {
        return todoDao.getTodoCount()
    }

    override fun getCompletedCount(): Flow<Int> {
        return todoDao.getCompletedCount()
    }

    private fun TodoData.toParam() = TodoParam(
        id = id,
        title = title,
        isCompleted = isCompleted
    )

    private fun TodoParam.toData() = TodoData(
        id = id,
        title = title,
        isCompleted = isCompleted
    )
}