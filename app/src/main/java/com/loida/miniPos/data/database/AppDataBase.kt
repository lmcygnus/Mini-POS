package com.loida.miniPos.data.database

import androidx.room.Database
import androidx.room.RoomDatabase

// Created by Loida on 10/12/2025.

@Database(entities = [Transaccion::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
	abstract fun transactionDao(): TransaccionDao
}