package com.ebc.loterias.viewModel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ebc.loterias.network.ApiClient
import kotlinx.coroutines.launch
import java.sql.SQLException
import com.ebc.loterias.network.loteriaMultiService


class HoroscopoViewModel : ViewModel() {
    private val horoscopoService = ApiClient.retrofit.create(loteriaMultiService::class.java)

    val isLoading = mutableStateOf(false)
    val inputNumber = mutableStateOf("")
    val resultado = mutableStateOf<String?>(null)
    val errorMessage = mutableStateOf<String?>(null)

    fun obtenerHoroscopo() {
        val signo = inputNumber.value.toIntOrNull()

        if (signo == null) {
            errorMessage.value = "Ingresa un valor correcto (1-12)"
            return
        }

        viewModelScope.launch {
            isLoading.value = true
            errorMessage.value = null

            try {
                // Llamada a la API
                val res = horoscopoService.obtenerHoroscopo(signo)
                resultado.value = res
            } catch (e: SQLException) {
                errorMessage.value = e.message ?: "Hubo un fallo de sql"
            } catch (e2: Exception) {
                errorMessage.value = e2.message ?: "Ocurrió un error desconocido"
            } finally {
                isLoading.value = false
            }
        }
    }
}