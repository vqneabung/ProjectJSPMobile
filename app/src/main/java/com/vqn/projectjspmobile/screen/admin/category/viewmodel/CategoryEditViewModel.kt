package com.vqn.projectjspmobile.screen.admin.category.viewmodel

import androidx.lifecycle.SavedStateHandle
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
class CategoryEditViewModel @Inject constructor(
    val categoryUseCase: CategoryUseCase
) : ViewModel(){


    val _requestUiState = MutableStateFlow<CategoryRequest>(CategoryRequest())
    val _responseUiState = MutableStateFlow<ResponseState<String>>(ResponseState())
    val _categoryIdUiState = MutableStateFlow<String>("")
    val requestUiState = _requestUiState
    val responseUiState = _responseUiState
    val categoryIdUiState = _categoryIdUiState

    val onChangeCategoryName: (String) -> Unit = { name ->
        _requestUiState.value = _requestUiState.value.copy(categoryName = name)
    }

    val onChangeCategoryDescription: (String) -> Unit = { description ->
        _requestUiState.value = _requestUiState.value.copy(description = description)
    }


    suspend fun editCategory(categoryID: String) {
        try {
            val response = categoryUseCase.editCategory(categoryID, _requestUiState.value)
            if (response.success) {
                _responseUiState.value = ResponseState.Success("Category updated successfully")
            } else {
                _responseUiState.value =
                    ResponseState.Error(response.message ?: "An error occurred")
            }
        } catch (e : Exception) {
            _responseUiState.value = ResponseState.Error(e.message ?: "An error occurred")
        }
    }

    suspend fun  getCategoryById(categoryID: String) {
        try {
            val response = categoryUseCase.getCategoryById(categoryID)
            if (response.success) {
                val category = response.data!!
                _requestUiState.value = CategoryRequest(
                    categoryName =  category.categoryName,
                    description = category.description
                )
            } else {
                _responseUiState.value =
                    ResponseState.Error(response.message ?: "An error occurred")
            }
        } catch (e : Exception) {
            _responseUiState.value = ResponseState.Error(e.message ?: "An error occurred")
        }
    }


    fun onEditCategory(categoryId : String) {
        _responseUiState.value = ResponseState.Loading
        viewModelScope.launch {
            editCategory(categoryId)
        }
    }

    fun onGetCategoryById(categoryId : String) {
        viewModelScope.launch {
            _categoryIdUiState.value = categoryId
            getCategoryById(categoryId)
        }
    }


}