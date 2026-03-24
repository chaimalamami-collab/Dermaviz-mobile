package com.example.dermaviz.ui.viewmodel

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class RegisterViewModel : ViewModel() {

    var name by mutableStateOf("")
    var email by mutableStateOf("")
    var password by mutableStateOf("")
    var confirmPassword by mutableStateOf("")

    var isLoading by mutableStateOf(false)
    var errorMessage by mutableStateOf<String?>(null)

    fun register(onSuccess: () -> Unit) {

        if (name.isBlank() || email.isBlank() || password.isBlank() || confirmPassword.isBlank()) {
            errorMessage = "Tous les champs sont obligatoires"
            return
        }

        if (password != confirmPassword) {
            errorMessage = "Les mots de passe ne correspondent pas"
            return
        }

        viewModelScope.launch {
            isLoading = true
            errorMessage = null

            delay(1500) // Simulation API

            onSuccess()

            isLoading = false
        }
    }
}