package com.example.safebankmobile.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.safebankmobile.model.Account

@Dao
interface AccountDao {

    @Insert
    fun insertAccount(account: Account): Long

    @Update
    fun updateAccount(account: Account)

    @Delete
    fun deleteAccount(account: Account)

    @Query("SELECT * FROM accounts WHERE userEmail = :email")
    fun getAccountsForUser(email: String): List<Account>

    @Query("SELECT * FROM accounts WHERE id = :accountId LIMIT 1")
    fun getAccountById(accountId: Int): Account?
}
