package com.example.ecommerce

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ecommerce.Authentication.SignInScreen
import com.example.ecommerce.Authentication.SignUpScreen
import com.example.ecommerce.Utils.Routes
import com.example.ecommerce.ViewModel.AuthViewModel
import com.example.ecommerce.ViewModel.AuthViewModelFactory


@Composable
fun AppNavHost(startDestination: String = Routes.Splash) {
    val navController = rememberNavController()
    val context = LocalContext.current
    val factory = remember { AuthViewModelFactory(context) }
    val authViewModel: AuthViewModel = viewModel(factory = factory)

        NavHost(navController = navController, startDestination = startDestination) {
        composable(Routes.Splash) {
            SplashScreen(
                onClick = {
                    navController.navigate(Routes.SignIn) {
                        popUpTo(Routes.Splash) { inclusive = true }
                    }
                }
            )
        }

        composable(Routes.SignIn) {
            SignInScreen(
                onSignInClick = { navController.navigate(Routes.SignUp) },
                viewModel = authViewModel,
                navToDashboard = {
                    navController.navigate(Routes.Dashboard) {
                        popUpTo(Routes.SignIn) { inclusive = true }
                    }
                })

        }

        composable(Routes.SignUp) {
            SignUpScreen(
                onSignUpClick = {
                    navController.popBackStack() },

                viewModel = authViewModel
            )
        }
        composable(Routes.Dashboard) {
                DashboardScreen()
            }
    }
}