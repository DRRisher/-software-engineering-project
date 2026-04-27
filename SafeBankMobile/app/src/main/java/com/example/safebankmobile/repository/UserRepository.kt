package com.example.safebankmobile.repository

import android.content.Context
import com.example.safebankmobile.database.SafeBankDatabase
import com.example.safebankmobile.model.Account
import com.example.safebankmobile.model.Transaction
import com.example.safebankmobile.model.User

class UserRepository(context: Context) {

    private val db = SafeBankDatabase.getDatabase(context)
    private val userDao = db.userDao()
    private val accountDao = db.accountDao()
    private val transactionDao = db.transactionDao()

    fun loginUser(user: User): Boolean {
        // Allow login by email OR username
        val byEmail = userDao.findByEmailAndPassword(user.email, user.password)
        val byUsername = if (user.uname.isNotEmpty())
            userDao.findByUsernameAndPassword(user.uname, user.password) else null
        return byEmail != null || byUsername != null
    }

    fun registerUser(user: User): Boolean {
        // Prevent duplicate emails
        if (userDao.findByEmail(user.email) != null) return false
        userDao.insertUser(user)
        // Create a default Checking account on registration
        accountDao.insertAccount(
            Account(userEmail = user.email, type = "Checking", balance = 0.0)
        )
        return true
    }

    fun getAccounts(email: String): List<Account> {
        return accountDao.getAccountsForUser(email)
    }

    fun ADMINdeposit(accountId: Int, amount: Double) {
        val account = accountDao.getAccountById(accountId) ?: return
        account.balance += amount
        accountDao.updateAccount(account)
        transactionDao.insertTransaction(
            Transaction(
                accountId = accountId,
                type = "Deposit",
                amount = amount,
                timestamp = System.currentTimeMillis()
            )
        )
    }

    fun ADMINwithdraw(accountId: Int, amount: Double): Boolean {
        val account = accountDao.getAccountById(accountId) ?: return false
        if (account.balance >= amount) {
            account.balance -= amount
            accountDao.updateAccount(account)
            transactionDao.insertTransaction(
                Transaction(
                    accountId = accountId,
                    type = "Withdraw",
                    amount = amount,
                    timestamp = System.currentTimeMillis()
                )
            )
            return true
        }
        return false
    }

    fun getTransactions(accountId: Int): List<Transaction> {
        return transactionDao.getTransactionsForAccount(accountId)
    }

    fun addAccount(user: User, type: String): Boolean {
        accountDao.insertAccount(
            Account(userEmail = user.email, type = type, balance = 0.0)
        )
        return true
    }

    fun removeAccount(user: User, accountId: Int): Boolean {
        val account = accountDao.getAccountById(accountId) ?: return false
        if (account.balance == 0.0) {
            accountDao.deleteAccount(account)
            return true
        }
        return false
    }

    fun transfer(fromAccountId: Int, toAccountId: Int, amount: Double): Boolean {
        val from = accountDao.getAccountById(fromAccountId) ?: return false
        val to = accountDao.getAccountById(toAccountId) ?: return false
        if (from.balance >= amount) {
            from.balance -= amount
            to.balance += amount
            accountDao.updateAccount(from)
            accountDao.updateAccount(to)
            val now = System.currentTimeMillis()
            transactionDao.insertTransaction(
                Transaction(accountId = fromAccountId, type = "Transfer Out → #$toAccountId", amount = amount, timestamp = now)
            )
            transactionDao.insertTransaction(
                Transaction(accountId = toAccountId, type = "Transfer In ← #$fromAccountId", amount = amount, timestamp = now)
            )
            return true
        }
        return false
    }
}
