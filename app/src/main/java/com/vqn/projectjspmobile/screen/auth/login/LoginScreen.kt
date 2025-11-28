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
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.vqn.projectjspmobile.screen.component.auth.SampleLoginDialog


@Composable
fun LoginScreen(
    modifier: Modifier,
    loginViewModel: LoginViewModel = hiltViewModel<LoginViewModel>()
) {
    Column(modifier = modifier) {
        val state = loginViewModel.uiState.collectAsState()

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

        if (state.value.isSuccess == true) {
           Text(
                text = "Login Successful!",
                modifier = Modifier
                     .fillMaxWidth()
                     .padding(top = 16.dp)
           )
        } else {
            state.value.errorMessage?.let { errorMessage ->
                Text(
                    text = "Login Failed: $errorMessage",
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp)
                )
            }
        }
    }
}


@Preview("Login Screen")
@Composable
fun LoginScreenPreview() {
    LoginScreen(Modifier
        .fillMaxWidth()
        .padding(16.dp))
}