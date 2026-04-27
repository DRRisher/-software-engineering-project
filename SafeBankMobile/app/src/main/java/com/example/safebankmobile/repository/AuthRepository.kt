package com.example.safebankmobile.repository

import com.example.safebankmobile.model.User

class AuthRepository {

    fun login(user: User): Boolean {
        return user.email == "test@test.com" && user.password == "1234"
    }
}