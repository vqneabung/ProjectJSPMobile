package com.vqn.projectjspmobile.screen.auth.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vqn.projectjspmobile.data.domain.request.LoginRequest
import com.vqn.projectjspmobile.domain.usecase.auth.LoginUseCase
import com.vqn.projectjspmobile.screen.component.auth.SampleLoginDialog
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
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

    fun onLogin() {
        _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)
       viewModelScope.launch {
           login(_uiState.value.email, _uiState.value.password)
       }
    }

    suspend fun login(email: String, password: String) {
//         Implement login logic using loginUseCase
        try {
            val result = loginUseCase.login(LoginRequest(email, password))
            if (result.success) {
                // Handle successful login
                _uiState.value = _uiState.value.copy(isSuccess = true, isLoading = false, errorMessage = null)
            } else {
                // Handle login failure
                _uiState.value =
                    _uiState.value.copy(isSuccess = false,  isLoading = false, errorMessage = result.message)
            }
        } catch (e: Exception) {
            _uiState.value =
                _uiState.value.copy(isSuccess = false, isLoading = false, errorMessage = e.message ?: "An error occurred")
        }
    }

}

data class LoginUiState(
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val isSuccess : Boolean? = null,
    val errorMessage: String? = null
)