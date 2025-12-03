package com.vqn.projectjspmobile.domain.usecase.category

import com.vqn.projectjspmobile.data.domain.request.CategoryRequest
import com.vqn.projectjspmobile.data.domain.response.BaseResponse
import com.vqn.projectjspmobile.data.domain.response.CategoryResponse
import com.vqn.projectjspmobile.domain.repository.CategoryRepository
import java.util.UUID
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

    suspend fun getCategoryById(categoryId : String): BaseResponse<CategoryResponse> {
        try {
            val response = categoryRepository.getCategoryById(UUID.fromString(categoryId))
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

    suspend fun createCategory(categoryRequest: CategoryRequest): BaseResponse<CategoryResponse> {
        try {
            val response = categoryRepository.createCategory(categoryRequest)
            return if (response.success) {
                BaseResponse(
                    success = true, message = "Category created successfully", data = null
                )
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

    suspend fun editCategory(categoryId : String, categoryRequest: CategoryRequest): BaseResponse<CategoryResponse> {
        try {
            val response = categoryRepository.updateCategory(UUID.fromString(categoryId), categoryRequest)
            return if (response.success) {
                BaseResponse(
                    success = true, message = "Category updated successfully", data = null
                )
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