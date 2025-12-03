package com.vqn.projectjspmobile.screen.admin.category

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.vqn.projectjspmobile.domain.state.ResponseState
import com.vqn.projectjspmobile.screen.admin.category.viewmodel.CategoryEditViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoryEditScreen(
    categoryId : () -> String,
    onBack: () -> Unit,
    categoryEditViewModel: CategoryEditViewModel = hiltViewModel<CategoryEditViewModel>()
) {

    LaunchedEffect(Unit) {
        categoryEditViewModel.onGetCategoryById(categoryId())
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Edit Category") },
                navigationIcon = {
                    IconButton(
                        onClick = { onBack() }
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back Icon"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary,
                ),
            )
        },
    )
    { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(paddingValues),
        ) {
            val requestState = categoryEditViewModel.requestUiState.collectAsState()
            val responseState = categoryEditViewModel.responseUiState.collectAsState()
            val categoryIdUiState = categoryEditViewModel.categoryIdUiState.collectAsState()

            OutlinedTextField(
                value = requestState.value.categoryName,
                onValueChange = { value -> categoryEditViewModel.onChangeCategoryName(value) },
                label = { Text("Category Name") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
            )

            OutlinedTextField(
                value = requestState.value.description,
                onValueChange = { value -> categoryEditViewModel.onChangeCategoryDescription(value) },
                label = { Text("Description") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
            )

            Button(
                onClick = { categoryEditViewModel.onEditCategory(categoryId()) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
            ) {
                Text("Edit Category")
            }

            if (categoryIdUiState.value.isNotEmpty()) {
                Text(
                    text = "Editing Category ID: ${categoryIdUiState.value}",
                    modifier = Modifier.padding(8.dp)
                )
            } else {
                Text(
                    text = "No Category ID provided.",
                    modifier = Modifier.padding(8.dp)
                )
            }

            if (responseState.value is ResponseState.Loading) {
                Text("Creating category...", modifier = Modifier.padding(8.dp))
            } else if (responseState.value is ResponseState.Success) {
                Text("Category edited successfully!", modifier = Modifier.padding(8.dp))
            } else if (responseState.value is ResponseState.Error) {
                Text(
                    "Error: ${(responseState.value as ResponseState.Error).error}",
                    modifier = Modifier.padding(8.dp)
                )
            }


        }
    }
}
