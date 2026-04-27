package com.example.safebankmobile.repository;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u0016\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u001d\u001a\u00020\u0019J\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001b2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010 \u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010!\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0017J\u0016\u0010\"\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u0010J\u001e\u0010#\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u00102\u0006\u0010%\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006&"}, d2 = {"Lcom/example/safebankmobile/repository/UserRepository;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "accountDao", "Lcom/example/safebankmobile/dao/AccountDao;", "db", "Lcom/example/safebankmobile/database/SafeBankDatabase;", "transactionDao", "Lcom/example/safebankmobile/dao/TransactionDao;", "userDao", "Lcom/example/safebankmobile/dao/UserDao;", "ADMINdeposit", "", "accountId", "", "amount", "", "ADMINwithdraw", "", "addAccount", "user", "Lcom/example/safebankmobile/model/User;", "type", "", "getAccounts", "", "Lcom/example/safebankmobile/model/Account;", "email", "getTransactions", "Lcom/example/safebankmobile/model/Transaction;", "loginUser", "registerUser", "removeAccount", "transfer", "fromAccountId", "toAccountId", "app_debug"})
public final class UserRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.example.safebankmobile.database.SafeBankDatabase db = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.safebankmobile.dao.UserDao userDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.safebankmobile.dao.AccountDao accountDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.safebankmobile.dao.TransactionDao transactionDao = null;
    
    public UserRepository(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    public final boolean loginUser(@org.jetbrains.annotations.NotNull()
    com.example.safebankmobile.model.User user) {
        return false;
    }
    
    public final boolean registerUser(@org.jetbrains.annotations.NotNull()
    com.example.safebankmobile.model.User user) {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.example.safebankmobile.model.Account> getAccounts(@org.jetbrains.annotations.NotNull()
    java.lang.String email) {
        return null;
    }
    
    public final void ADMINdeposit(int accountId, double amount) {
    }
    
    public final boolean ADMINwithdraw(int accountId, double amount) {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.example.safebankmobile.model.Transaction> getTransactions(int accountId) {
        return null;
    }
    
    public final boolean addAccount(@org.jetbrains.annotations.NotNull()
    com.example.safebankmobile.model.User user, @org.jetbrains.annotations.NotNull()
    java.lang.String type) {
        return false;
    }
    
    public final boolean removeAccount(@org.jetbrains.annotations.NotNull()
    com.example.safebankmobile.model.User user, int accountId) {
        return false;
    }
    
    public final boolean transfer(int fromAccountId, int toAccountId, double amount) {
        return false;
    }
}