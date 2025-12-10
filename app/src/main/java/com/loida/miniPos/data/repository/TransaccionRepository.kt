package com.loida.miniPos.data.repository

import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

// Created by Loida on 10/12/2025.

interface TransaccionRepository {
	fun getAllTransactions(): Flow<List<Transaction>>
	suspend fun saveTransaction(transaction: Transaction)
}