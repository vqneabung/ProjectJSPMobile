package com.vqn.projectjspmobile.domain.usecase.auth

import com.vqn.projectjspmobile.data.domain.request.LoginRequest
import com.vqn.projectjspmobile.data.domain.response.BaseResponse
import com.vqn.projectjspmobile.data.domain.response.LoginResponse
import com.vqn.projectjspmobile.domain.repository.LoginRepository
import javax.inject.Inject

class LoginUseCase @Inject constructor(
    private val repository: LoginRepository
) {

   suspend fun login(loginRequest : LoginRequest): BaseResponse<LoginResponse> {
        try {
            val response = repository.loginUser(loginRequest)
            return if (response.success) {
                response
            } else {
                BaseResponse(
                    success = false,
                    message = response.message,
                    data = null
                )
            }
        } catch (e: Exception) {
            return BaseResponse(
                success = false,
                message = e.message ?: "An error occurred",
                data = null
            )
        }
    }

}