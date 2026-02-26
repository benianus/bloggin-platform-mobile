package com.examdple.bloggin_platform.articles.presnetation.view.auth

import android.content.Context
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.navigation.NavHostController
import com.examdple.bloggin_platform.Destinations
import com.examdple.bloggin_platform.R
import com.examdple.bloggin_platform.Routes
import com.examdple.bloggin_platform.articles.presnetation.state.auth.LoginScreenState
import com.examdple.bloggin_platform.articles.presnetation.viewModel.auth.AuthState
import com.examdple.bloggin_platform.articles.presnetation.viewModel.auth.LoginViewModel
import org.koin.core.logger.MESSAGE

@Composable
fun LoginScreen(
    navController: NavHostController,
    loginViewModel: LoginViewModel,
    uiState: LoginScreenState,
    modifier: Modifier = Modifier
) {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = dimensionResource(R.dimen.large))
    ) {
        TextField(
            value = uiState.username,
            onValueChange = loginViewModel::onUsernameChange,
            label = { Text("Username") },
            placeholder = { Text("Enter your username") },
            singleLine = true,
            shape = MaterialTheme.shapes.small,
            modifier = Modifier.fillMaxWidth(),
            isError = !uiState.usernameError.isNullOrBlank(),
            supportingText = { uiState.usernameError?.let { Text(it) } }
        )
        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.medium)))
        TextField(
            value = uiState.password,
            onValueChange = loginViewModel::onPasswordChange,
            label = { Text("Password") },
            placeholder = { Text("Enter your password") },
            shape = MaterialTheme.shapes.small,
            maxLines = 20,
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth(),
            isError = !uiState.passwordError.isNullOrBlank(),
            supportingText = { uiState.passwordError?.let { Text(it) } }
        )
        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.medium)))
        Button(
            enabled = uiState.usernameError.isNullOrEmpty() && uiState.passwordError.isNullOrEmpty(),
            onClick = { loginViewModel.login() },
            modifier = Modifier.fillMaxWidth()
        ) {
            if (uiState.isLoading) {
                CircularProgressIndicator(
                    color = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier
                        .padding(horizontal = dimensionResource(R.dimen.medium))
                        .size(dimensionResource(R.dimen.medium))
                )
            }
            Text("Login")
        }
        Row(
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = "You don't have an account?",
                style = MaterialTheme.typography.bodySmall
            )
            TextButton(
                onClick = {
                    navController.navigate(Routes.REGISTER_SCREEN.name) {
                        popUpTo(0) { inclusive = true }
                        launchSingleTop = true
                    }
                },
                shape = MaterialTheme.shapes.small,
                modifier = Modifier.padding(start = dimensionResource(R.dimen.small))
            ) { Text("Register") }
        }

        uiState.error?.let {
            ErrorToast(LocalContext.current, it)
        }
    }
}

@Composable
fun ErrorToast(
    context: Context,
    message: String?,
) {
    Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
}