package com.vqn.projectjspmobile.domain.usecase

import com.vqn.projectjspmobile.BuildConfig
import com.vqn.projectjspmobile.data.domain.request.LoginRequest
import com.vqn.projectjspmobile.data.domain.response.BaseResponse
import com.vqn.projectjspmobile.data.domain.response.LoginResponse
import com.vqn.projectjspmobile.data.network.RetrofitClient
import com.vqn.projectjspmobile.domain.repository.LoginRepository


class LoginUseCase {

    val client: LoginRepository = RetrofitClient().getRetrofitInstance(BuildConfig.AUTH_BASE_URL).create(
        LoginRepository::class.java
    )

    suspend fun login(loginRequest : LoginRequest): Result<BaseResponse<LoginResponse>> {
        try {
            val response = client.loginUser(loginRequest)
            return response
        } catch (e: Exception) {
            return Result.failure(e)
        }
    }

}