package com.vqn.projectjspmobile.screen.auth.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vqn.projectjspmobile.data.domain.request.LoginRequest
import com.vqn.projectjspmobile.data.domain.response.LoginResponse
import com.vqn.projectjspmobile.domain.state.ResponseState
import com.vqn.projectjspmobile.domain.usecase.auth.LoginUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<LoginUiState>(LoginUiState())
    private val _authState = MutableStateFlow<ResponseState<LoginResponse>>(ResponseState())
    val uiState = _uiState
    val authState = _authState

    fun onEmailChange(newEmail: String) {
        _uiState.value = _uiState.value.copy(email = newEmail)
    }

    fun onPasswordChange(newPassword: String) {
        _uiState.value = _uiState.value.copy(password = newPassword)
    }

    fun onLogin() {
        viewModelScope.launch {
            login(_uiState.value.email, _uiState.value.password)
        }
    }

    suspend fun login(email: String, password: String) {
        _authState.value = ResponseState.Loading
        try {
            val result = loginUseCase.login(LoginRequest(email, password))
            if (result.success) {
                _authState.value = ResponseState.Success(result.data!!)
            } else {
                _authState.value = ResponseState.Error(result.message ?: "Login failed")
            }
        } catch (e: Exception) {
            _authState.value = ResponseState.Error(e.message ?: "An error occurred")
        }
    }
}

data class LoginUiState(
    val email: String = "",
    val password: String = "",
)