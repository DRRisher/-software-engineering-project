package com.example.safebankmobile.dao;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\'J\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\'J\u001a\u0010\b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\'J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0003H\'\u00a8\u0006\r"}, d2 = {"Lcom/example/safebankmobile/dao/UserDao;", "", "findByEmail", "Lcom/example/safebankmobile/model/User;", "email", "", "findByEmailAndPassword", "password", "findByUsernameAndPassword", "uname", "insertUser", "", "user", "app_debug"})
@androidx.room.Dao()
public abstract interface UserDao {
    
    @androidx.room.Insert(onConflict = androidx.room.OnConflictStrategy.ABORT)
    public abstract void insertUser(@org.jetbrains.annotations.NotNull()
    com.example.safebankmobile.model.User user);
    
    @androidx.room.Query(value = "SELECT * FROM users WHERE email = :email AND password = :password LIMIT 1")
    @org.jetbrains.annotations.Nullable()
    public abstract com.example.safebankmobile.model.User findByEmailAndPassword(@org.jetbrains.annotations.NotNull()
    java.lang.String email, @org.jetbrains.annotations.NotNull()
    java.lang.String password);
    
    @androidx.room.Query(value = "SELECT * FROM users WHERE uname = :uname AND password = :password LIMIT 1")
    @org.jetbrains.annotations.Nullable()
    public abstract com.example.safebankmobile.model.User findByUsernameAndPassword(@org.jetbrains.annotations.NotNull()
    java.lang.String uname, @org.jetbrains.annotations.NotNull()
    java.lang.String password);
    
    @androidx.room.Query(value = "SELECT * FROM users WHERE email = :email LIMIT 1")
    @org.jetbrains.annotations.Nullable()
    public abstract com.example.safebankmobile.model.User findByEmail(@org.jetbrains.annotations.NotNull()
    java.lang.String email);
}