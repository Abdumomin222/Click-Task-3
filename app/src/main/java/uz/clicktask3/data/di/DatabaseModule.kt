package uz.clicktask3.data.di

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import uz.clicktask3.data.source.local.dao.TodoDao
import uz.clicktask3.data.source.local.db.TodoDb
import javax.inject.Singleton
import kotlin.jvm.java

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @[Provides Singleton]
    fun provideDatabase(@ApplicationContext context: Context): TodoDb =
        Room.databaseBuilder(
            context,
            TodoDb::class.java,
            "todo_db"
        ).build()

    @[Provides Singleton]
    fun provideWeatherDao(db: TodoDb): TodoDao = db.todoDao()
}