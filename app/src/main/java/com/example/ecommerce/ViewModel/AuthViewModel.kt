package com.example.ecommerce.ViewModel

import android.app.Application
import android.content.Context
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ecommerce.Repo.AppDatabase
import com.example.ecommerce.Repo.User
import com.example.ecommerce.Repo.UserRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class AuthViewModel(context: Context) : ViewModel() {

    private val repo: UserRepository

    init {
        val db = AppDatabase.getDatabase(context)
        repo = UserRepository(db.userDao())
    }

    var loginResult = mutableStateOf<String?>(null)
    var signupResult = mutableStateOf<String?>(null)
    var isLoading = mutableStateOf(false)

    fun login(email: String, password: String) {
        viewModelScope.launch {
            isLoading.value = true  // start loading
            delay(500)
            val user = repo.login(email, password)
            loginResult.value = if (user != null) "Login Successful" else "Invalid credentials"
            isLoading.value = false
        }
    }

    fun signup(name: String, email: String, password: String, confirmPassword: String, termsAccepted: Boolean) {
        viewModelScope.launch {
            isLoading.value = true  // start loading
            delay(500)
            when {
                !termsAccepted -> signupResult.value = "Please accept Terms & Conditions"
                password != confirmPassword -> signupResult.value = "Passwords do not match"
                repo.getUserByEmail(email) != null -> signupResult.value = "User already exists"
                else -> {
                    repo.register(User(name = name, email = email, password = password))
                    signupResult.value = "Signup Successful"
                }
            }
            isLoading.value = false
        }
    }
}