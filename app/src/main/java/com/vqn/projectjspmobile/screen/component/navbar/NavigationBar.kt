package com.vqn.projectjspmobile.screen.component.navbar


import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.savedstate.serialization.saved
import com.vqn.projectjspmobile.screen.admin.category.CategoryCreateScreen
import com.vqn.projectjspmobile.screen.admin.category.CategoryEditScreen
import com.vqn.projectjspmobile.screen.admin.category.CategoryScreen
import com.vqn.projectjspmobile.screen.auth.login.LoginScreen
import com.vqn.projectjspmobile.utils.Destination


@Composable
fun NavigationBar(
    navController: NavHostController,
    startDestination: Destination,
) {
    val navController = navController
    val startDestination = startDestination
    var selectedDestination by rememberSaveable { mutableIntStateOf(startDestination.ordinal) }

    NavigationBar(
        windowInsets = NavigationBarDefaults.windowInsets,
        modifier = Modifier.fillMaxWidth()
    ) {
        Destination.entries.forEachIndexed { index, destination ->
            if (destination.isShow) {
                NavigationBarItem(
                    selected = selectedDestination == index,
                    onClick = {
                        navController.navigate(route = destination.route)
                        selectedDestination = index
                    },
                    icon = {
                        Icon(
                            destination.icon,
                            contentDescription = destination.contentDescription
                        )
                    },
                    label = { Text(destination.label) }
                )
            }
        }
    }
}


@Composable
fun NavigationHost(
    navController: NavHostController,
    startDestination: Destination,
    modifier: Modifier = Modifier
) {
    val navController = navController
    NavHost(
        navController,
        startDestination = startDestination.route
    ) {
        Destination.entries.forEach { destination ->
            composable(destination.route) {
                when (destination) {
                    Destination.LOGIN -> LoginScreen()
                    Destination.HOME -> TODO()
                    Destination.CATEGORY -> CategoryScreen(
                        onToCreateCategory = {
                            navController.navigate(Destination.CATEGORY_ADD.route)
                        },
                        onToEditCategory = { categoryId ->
                            navController.currentBackStackEntry?.savedStateHandle?.set("categoryId", categoryId)
                            navController.navigate(Destination.CATEGORY_EDIT.route)
                        }
                    )

                    Destination.CATEGORY_ADD -> CategoryCreateScreen(onBack = {
                        navController.popBackStack()
                    })

                    Destination.CATEGORY_EDIT -> {
                        CategoryEditScreen(
                            categoryId = {
                                navController.previousBackStackEntry
                                    ?.savedStateHandle
                                    ?.get<String>("categoryId") ?: ""
                            },
                            onBack = {
                                navController.popBackStack()
                            }
                        )
                    }
                    // Handle unexpected cases
                }
            }
        }
    }
}