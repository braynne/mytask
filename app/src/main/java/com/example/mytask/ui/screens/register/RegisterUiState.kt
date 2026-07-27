package com.example.mytask.ui.screens.register

data class RegisterUiState (
    val nombre: String = "",
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val error: String? = null
)