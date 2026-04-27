package com.example.safebankmobile.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.safebankmobile.model.User
import com.example.safebankmobile.repository.UserRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class LoginViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = UserRepository(application)
    val loginResult = MutableLiveData<Boolean>()

    fun login(usernameOrEmail: String, password: String) {
        viewModelScope.launch {
            // Pass the input as both uname and email so loginUser can check either
            val user = User(uname = usernameOrEmail, email = usernameOrEmail, password = password)
            val result = withContext(Dispatchers.IO) { repository.loginUser(user) }
            loginResult.postValue(result)
        }
    }
}