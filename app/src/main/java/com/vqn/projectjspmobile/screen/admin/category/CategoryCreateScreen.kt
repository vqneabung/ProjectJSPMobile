package com.vqn.projectjspmobile.screen.admin.category

import android.annotation.SuppressLint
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
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.vqn.projectjspmobile.domain.state.ResponseState
import com.vqn.projectjspmobile.screen.admin.category.viewmodel.CategoryCreateViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
fun CategoryCreateScreen(
    onBack: () -> Unit,
    categoryCreateViewModel: CategoryCreateViewModel = hiltViewModel<CategoryCreateViewModel>()
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Create Category") },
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

        val requestState = categoryCreateViewModel.requestUiState.collectAsState()
        val responseState = categoryCreateViewModel.responseUiState.collectAsState()

        Column(modifier = Modifier
            .fillMaxWidth()
            .padding(paddingValues)) {
            OutlinedTextField(
                value = requestState.value.categoryName,
                onValueChange = { value -> categoryCreateViewModel.onChangeCategoryName(value) },
                label = { Text("Category Name") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
            )

            OutlinedTextField(
                value = requestState.value.description,
                onValueChange = { value -> categoryCreateViewModel.onChangeCategoryDescription(value) },
                label = { Text("Description") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
            )

            Button(
                onClick = { categoryCreateViewModel.onCreateCategory() },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
            ) {
                Text("Create Category")
            }

            if (responseState.value is ResponseState.Loading) {
                Text("Creating category...", modifier = Modifier.padding(8.dp))
            } else if (responseState.value is ResponseState.Success) {
                Text("Category created successfully!", modifier = Modifier.padding(8.dp))
            } else if (responseState.value is ResponseState.Error) {
                Text(
                    "Error: ${(responseState.value as ResponseState.Error).error}",
                    modifier = Modifier.padding(8.dp)
                )
            }

        }
    }

}