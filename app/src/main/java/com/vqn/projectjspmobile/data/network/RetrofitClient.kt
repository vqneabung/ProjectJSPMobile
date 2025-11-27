package com.vqn.projectjspmobile.data.network

import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class RetrofitClient {

    var okHttpClient: OkHttpClient? = null

    var retrofit : Retrofit? = null

    fun getRetrofitInstance(baseUrl: String): Retrofit {
        if (retrofit == null) {
            okHttpClient = OkHttpClient.Builder().build()
            retrofit = Retrofit.Builder()
                .baseUrl(baseUrl)
                .client(okHttpClient!!)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
        }
        return retrofit!!
    }

}