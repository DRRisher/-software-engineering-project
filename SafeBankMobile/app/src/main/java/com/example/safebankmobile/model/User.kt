package com.example.safebankmobile.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class User(
    val uname: String,
    @PrimaryKey val email: String,
    val password: String
)