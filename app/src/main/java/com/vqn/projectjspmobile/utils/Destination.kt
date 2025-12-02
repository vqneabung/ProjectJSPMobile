package com.vqn.projectjspmobile.utils

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.ui.graphics.vector.ImageVector

enum class Destination(
    val route: String,
    val label: String,
    val icon: ImageVector,
    val contentDescription: String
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
    )
}