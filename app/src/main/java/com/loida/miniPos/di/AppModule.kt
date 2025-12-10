package com.loida.miniPos.di

import android.content.Context
import androidx.room.Room
import com.loida.miniPos.data.database.AppDatabase
import com.loida.miniPos.data.database.TransaccionDao
import com.loida.miniPos.data.repository.TransaccionRepository
import com.loida.miniPos.data.repository.TransaccionRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

// Created by Loida on 10/12/2025.

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
	
	@Provides
	@Singleton
	fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
		return Room.databaseBuilder(
			context,
			AppDatabase::class.java,
			"pos_database"
		).build()
	}
	
	@Provides
	@Singleton
	fun provideTransactionDao(database: AppDatabase): TransaccionDao {
		return database.transactionDao()
	}
	
	@Provides
	@Singleton
	fun provideTransactionRepository(dao: TransaccionDao): TransaccionRepository {
		return TransaccionRepositoryImpl(dao)
	}
}