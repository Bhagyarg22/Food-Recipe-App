package com.example.ecommerce.Repo

class UserRepository(private val userDao: UserDao) {
    suspend fun register(user: User) = userDao.insertUser(user)
    suspend fun login(email: String, password: String) = userDao.login(email, password)
    suspend fun getUserByEmail(email: String) = userDao.getUserByEmail(email)
}