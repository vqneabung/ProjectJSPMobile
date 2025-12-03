package com.vqn.projectjspmobile.domain.repository

import com.vqn.projectjspmobile.data.domain.request.CategoryRequest
import com.vqn.projectjspmobile.data.domain.response.BaseResponse
import com.vqn.projectjspmobile.data.domain.response.CategoryResponse
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import java.util.UUID

interface CategoryRepository {

    @GET("category")
    suspend fun getCategories(): BaseResponse<List<CategoryResponse>>

    @GET ("category/{id}")
    suspend fun getCategoryById(
        @Path("id") id: UUID
    ): BaseResponse<CategoryResponse>

    @POST("category")
    suspend fun createCategory(
        @Body categoryRequest: CategoryRequest
    ): BaseResponse<Nothing>

    @PUT("category/{id}")
    suspend fun updateCategory(
        @Path("id") id: UUID,
        @Body categoryRequest: CategoryRequest
    ): BaseResponse<Nothing>

}