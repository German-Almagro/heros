package com.example.examenrpg.viewmodels

data class RegistroUiState(
    val nombre: String = "",
    val pin: String = "",
    val nombreError: String? = null,
    val pinError: String? = null,
    val isButtonVisible: Boolean = false
)