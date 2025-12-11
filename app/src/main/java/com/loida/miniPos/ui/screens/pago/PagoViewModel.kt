package com.loida.miniPos.ui.screens.pago

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.loida.miniPos.data.database.Transaccion
import com.loida.miniPos.data.repository.TransaccionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.random.Random

@HiltViewModel
class PagoViewModel @Inject constructor(
	private val repository: TransaccionRepository
) : ViewModel() {
	
	fun processPayment(amountString: String) {
		val amount = amountString.toDoubleOrNull()
		if (amount == null || amount <= 0) {
			return
		}
		
		viewModelScope.launch {
			val transaction = Transaccion(
				cantidad = amount,
				nroTarjeta = generateRandomCardNumber(),
				fecha = System.currentTimeMillis()
			)
			repository.saveTransaction(transaction)
		}
	}
	
	private fun generateRandomCardNumber(): String {
		return (1..16).map { Random.Default.nextInt(0, 10) }.joinToString("")
	}
}