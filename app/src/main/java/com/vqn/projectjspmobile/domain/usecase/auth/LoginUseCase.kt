package com.vqn.projectjspmobile.domain.usecase.auth

import com.vqn.projectjspmobile.BuildConfig
import com.vqn.projectjspmobile.data.domain.request.LoginRequest
import com.vqn.projectjspmobile.data.domain.response.BaseResponse
import com.vqn.projectjspmobile.data.domain.response.LoginResponse
import com.vqn.projectjspmobile.data.network.RetrofitClient
import com.vqn.projectjspmobile.domain.repository.LoginRepository
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Inject

class LoginUseCase @Inject constructor(
    client: RetrofitClient,
) {

    private val loginRepository: LoginRepository = client.getRetrofitInstance(BuildConfig.AUTH_BASE_URL).create(
        LoginRepository::class.java
    )

    suspend fun login(loginRequest : LoginRequest): BaseResponse<LoginResponse> {
        try {
            val response = loginRepository.loginUser(loginRequest)
            if (response.isSuccess) {
                val result = response.getOrNull()
                if (result != null) {
                    return result
                } else {
                    throw Exception("Login failed: Empty response")
                }
            } else {
                val exception = response.exceptionOrNull()
                throw exception ?: Exception("Login failed: Unknown error")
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