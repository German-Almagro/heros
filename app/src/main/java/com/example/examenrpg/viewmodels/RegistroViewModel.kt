package com.example.examenrpg.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class RegistroViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(RegistroUiState())
    val uiState: StateFlow<RegistroUiState> = _uiState.asStateFlow()

    private val _uiEvent = Channel<RegistroUiEvent>()
    val uiEvent = _uiEvent.receiveAsFlow()

    fun onNombreChanged(newNombre: String) {
        _uiState.update { state ->
            val nuevo = state.copy(
                nombre = newNombre,
                nombreError = if (newNombre.isNotEmpty() && !isNombreValid(newNombre))
                    "Mínimo 3 caracteres" else null
            )
            nuevo.copy(isButtonVisible = isFormValid(nuevo))
        }
    }

    fun onPinChanged(newPin: String) {
        _uiState.update { state ->
            val nuevo = state.copy(
                pin = newPin,
                pinError = if (newPin.isNotEmpty() && !isPinValid(newPin))
                    "El PIN tiene 4 dígitos" else null
            )
            nuevo.copy(isButtonVisible = isFormValid(nuevo))
        }
    }

    fun onEntrarClicked() {
        if (!_uiState.value.isButtonVisible) return
        viewModelScope.launch {
            _uiEvent.send(RegistroUiEvent.IrALista)
        }
    }

    fun isNombreValid(nombre: String): Boolean {
        return nombre.length >= 3 && nombre.isNotBlank()
    }

    fun isPinValid(pin: String): Boolean {
        return pin.length == 4 && pin.all { it.isDigit() }
    }

    private fun isFormValid(state: RegistroUiState): Boolean {
        return isNombreValid(state.nombre) && isPinValid(state.pin)
    }
}