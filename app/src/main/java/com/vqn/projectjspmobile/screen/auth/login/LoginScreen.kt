package com.vqn.projectjspmobile.screen.auth.login


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.vqn.projectjspmobile.domain.state.ResponseState
import com.vqn.projectjspmobile.screen.component.auth.SampleLoginDialog
import com.vqn.projectjspmobile.utils.datastore.auth.AuthStore
import kotlinx.coroutines.launch


@Composable
fun LoginScreen(
    loginViewModel: LoginViewModel = hiltViewModel<LoginViewModel>()
) {

    val context = LocalContext.current

    val authStore by lazy{
        AuthStore(context);
    }

    Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
        val state = loginViewModel.uiState.collectAsState()
        val loginResultState = loginViewModel.authState.collectAsState()

        OutlinedTextField(
            value = state.value.email,
            onValueChange = loginViewModel::onEmailChange,
            label = { Text("Email") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp)
        )

        OutlinedTextField(
            value = state.value.password,
            onValueChange = loginViewModel::onPasswordChange,
            label = { Text("Password") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp)
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxWidth()
        ) {
            Button(
                onClick = {
                    loginViewModel.onLogin()
                },
            ) {
                Text("Login")
            }
        }

        if (loginResultState.value is ResponseState.Loading) {
            Text("Logging in...")
        }

        if (loginResultState.value is ResponseState.Success) {
            val loginResultState = loginResultState.value as ResponseState.Success
            LaunchedEffect(Unit) {
                authStore.saveToken(
                    loginResultState.item.accessToken,
                    loginResultState.item.refreshToken
                )
            }
            Text("Login Successful!")
        } else if (loginResultState.value is ResponseState.Error) {
            val errorState = loginResultState.value as ResponseState.Error
           Text(
                text = "Login Failed: ${errorState.error}"
           )
        }

    }
}


@Preview("Login Screen")
@Composable
fun LoginScreenPreview() {
    LoginScreen()
}