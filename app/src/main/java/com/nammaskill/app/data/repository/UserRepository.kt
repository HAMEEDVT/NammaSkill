package com.nammaskill.app.data.repository

import com.nammaskill.app.data.local.UserDao
import com.nammaskill.app.data.local.UserEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class UserRepository @Inject constructor(
    private val userDao: UserDao
) {
    val currentUser: Flow<UserEntity?> = userDao.observeLoggedInUser()

    suspend fun registerUser(user: UserEntity) {
        userDao.logoutAllUsers()
        userDao.insertUser(user.copy(isLoggedIn = true))
    }

    suspend fun loginUser(email: String, password: String): UserEntity? {
        val user = userDao.getUserByEmail(email)
        if (user != null && user.password == password) {
            userDao.logoutAllUsers()
            val loggedInUser = user.copy(isLoggedIn = true)
            userDao.insertUser(loggedInUser)
            return loggedInUser
        }
        return null
    }

    suspend fun getLoggedInUser(): UserEntity? {
        return userDao.getLoggedInUser()
    }

    suspend fun logout() {
        userDao.logoutAllUsers()
    }

    suspend fun updatePassword(email: String, newPassword: String) {
        userDao.updatePassword(email, newPassword)
    }

    suspend fun generateOtpForUser(email: String): UserEntity? {
        val user = userDao.getUserByEmail(email) ?: return null
        val otp = (100000..999999).random().toString()
        val updatedUser = user.copy(otp = otp)
        userDao.insertUser(updatedUser)
        return updatedUser
    }

    suspend fun verifyOtp(email: String, otp: String): Boolean {
        val user = userDao.getUserByEmail(email) ?: return false
        return user.otp == otp
    }
}
