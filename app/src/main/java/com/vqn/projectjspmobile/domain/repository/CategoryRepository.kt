package com.vqn.projectjspmobile.domain.repository

import com.vqn.projectjspmobile.data.domain.response.BaseResponse
import com.vqn.projectjspmobile.data.domain.response.CategoryResponse
import retrofit2.http.GET

interface CategoryRepository {

    @GET("category")
    suspend fun getCategories() : BaseResponse<List<CategoryResponse>>

}