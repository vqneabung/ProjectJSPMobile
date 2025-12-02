package com.vqn.projectjspmobile.utils

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.ui.graphics.vector.ImageVector

enum class Destination(
    val route: String,
    val label: String,
    val icon: ImageVector,
    val contentDescription: String,
    val isShow : Boolean = true
) {
    HOME(
        route = "home",
        label = "Home",
        icon = Icons.Default.Home,
        contentDescription = "Navigate to Home Screen"
    ),
    LOGIN(
        route = "login",
        label = "Login",
        icon = Icons.Default.Menu,
        contentDescription = "Navigate to Login Screen"
    ),
    CATEGORY(
        route = "category",
        label = "Category",
        icon = Icons.Default.Menu,
        contentDescription = "Navigate to Category Screen"
    ),
    CATEGORY_ADD(
        route = "category_add",
        label = "Add Category",
        icon = Icons.Default.Menu,
        contentDescription = "Navigate to Add Category Screen",
        isShow = false
    ),
    CATEGORY_EDIT(
        route = "category_edit",
        label = "Edit Category",
        icon = Icons.Default.Menu,
        contentDescription = "Navigate to Edit Category Screen",
        isShow = false
    );
}