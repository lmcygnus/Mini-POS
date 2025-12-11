package com.loida.miniPos.data.repository

import androidx.room.Transaction
import com.loida.miniPos.data.database.Transaccion
import com.loida.miniPos.data.database.TransaccionDao
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

// Created by Loida on 10/12/2025.

class TransaccionRepositoryImpl @Inject constructor(
	private val transactionDao: TransaccionDao
) : TransaccionRepository {
	
	override fun getAllTransactions(): Flow<List<Transaccion>> {
		return transactionDao.getAllTransactions()
	}
	
	override suspend fun saveTransaction(transaction: Transaccion) {
		transactionDao.insertTransaction(transaction)
	}
}