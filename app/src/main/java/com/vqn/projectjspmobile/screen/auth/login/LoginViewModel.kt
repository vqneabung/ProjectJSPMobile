package com.vqn.projectjspmobile.screen.auth.login

import androidx.lifecycle.ViewModel
import com.vqn.projectjspmobile.data.domain.request.LoginRequest
import com.vqn.projectjspmobile.domain.usecase.auth.LoginUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase
) : ViewModel() {


    private val _uiState = MutableStateFlow<LoginUiState>(LoginUiState())
    val uiState = _uiState;

    fun onEmailChange(newEmail: String) {
        _uiState.value = _uiState.value.copy(email = newEmail)
    }

    fun onPasswordChange(newPassword: String) {
        _uiState.value = _uiState.value.copy(password = newPassword)
    }

    suspend fun login(email: String, password: String) {
//         Implement login logic using loginUseCase
        val result = loginUseCase.login(LoginRequest(email, password))

        if (result.success) {
            // Handle successful login
        } else {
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