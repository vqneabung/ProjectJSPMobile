package com.vqn.projectjspmobile.data.network.client

import com.vqn.projectjspmobile.BuildConfig
import com.vqn.projectjspmobile.data.network.NetworkClient
import com.vqn.projectjspmobile.domain.repository.CategoryRepository
import com.vqn.projectjspmobile.domain.repository.LoginRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
class ProjectJSPModule {

    @Provides
    @Singleton
    fun categoryClient(): CategoryRepository = NetworkClient.retrofitClient(BuildConfig.PROJECTJSP_BASE_URL).create<CategoryRepository>(
        CategoryRepository::class.java
    )

}