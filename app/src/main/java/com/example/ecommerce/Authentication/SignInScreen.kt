package com.example.ecommerce.Authentication

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ecommerce.Utils.CustomButton
import com.example.ecommerce.Utils.EmailInputField
import com.example.ecommerce.Utils.PasswordInputField
import com.example.ecommerce.ViewModel.AuthViewModel


@Composable
fun SignInScreen(onSignInClick: () -> Unit,
                 navToDashboard: () -> Unit,
                 viewModel: AuthViewModel) {

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val loginMsg by viewModel.loginResult
    val isLoading by viewModel.isLoading

    LaunchedEffect(loginMsg) {
        if (loginMsg == "Login Successful") {
            navToDashboard()
            viewModel.loginResult.value = null
        }
    }
    Box(
        modifier = Modifier
            .fillMaxSize()

    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 30.dp),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.Start
        ) {
            // Title
            Text(
                text = "Hello,",
                style = MaterialTheme.typography.headlineLarge,
                modifier = Modifier.padding(top = 94.dp)
            )

            // Subtitle
            Text(
                text = "Welcome Back!",
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(top = 8.dp)
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Email Field

            EmailInputField(
                email = email,
                onEmailChange = { email = it },
                labelText = "Email",
                placeholderText = "you@example.com"
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Password Field

            PasswordInputField(
                password = password,
                onPasswordChange = { password = it },
                labelText = "Password",
                placeholderText = "Enter your password"
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Forgot Password
            Text(
                text = "Forgot Password?",
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFFFF9C00),
                modifier = Modifier
                    .padding(top = 20.dp, start = 10.dp)
                    .align(Alignment.Start)
                    .clickable { /* handle forgot password */ }
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Sign In Button
            CustomButton(
                text = "Sign In",
                onClick = { viewModel.login(email, password) },
                modifier = Modifier
                    .fillMaxWidth(),
                backgroundColor = Color(0xFF129575),
                cornerRadius = 16.dp,
                height = 60.dp
            )

            loginMsg?.let {
                Text(it, color = if (it.contains("Successful")) Color.Green else Color.Red)
            }

            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Don’t have an account? ",
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = "Sign up",
                    style = MaterialTheme.typography.bodyMedium.copy(color = Color(0xFFFF9C00)),
                    modifier = Modifier.clickable {
                        onSignInClick()
                        // Handle navigation to Sign Up screen

                    }
                )
            }
        }
        if (isLoading) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.3f)),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }
    }
}
/*@Composable
fun SigninUI() {
    SignInScreen(onSignInClick = {
        // Navigate to next screen or perform action
    })
}*/


@Preview(showBackground = true)
@Composable
fun PreviewSigninScreen() {
   // SigninUI()
}
