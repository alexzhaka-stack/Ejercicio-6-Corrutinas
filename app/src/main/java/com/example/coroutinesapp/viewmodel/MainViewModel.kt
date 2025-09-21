package com.example.coroutinesapp.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.*

class MainViewModel : ViewModel() {

    var countTime1 by mutableStateOf(0)
        private set

    var countTime2 by mutableStateOf(0)
        private set

    var resultState by mutableStateOf("")
        private set

    private var job: Job? = null

    // --- funciones suspend para cada contador ---
    private suspend fun runFirstCounter() {
        for (i in 1..5) {
            delay(1000)
            countTime1 = i
        }
    }

    private suspend fun runSecondCounter() {
        for (i in 1..5) {
            delay(1000)
            countTime2 = i
        }
    }

    // --- función que lanza ambos contadores en secuencia ---
    fun startCounters() {
        job = viewModelScope.launch {
            resultState = "Ejecutando primer contador..."
            countTime1 = 0
            countTime2 = 0

            runFirstCounter()   // al terminar, pasa al segundo
            resultState = "Ejecutando segundo contador..."
            runSecondCounter()

            resultState = "Proceso finalizado ✅"
        }
    }

    // --- función para cancelar ambos procesos ---
    fun cancelCounters() {
        job?.cancel()
        resultState = "Contadores cancelados ⛔"
    }
}
