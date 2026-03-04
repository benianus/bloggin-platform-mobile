package com.examdple.bloggin_platform.articles.presnetation.view.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.navigation.NavHostController
import com.examdple.bloggin_platform.R
import com.examdple.bloggin_platform.Routes
import com.examdple.bloggin_platform.articles.presnetation.state.auth.RegisterScreenState
import com.examdple.bloggin_platform.articles.presnetation.viewModel.auth.RegisterViewModel
import kotlinx.coroutines.async
import kotlinx.coroutines.launch

@Composable
fun RegisterScreen(
    navController: NavHostController,
    registerViewModel: RegisterViewModel,
    uiState: RegisterScreenState,
    modifier: Modifier = Modifier
) {
    val coroutineScope = rememberCoroutineScope()

    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = dimensionResource(R.dimen.large))
    ) {
        TextField(
            value = uiState.username,
            onValueChange = registerViewModel::onUsernameChange,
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
            onValueChange = registerViewModel::onPasswordChange,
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
        TextField(
            value = uiState.passwordConfirmation,
            onValueChange = registerViewModel::onConfirmPasswordChange,
            label = { Text("Password confirmation") },
            placeholder = { Text("confirm your password") },
            shape = MaterialTheme.shapes.small,
            maxLines = 20,
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth(),
            isError = !uiState.passwordConfirmationError.isNullOrBlank(),
            supportingText = { uiState.passwordConfirmationError?.let { Text(it) } }
        )
        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.medium)))
        Button(
            enabled = uiState.usernameError.isNullOrEmpty()
                    && uiState.passwordError.isNullOrEmpty()
                    && uiState.passwordConfirmationError.isNullOrEmpty(),
            onClick = {
                registerViewModel.register()
                if (uiState.error == null) {
                    navController.navigate(Routes.LOGIN_SCREEN.name)
                }
            },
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
            Text("Register")
        }
        Row(
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = "You already have an account?",
                style = MaterialTheme.typography.bodySmall
            )
            TextButton(
                onClick = {
                    navController.navigate(Routes.LOGIN_SCREEN.name) {
                        popUpTo(0) { inclusive = true }
                        launchSingleTop = true
                    }
                },
                shape = MaterialTheme.shapes.small,
                modifier = Modifier.padding(start = dimensionResource(R.dimen.small))
            ) { Text("Sing in") }
        }

        // show toast in case of error
        uiState.error?.let { Toast(LocalContext.current, it) }
    }
}