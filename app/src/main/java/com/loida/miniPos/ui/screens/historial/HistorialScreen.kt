package com.loida.miniPos.ui.screens.historial

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.loida.miniPos.data.database.Transaccion
import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.text.SimpleDateFormat
import java.util.Locale

@Composable
fun HistorialScreen(viewModel: HistorialViewModel = hiltViewModel()) {
    val transactions by viewModel.transactions.collectAsState()

    if (transactions.isEmpty()) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text("No hay transacciones")
        }
    } else {
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = androidx.compose.foundation.layout.PaddingValues(vertical = 16.dp)
        ) {
            items(transactions) { transaction ->
                TransactionItem(transaction = transaction)
            }
        }
    }
}

@Composable
private fun TransactionItem(transaction: Transaccion) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp).fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    text = "Tarjeta: **** ${transaction.nroTarjeta.takeLast(4)}",
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = transaction.fecha.toFormattedString(),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Text(
                text = transaction.monto.toGsFormattedString(),
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

// Función de extensión para formatear la fecha
private fun Long.toFormattedString(): String {
    val formatter = SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault())
    return formatter.format(this)
}

// Función de extensión para formatear el monto con el estilo "Gs."
private fun Int.toGsFormattedString(): String {
    // Usamos Locale.GERMAN como base porque naturalmente usa puntos para los miles y comas para los decimales
    // Define los símbolos de formato: punto para miles, coma para decimales
    val symbols = DecimalFormatSymbols(Locale.GERMAN).apply {
        groupingSeparator = '.'
    }
    // Cambia el patrón para que no fuerce los decimales
    val formatter = DecimalFormat("#,###", symbols)
    
    // Formatea el número y añade el sufijo " Gs."
    return "${formatter.format(this)} Gs."
}


