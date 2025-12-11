package com.loida.miniPos.ui.screens.pago

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.loida.miniPos.data.database.Transaccion
import com.loida.miniPos.data.repository.TransaccionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.random.Random

@HiltViewModel
class PagoViewModel @Inject constructor(
	private val repository: TransaccionRepository
) : ViewModel() {
	
	// Canal para enviar eventos de una sola vez a la UI
	private val _paymentEvent = MutableSharedFlow<PaymentEvent>()
	val paymentEvent = _paymentEvent.asSharedFlow()
	
	fun processPayment(montoString: String) {
		val monto = montoString.toIntOrNull()
		if (monto == null || monto <= 0) {
			viewModelScope.launch {
				_paymentEvent.emit(PaymentEvent.Error("Por favor, ingrese una cantidad válida y mayor a cero."))
			}
			return
		}
		
		viewModelScope.launch {
			try {
				val transaction = Transaccion(
					monto = monto,
					nroTarjeta = generateRandomCardNumber(),
					fecha = System.currentTimeMillis()
				)
				repository.saveTransaction(transaction)
				
				_paymentEvent.emit(PaymentEvent.Success("¡Pago guardado correctamente!"))
				
			} catch (e: Exception) {
				_paymentEvent.emit(PaymentEvent.Error("Error al guardar el pago: ${e.message}"))
			}
		}
	}
	
	private fun generateRandomCardNumber(): String {
		return (1..16).map { Random.Default.nextInt(0, 10) }.joinToString("")
	}
	
	// Clase sellada para representar los posibles eventos
	sealed class PaymentEvent {
		data class Success(val message: String) : PaymentEvent()
		data class Error(val message: String) : PaymentEvent()
	}
}