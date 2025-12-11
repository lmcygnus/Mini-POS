package com.loida.miniPos.data.repository

import com.loida.miniPos.data.database.Transaccion
import kotlinx.coroutines.flow.Flow

// Created by Loida on 10/12/2025.

interface TransaccionRepository {
	fun getAllTransactions(): Flow<List<Transaccion>>
	suspend fun saveTransaction(transaction: Transaccion)
}