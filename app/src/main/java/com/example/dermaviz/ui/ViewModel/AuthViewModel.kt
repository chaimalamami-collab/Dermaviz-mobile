package com.example.dermaviz.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class AuthViewModel : ViewModel() {
    var email     by mutableStateOf("")
    var password  by mutableStateOf("")
    var firstName by mutableStateOf("")
    var lastName  by mutableStateOf("")

    fun login(onSuccess: () -> Unit) {
        // TODO : intégrer Firebase Auth ou API
        if (email.isNotBlank() && password.isNotBlank()) {
            onSuccess()
        }
    }

    fun register(onSuccess: () -> Unit) {
        // TODO : intégrer Firebase Auth ou API
        if (email.isNotBlank() && password.isNotBlank()) {
            onSuccess()
        }
    }
}