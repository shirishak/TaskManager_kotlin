package com.shirisha.taskscheduler.di

import android.content.Context
import androidx.room3.Room
import com.shirisha.taskscheduler.data.local.AppDatabase
import com.shirisha.taskscheduler.data.local.TaskDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "pocket_ledger_db"
        ).build()
    }

    @Provides
    @Singleton
    fun provideTask(database: AppDatabase): TaskDao {
        return database.expenseDao()
    }
}