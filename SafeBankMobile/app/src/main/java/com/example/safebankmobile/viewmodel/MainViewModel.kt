package com.example.safebankmobile.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.safebankmobile.model.Account
import com.example.safebankmobile.model.Transaction
import com.example.safebankmobile.model.User
import com.example.safebankmobile.repository.UserRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = UserRepository(application)

    private val _accounts = MutableLiveData<List<Account>>()
    val accounts: LiveData<List<Account>> = _accounts

    private val _transactions = MutableLiveData<List<Transaction>>()
    val transactions: LiveData<List<Transaction>> = _transactions

    private var currentUserEmail: String = ""

    fun loadAccounts(email: String) {
        currentUserEmail = email
        viewModelScope.launch {
            val data = withContext(Dispatchers.IO) { repository.getAccounts(email) }
            _accounts.value = data
        }
    }

    fun loadTransactions(accountId: Int) {
        viewModelScope.launch {
            val data = withContext(Dispatchers.IO) { repository.getTransactions(accountId) }
            _transactions.value = data
        }
    }

    fun addAccount(email: String, type: String) {
        viewModelScope.launch {
            val user = User(email = email, password = "", uname = "")
            withContext(Dispatchers.IO) { repository.addAccount(user, type) }
            loadAccounts(email)
        }
    }

    fun removeAccount(email: String, accountId: Int, onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            val user = User(email = email, password = "", uname = "")
            val result = withContext(Dispatchers.IO) { repository.removeAccount(user, accountId) }
            if (result) loadAccounts(email)
            onResult(result)
        }
    }

    fun deposit(accountId: Int, amount: Double) {
        viewModelScope.launch {
            withContext(Dispatchers.IO) { repository.ADMINdeposit(accountId, amount) }
            loadAccounts(currentUserEmail)
            loadTransactions(accountId)
        }
    }

    fun withdraw(accountId: Int, amount: Double, onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            val result = withContext(Dispatchers.IO) { repository.ADMINwithdraw(accountId, amount) }
            if (result) {
                loadAccounts(currentUserEmail)
                loadTransactions(accountId)
            }
            onResult(result)
        }
    }

    fun transfer(fromAccountId: Int, toAccountId: Int, amount: Double, onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            val result = withContext(Dispatchers.IO) {
                repository.transfer(fromAccountId, toAccountId, amount)
            }
            if (result) {
                loadAccounts(currentUserEmail)
                loadTransactions(fromAccountId)
            }
            onResult(result)
        }
    }
}
