package com.vqn.projectjspmobile.screen.admin.category.viewmodel

import androidx.annotation.Nullable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vqn.projectjspmobile.data.domain.request.CategoryRequest
import com.vqn.projectjspmobile.domain.state.ResponseState
import com.vqn.projectjspmobile.domain.usecase.category.CategoryUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CategoryCreateViewModel @Inject constructor(
    val categoryUseCase: CategoryUseCase
) : ViewModel() {

    val _requestUiState = MutableStateFlow<CategoryRequest>(CategoryRequest())
    val _responseUiState = MutableStateFlow<ResponseState<String>>(ResponseState())
    val requestUiState = _requestUiState
    val responseUiState = _responseUiState

    val onChangeCategoryName: (String) -> Unit = { name ->
        _requestUiState.value = _requestUiState.value.copy(categoryName = name)
    }

    val onChangeCategoryDescription: (String) -> Unit = { description ->
        _requestUiState.value = _requestUiState.value.copy(description = description)
    }

    suspend fun createCategory() {
        try {
            val categoryRequest = _requestUiState.value
            val response = categoryUseCase.createCategory(categoryRequest)
            if (response.success) {
                _responseUiState.value = ResponseState.Success("Category created successfully")
            } else {
                _responseUiState.value = ResponseState.Error(response.message ?: "Category creation failed")
            }

        } catch (e: Exception) {

        }
    }

    fun onCreateCategory() {
        viewModelScope.launch {
            createCategory()
        }
    }

}
