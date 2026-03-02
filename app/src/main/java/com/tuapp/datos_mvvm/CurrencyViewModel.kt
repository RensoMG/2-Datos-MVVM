package com.tuapp.datos_mvvm

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class CurrencyViewModel : ViewModel() {

    private val _dolares = MutableLiveData("Ingrese un monto")
    val dolares: LiveData<String> get() = _dolares

    fun convertir(soles: Double) {
        val tasa = 3.36
        val resultado = soles / tasa
        _dolares.value = "Equivale a: \$${String.format("%.2f", resultado)} USD"
    }
}