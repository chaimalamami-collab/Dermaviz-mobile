package com.example.dermaviz.data.repository

import com.example.dermaviz.data.remote.ApiService
import com.example.dermaviz.data.remote.LoginRequest

class AuthRepository(
    private val apiService: ApiService
) {

    suspend fun login(email: String, password: String) =
        apiService.login(LoginRequest(email, password))

}