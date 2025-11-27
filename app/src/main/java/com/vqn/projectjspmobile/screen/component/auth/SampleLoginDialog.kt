package com.vqn.projectjspmobile.screen.component.auth

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun SampleLoginDialog(
    text: String,
) {
    AlertDialog(
        text = {
            Text(
                text = text
            )
        },
        confirmButton = TODO(),
        dismissButton = TODO(),
        onDismissRequest = TODO(),
    )
}