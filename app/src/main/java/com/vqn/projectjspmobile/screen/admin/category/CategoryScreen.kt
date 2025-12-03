package com.vqn.projectjspmobile.screen.admin.category

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.Button
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.vqn.projectjspmobile.data.domain.response.CategoryResponse
import com.vqn.projectjspmobile.domain.state.ResponseState
import com.vqn.projectjspmobile.screen.admin.category.viewmodel.CategoryViewModel
import com.vqn.projectjspmobile.screen.component.admin.category.CategoryItem

@Composable
@SuppressLint("UnusedMaterialScaffoldPaddingParameter")
fun CategoryScreen(
    categoryViewModel: CategoryViewModel = hiltViewModel<CategoryViewModel>(),
    onToCreateCategory: () -> Unit,
    onToEditCategory: (categoryId: String) -> Unit,
) {
    // Fetch category list
    LaunchedEffect(Unit) {
        categoryViewModel.onGetCategoryList()
    }

    Scaffold(
        bottomBar = {
            Row (horizontalArrangement = Arrangement.End, modifier = Modifier.fillMaxWidth()) {
                Button(
                    onClick = { onToCreateCategory() }
                ) { Text("Add Category") }
            }
        },
        modifier = Modifier.padding(10.dp)
    ) { paddingValues ->
        val categoryUiState = categoryViewModel.categoryUiState.collectAsState()

        if (categoryUiState.value is ResponseState.Success) {
            val categories =
                (categoryUiState.value as ResponseState.Success<List<CategoryResponse>>).item
            LazyColumn {
                items(categories.size) { index ->
                    CategoryItem(
                        { onToEditCategory(categories[index].categoryID) },
                        categories[index].categoryName,
                        categories[index].description,
                    )
                }
            }
        } else if (categoryUiState.value is ResponseState.Error) {
            Text("Error: ${(categoryUiState.value as ResponseState.Error).error}")
        } else {
            Text("Loading...")
        }
    }
}
