package com.vqn.projectjspmobile.screen.login

import androidx.compose.runtime.MutableState
import androidx.lifecycle.ViewModel
import com.vqn.projectjspmobile.data.domain.request.LoginRequest
import com.vqn.projectjspmobile.domain.usecase.LoginUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class LoginViewModel : ViewModel() {

    private val loginUseCase = LoginUseCase();

    private val _uiState = MutableStateFlow<LoginUiState>(LoginUiState())
    val uiState = _uiState;

    fun onEmailChange(newEmail: String) {
        _uiState.value = _uiState.value.copy(email = newEmail)
    }

    fun onPasswordChange(newPassword: String) {
        _uiState.value = _uiState.value.copy(password = newPassword)
    }

    suspend fun login(email: String, password: String) {
        // Implement login logic using loginUseCase
        val result = loginUseCase.login(LoginRequest(email, password))

        if (result.isSuccess) {
            val response = result.getOrNull()
            // Handle successful login
        } else {
            val exception = result.exceptionOrNull()
            // Handle login failure
        }

    }

}

data class LoginUiState(
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)