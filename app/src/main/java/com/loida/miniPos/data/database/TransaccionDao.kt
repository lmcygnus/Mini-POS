package com.loida.miniPos.data.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

// Created by Loida on 10/12/2025.

@Dao
interface TransaccionDao {
	@Insert(onConflict = OnConflictStrategy.REPLACE)
	suspend fun insertTransaction(transaction: Transaction)
	
	@Query("SELECT * FROM transacciones ORDER BY fecha DESC")
	fun getAllTransactions(): Flow<List<Transaction>>
}