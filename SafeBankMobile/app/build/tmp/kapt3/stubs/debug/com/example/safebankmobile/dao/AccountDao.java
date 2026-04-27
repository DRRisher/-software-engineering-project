package com.example.safebankmobile.dao;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\'J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH\'J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\u0006\u0010\u000b\u001a\u00020\fH\'J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u0005H\'J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\'\u00a8\u0006\u0010"}, d2 = {"Lcom/example/safebankmobile/dao/AccountDao;", "", "deleteAccount", "", "account", "Lcom/example/safebankmobile/model/Account;", "getAccountById", "accountId", "", "getAccountsForUser", "", "email", "", "insertAccount", "", "updateAccount", "app_debug"})
@androidx.room.Dao()
public abstract interface AccountDao {
    
    @androidx.room.Insert()
    public abstract long insertAccount(@org.jetbrains.annotations.NotNull()
    com.example.safebankmobile.model.Account account);
    
    @androidx.room.Update()
    public abstract void updateAccount(@org.jetbrains.annotations.NotNull()
    com.example.safebankmobile.model.Account account);
    
    @androidx.room.Delete()
    public abstract void deleteAccount(@org.jetbrains.annotations.NotNull()
    com.example.safebankmobile.model.Account account);
    
    @androidx.room.Query(value = "SELECT * FROM accounts WHERE userEmail = :email")
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.List<com.example.safebankmobile.model.Account> getAccountsForUser(@org.jetbrains.annotations.NotNull()
    java.lang.String email);
    
    @androidx.room.Query(value = "SELECT * FROM accounts WHERE id = :accountId LIMIT 1")
    @org.jetbrains.annotations.Nullable()
    public abstract com.example.safebankmobile.model.Account getAccountById(int accountId);
}