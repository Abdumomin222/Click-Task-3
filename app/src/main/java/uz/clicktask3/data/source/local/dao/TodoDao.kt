package uz.clicktask3.data.source.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow
import uz.clicktask3.data.source.local.entity.TodoData

@Dao
interface TodoDao {

    @Query("SELECT * FROM todo_table ORDER BY id DESC")
    fun getAllTodos(): Flow<List<TodoData>>

    @Query("SELECT * FROM todo_table WHERE id = :id")
    suspend fun getTodoById(id: Int): TodoData?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTodo(todo: TodoData)

    @Update
    suspend fun updateTodo(todo: TodoData)

    @Delete
    suspend fun deleteTodo(todo: TodoData)

    @Query("DELETE FROM todo_table WHERE id = :id")
    suspend fun deleteTodoById(id: Int)

    @Query("SELECT COUNT(*) FROM todo_table")
    fun getTodoCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM todo_table WHERE isCompleted = 1")
    fun getCompletedCount(): Flow<Int>
}