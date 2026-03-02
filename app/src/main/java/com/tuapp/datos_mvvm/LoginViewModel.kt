package com.tuapp.datos_mvvm

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class LoginViewModel : ViewModel() {

    private val _resultado = MutableLiveData<String>("Esperando clave...")
    val resultado: LiveData<String> get() = _resultado

    fun validarClave(pass: String) {
        if (pass == "1234") {
            _resultado.value = "Acceso Concedido"
        } else {
            _resultado.value = "Acceso Denegado - Contraseña Incorrecta"
        }
    }
}