package com.example.ecommerce.Authentication

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ecommerce.Utils.CustomButton
import com.example.ecommerce.Utils.EmailInputField
import com.example.ecommerce.Utils.PasswordInputField
import com.example.ecommerce.Utils.RoundedCheckbox
import com.example.ecommerce.ViewModel.AuthViewModel

@Composable

fun SignUpScreen(onSignUpClick: () -> Unit,viewModel: AuthViewModel) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var acceptedTerms by remember { mutableStateOf(false) }
    val signupMsg by viewModel.signupResult
    val isLoading by viewModel.isLoading

    LaunchedEffect(signupMsg) {
        if (signupMsg == "Signup Successful") {
            // Navigate back to login
            onSignUpClick()
            // Optional: reset the message so it doesn't trigger again
            viewModel.signupResult.value = null
        }
    }
    Box(
        modifier = Modifier
            .fillMaxSize()

    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 30.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.Start
        ) {
            // Title
            Text(
                text = "Create an account",
                style = MaterialTheme.typography.headlineLarge,
                modifier = Modifier.padding(top = 54.dp)
            )

            // Subtitle
            Text(
                text = "Let’s help you set up your account, \n" +
                        "it won’t take long.",
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(top = 8.dp)
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Name Field
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Name") },
                placeholder = { Text("Enter your name") },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Email Field
            EmailInputField(
                email = email,
                onEmailChange = { email = it },
                labelText = "Email",
                placeholderText = "you@example.com"
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Password Field
            PasswordInputField(
                password = password,
                onPasswordChange = { password = it },
                labelText = "Password",
                placeholderText = "Enter your password"
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Confirm Password Field
            OutlinedTextField(
                value = confirmPassword,
                onValueChange = { confirmPassword = it },
                label = { Text("Confirm Password") },
                placeholder = { Text("Re-enter your password") },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Terms & Conditions Checkbox
            RoundedCheckbox(
                checked = acceptedTerms,
                onCheckedChange = { acceptedTerms = it },
                label = "Accept Terms & Conditions"
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Sign Up Button
            CustomButton(
                text = "Sign Up",
                onClick = {
                    viewModel.signup(
                        name,
                        email,
                        password,
                        confirmPassword,
                        acceptedTerms
                    )
                },
                modifier = Modifier
                    .fillMaxWidth(),
                backgroundColor = Color(0xFF129575),
                cornerRadius = 16.dp,
                height = 60.dp
            )

            signupMsg?.let {
                Text(it, color = if (it.contains("Successful")) Color.Green else Color.Red)
            }

            Spacer(Modifier.height(8.dp))
            TextButton(onClick = onSignUpClick) {
                Text("Already have an account? Login")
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

@Composable
fun SignUpUI() {
    /*SignUpScreen(onSignUpClick = {
        // Navigate to next screen or perform action
    })*/
}


@Preview(showBackground = true)
@Composable
fun PreviewSignUpUIScreen() {
    SignUpUI()
}