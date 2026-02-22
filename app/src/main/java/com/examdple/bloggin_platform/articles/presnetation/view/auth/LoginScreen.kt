package com.examdple.bloggin_platform.articles.presnetation.view.auth

import android.util.Log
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.examdple.bloggin_platform.Destinations
import com.examdple.bloggin_platform.R
import com.examdple.bloggin_platform.Routes
import com.examdple.bloggin_platform.articles.presnetation.state.auth.LoginScreenState
import com.examdple.bloggin_platform.articles.presnetation.viewModel.auth.LoginViewModel

@Composable
fun LoginScreen(
    navController: NavHostController,
    viewModel: LoginViewModel,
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
            value = uiState.username ?: "",
            onValueChange = viewModel::onUsernameChange,
            label = { Text("Username") },
            placeholder = { Text("Enter you username") },
            singleLine = true,
            shape = MaterialTheme.shapes.small,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.medium)))
        TextField(
            value = uiState.password ?: "",
            onValueChange = viewModel::onPasswordChange,
            label = { Text("Password") },
            placeholder = { Text("Enter you password") },
            shape = MaterialTheme.shapes.small,
            maxLines = 20,
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.medium)))
        Button(
            onClick = {
                viewModel.login()
                Log.i("LOGIN", "Login button clicked")
                Log.i("LOGIN", "${uiState.isAuthenticated}")
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            if (uiState.isLoading) {
                CircularProgressIndicator(
                    color = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier
                        .padding(horizontal = dimensionResource(R.dimen.medium))
                        .size(25.dp)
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
                onClick = { /** navController.navigate(Routes.REGISTER_SCREEN.name) **/ },
                shape = MaterialTheme.shapes.small,
                modifier = Modifier.padding(start = dimensionResource(R.dimen.small))
            ) { Text("Register") }
        }

        /**
         * if user is authenticated, navigate to home screen
         */
        navigateToHomeScreen(uiState, navController)
    }
}

private fun navigateToHomeScreen(
    uiState: LoginScreenState,
    navController: NavHostController
) {
    if (uiState.isAuthenticated) navController.navigate(route = Destinations.HOME.route)
}