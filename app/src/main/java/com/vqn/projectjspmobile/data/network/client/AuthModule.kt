package com.vqn.projectjspmobile.data.network.client

import com.vqn.projectjspmobile.BuildConfig
import com.vqn.projectjspmobile.data.network.NetworkClient
import com.vqn.projectjspmobile.domain.repository.LoginRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class AuthModule {

    @Provides
    @Singleton
    fun authClient(): LoginRepository = NetworkClient.retrofitClient(BuildConfig.AUTH_BASE_URL).create<LoginRepository>(
         LoginRepository::class.java
    )

}