package com.example.safebankmobile.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.safebankmobile.model.Transaction

@Dao
interface TransactionDao {

    @Insert
    fun insertTransaction(transaction: Transaction)

    @Query("SELECT * FROM transactions WHERE accountId = :accountId ORDER BY timestamp DESC")
    fun getTransactionsForAccount(accountId: Int): List<Transaction>
}
