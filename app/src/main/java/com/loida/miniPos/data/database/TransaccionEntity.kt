package com.loida.miniPos.data.database

import androidx.room.Entity
import androidx.room.PrimaryKey

// Created by Loida on 10/12/2025.

@Entity(tableName = "transacciones")
data class Transaccion(
	@PrimaryKey(autoGenerate = true)
	val id: Int = 0,
	val cantidad: Double,
	val nroTarjeta: String,
	val fecha: Long // guardar la fecha en epoch
)
