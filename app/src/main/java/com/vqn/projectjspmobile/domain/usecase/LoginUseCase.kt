package com.vqn.projectjspmobile.domain.usecase

import com.vqn.projectjspmobile.BuildConfig
import com.vqn.projectjspmobile.MainApplication
import com.vqn.projectjspmobile.data.domain.request.LoginRequest
import com.vqn.projectjspmobile.data.domain.response.BaseResponse
import com.vqn.projectjspmobile.data.domain.response.LoginResponse
import com.vqn.projectjspmobile.data.network.RetrofitClient
import com.vqn.projectjspmobile.domain.repository.LoginRepository
import com.vqn.projectjspmobile.screen.MainActivity
import dagger.Module
import dagger.hilt.InstallIn
import javax.inject.Inject


@Module
@InstallIn(MainActivity::class)
class LoginUseCase @Inject constructor(
    private val client: RetrofitClient,
) {

    private val loginRepository: LoginRepository = client.getRetrofitInstance(BuildConfig.AUTH_BASE_URL).create(
        LoginRepository::class.java
    )

    suspend fun login(loginRequest : LoginRequest): Result<BaseResponse<LoginResponse>> {
        try {
            val response = loginRepository.loginUser(loginRequest)
            return response
        } catch (e: Exception) {
            return Result.failure(e)
        }
    }

}