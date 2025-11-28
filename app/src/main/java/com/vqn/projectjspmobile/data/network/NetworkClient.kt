package com.vqn.projectjspmobile.data.network

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

object NetworkClient {

    fun retrofitClient(baseUrl: String): Retrofit =
        Retrofit.Builder()
            .baseUrl(baseUrl)
            .client(OkHttpUtils.getUnsafeOkHttpClient())
            .addConverterFactory(GsonConverterFactory.create())
            .build()

}