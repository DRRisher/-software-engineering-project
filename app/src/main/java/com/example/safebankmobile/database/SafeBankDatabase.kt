package com.example.safebankmobile.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.safebankmobile.dao.AccountDao
import com.example.safebankmobile.dao.TransactionDao
import com.example.safebankmobile.dao.UserDao
import com.example.safebankmobile.model.Account
import com.example.safebankmobile.model.Transaction
import com.example.safebankmobile.model.User

@Database(
    entities = [User::class, Account::class, Transaction::class],
    version = 1,
    exportSchema = false
)
abstract class SafeBankDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao
    abstract fun accountDao(): AccountDao
    abstract fun transactionDao(): TransactionDao

    companion object {
        // @Volatile means every thread always sees the latest value
        @Volatile
        private var INSTANCE: SafeBankDatabase? = null

        fun getDatabase(context: Context): SafeBankDatabase {
            // Only create one instance — reuse it for all future calls
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    SafeBankDatabase::class.java,
                    "safebank_database"
                ).fallbackToDestructiveMigration()
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
