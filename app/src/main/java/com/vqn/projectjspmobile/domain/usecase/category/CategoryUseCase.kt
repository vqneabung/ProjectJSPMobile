package com.vqn.projectjspmobile.domain.usecase.category

import com.vqn.projectjspmobile.data.domain.response.BaseResponse
import com.vqn.projectjspmobile.data.domain.response.CategoryResponse
import com.vqn.projectjspmobile.domain.repository.CategoryRepository
import javax.inject.Inject

class CategoryUseCase @Inject constructor(
    private val categoryRepository: CategoryRepository
) {

    suspend fun  getAllCategories(): BaseResponse<List<CategoryResponse>> {
        try {
            val response = categoryRepository.getCategories()
            return if (response.success) {
                response
            } else {
                BaseResponse(
                    success = false, message = response.message, data = null
                )
            }
        } catch (e: Exception) {
            return BaseResponse(
                success = false, message = e.message ?: "An error occurred", data = null
            )
        }
    }

}