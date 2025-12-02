package com.vqn.projectjspmobile.screen.admin.category

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vqn.projectjspmobile.data.domain.response.CategoryResponse
import com.vqn.projectjspmobile.domain.state.ResponseState
import com.vqn.projectjspmobile.domain.usecase.category.CategoryUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CategoryViewModel @Inject constructor(
    saveStateHandle : SavedStateHandle,
    val categoryUseCase: CategoryUseCase
) : ViewModel() {

    private val _categoryUiState = MutableStateFlow<ResponseState<List<CategoryResponse>>>(ResponseState())
    val categoryUiState = _categoryUiState

    init {
        onGetCategoryList()
    }

    suspend fun getAllCategory() {
        try {
            val response = categoryUseCase.getAllCategories()
            if (response.success) {
                _categoryUiState.value = ResponseState.Success(response.data!!)
            } else {
                _categoryUiState.value =
                    ResponseState.Error(response.message ?: "An error occurred")
            }
        } catch (e: Exception) {
            _categoryUiState.value = ResponseState.Error(e.message ?: "An error occurred")
        }
    }

    fun onGetCategoryList() {
        viewModelScope.launch {
            _categoryUiState.value = ResponseState.Loading
            getAllCategory()
        }
    }




}

