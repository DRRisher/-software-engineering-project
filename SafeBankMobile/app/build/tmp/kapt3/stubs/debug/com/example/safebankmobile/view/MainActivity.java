package com.example.safebankmobile.view;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0014J\b\u0010\u0013\u001a\u00020\u0010H\u0002J\u0010\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\b\u0010\u0017\u001a\u00020\u0010H\u0002J\b\u0010\u0018\u001a\u00020\u0010H\u0002J\b\u0010\u0019\u001a\u00020\u0010H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001a"}, d2 = {"Lcom/example/safebankmobile/view/MainActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "accountAdapter", "Lcom/example/safebankmobile/view/AccountAdapter;", "drawerLayout", "Landroidx/drawerlayout/widget/DrawerLayout;", "selectedAccountId", "", "transactionAdapter", "Lcom/example/safebankmobile/view/TransactionAdapter;", "userEmail", "", "viewModel", "Lcom/example/safebankmobile/viewmodel/MainViewModel;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "showAddAccountDialog", "showAdminAmountDialog", "isDeposit", "", "showAdminToolsDialog", "showRemoveAccountDialog", "showTransferDialog", "app_debug"})
public final class MainActivity extends androidx.appcompat.app.AppCompatActivity {
    private com.example.safebankmobile.viewmodel.MainViewModel viewModel;
    private androidx.drawerlayout.widget.DrawerLayout drawerLayout;
    private com.example.safebankmobile.view.AccountAdapter accountAdapter;
    private com.example.safebankmobile.view.TransactionAdapter transactionAdapter;
    @org.jetbrains.annotations.NotNull()
    private java.lang.String userEmail = "";
    private int selectedAccountId = -1;
    
    public MainActivity() {
        super();
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void showAddAccountDialog() {
    }
    
    private final void showRemoveAccountDialog() {
    }
    
    private final void showTransferDialog() {
    }
    
    private final void showAdminToolsDialog() {
    }
    
    private final void showAdminAmountDialog(boolean isDeposit) {
    }
}