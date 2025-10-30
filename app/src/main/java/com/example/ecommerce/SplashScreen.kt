package com.example.ecommerce

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ecommerce.Utils.CustomButton

@Composable
fun SplashScreen(onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
    ) {
        // Background Image
        Image(
            painter = painterResource(id = R.drawable.splash_screen), // Replace with your image
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    top = 104.dp,
                    start = 16.dp,
                    end = 16.dp,
                    bottom = 32.dp
                ),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = R.drawable.app_logo),
                contentDescription = "100K+ Premium Recipe",
                modifier = Modifier.size(100.dp)
            )
            Spacer(modifier = Modifier.height(14.dp))
            Text(
                text = "100K+ Premium Recipe",
                style = MaterialTheme.typography.titleMedium,
                color = Color.White
            )
        }

        // Content: Text + Button
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Bottom,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Centered Text
            Text(
                text = "Get\nCooking",
                style = MaterialTheme.typography.displayLarge,
                color = Color.White,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(20.dp))
            Text(
                text = "Simple way to find Tasty Recipe",
                style = MaterialTheme.typography.bodyLarge,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(24.dp))


            CustomButton(
                text = "Start Cooking",
                onClick = onClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 50.dp, end = 50.dp, top = 64.dp ,bottom = 100.dp),
                backgroundColor = Color(0xFF129575),
                cornerRadius = 16.dp,
                height = 56.dp
            )
        }
    }
}


@Composable
fun APPUI() {
    SplashScreen(onClick = {
        // Navigate to next screen or perform action
    })
}


@Preview(showBackground = true)
@Composable
fun PreviewSplashScreen() {
    APPUI()
}