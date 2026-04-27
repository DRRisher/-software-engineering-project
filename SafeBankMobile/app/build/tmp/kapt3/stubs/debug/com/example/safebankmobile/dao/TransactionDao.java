package com.example.safebankmobile.dao;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\'J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004H\'\u00a8\u0006\n"}, d2 = {"Lcom/example/safebankmobile/dao/TransactionDao;", "", "getTransactionsForAccount", "", "Lcom/example/safebankmobile/model/Transaction;", "accountId", "", "insertTransaction", "", "transaction", "app_debug"})
@androidx.room.Dao()
public abstract interface TransactionDao {
    
    @androidx.room.Insert()
    public abstract void insertTransaction(@org.jetbrains.annotations.NotNull()
    com.example.safebankmobile.model.Transaction transaction);
    
    @androidx.room.Query(value = "SELECT * FROM transactions WHERE accountId = :accountId ORDER BY timestamp DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.List<com.example.safebankmobile.model.Transaction> getTransactionsForAccount(int accountId);
}