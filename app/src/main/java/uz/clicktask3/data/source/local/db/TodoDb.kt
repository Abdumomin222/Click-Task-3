package uz.clicktask3.data.source.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import uz.clicktask3.data.source.local.dao.TodoDao
import uz.clicktask3.data.source.local.entity.TodoData

@Database(entities = [TodoData::class], version = 1)
abstract class TodoDb : RoomDatabase() {
    abstract fun todoDao(): TodoDao
}