package com.vqn.projectjspmobile.domain.repository

import com.vqn.projectjspmobile.data.domain.request.LoginRequest
import com.vqn.projectjspmobile.data.domain.response.BaseResponse
import com.vqn.projectjspmobile.data.domain.response.LoginResponse
import retrofit2.http.Body
import retrofit2.http.POST

interface LoginRepository {

    @POST("/auth/login")
    suspend fun loginUser(
        @Body loginRequest: LoginRequest
    ): Result<BaseResponse<LoginResponse>>

}