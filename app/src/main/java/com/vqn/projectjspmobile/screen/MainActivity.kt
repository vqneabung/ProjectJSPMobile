package com.vqn.projectjspmobile.screen

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContent
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.vqn.projectjspmobile.screen.auth.login.LoginScreen
import com.vqn.projectjspmobile.screen.component.navbar.NavigationBar
import com.vqn.projectjspmobile.screen.component.navbar.NavigationHost
import com.vqn.projectjspmobile.ui.theme.ProjectJSPMobileTheme
import com.vqn.projectjspmobile.utils.Destination
import com.vqn.projectjspmobile.utils.datastore.auth.AuthStore
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    val startDestination = Destination.LOGIN



    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController();
            ProjectJSPMobileTheme {
                Scaffold(
                    modifier = Modifier
                        .fillMaxSize(),
                    bottomBar = {
                        NavigationBar(
                            navController = navController,
                            startDestination = startDestination
                        )
                    },
                    topBar = {
                        TopAppBar(
                            colors = TopAppBarDefaults.topAppBarColors(
                                containerColor = MaterialTheme.colorScheme.primaryContainer,
                                titleContentColor = MaterialTheme.colorScheme.primary,
                            ),
                            title = {
                                Text("Small Top App Bar")
                            }
                        )
                    },
                ) { innerPadding ->
                    Scaffold (modifier = Modifier.padding(innerPadding).padding(horizontal = 10.dp)) { innerPad ->
                        NavigationHost(
                            navController = navController,
                            startDestination = startDestination,
                            modifier = Modifier.padding(
                                innerPad
                            )
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ProjectJSPMobileTheme {
        Greeting("Android")
    }
}