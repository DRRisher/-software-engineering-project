package com.example.safebankmobile.view

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.drawerlayout.widget.DrawerLayout
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.safebankmobile.R
import com.example.safebankmobile.viewmodel.MainViewModel
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var viewModel: MainViewModel
    private lateinit var drawerLayout: DrawerLayout
    private lateinit var accountAdapter: AccountAdapter
    private lateinit var transactionAdapter: TransactionAdapter

    private var userEmail: String = ""
    private var selectedAccountId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        userEmail = intent.getStringExtra("user_email") ?: ""
        viewModel = ViewModelProvider(this, ViewModelProvider.AndroidViewModelFactory.getInstance(application)).get(MainViewModel::class.java)

        // --- Bind Views ---
        drawerLayout = findViewById(R.id.drawerLayout)
        val menuFab = findViewById<FloatingActionButton>(R.id.menuFab)
        val userEmailText = findViewById<TextView>(R.id.userEmailTextView)
        val accountsRv = findViewById<RecyclerView>(R.id.accountsRecyclerView)
        val transactionsRv = findViewById<RecyclerView>(R.id.transactionsRecyclerView)
        val noAccountsText = findViewById<TextView>(R.id.noAccountsText)
        val noTransactionsText = findViewById<TextView>(R.id.noTransactionsText)
        val selectHintText = findViewById<TextView>(R.id.selectAccountHintText)

        userEmailText.text = userEmail.ifEmpty { "Guest" }

        // --- Adapters ---
        accountAdapter = AccountAdapter(emptyList()) { account ->
            selectedAccountId = account.id
            selectHintText.visibility = View.GONE
            viewModel.loadTransactions(account.id)
        }
        transactionAdapter = TransactionAdapter(emptyList())

        accountsRv.layoutManager = LinearLayoutManager(this)
        accountsRv.adapter = accountAdapter
        accountsRv.isNestedScrollingEnabled = false

        transactionsRv.layoutManager = LinearLayoutManager(this)
        transactionsRv.adapter = transactionAdapter
        transactionsRv.isNestedScrollingEnabled = false

        // --- Observe LiveData ---
        viewModel.accounts.observe(this, Observer { accounts ->
            accountAdapter.updateData(accounts)
            noAccountsText.visibility = if (accounts.isEmpty()) View.VISIBLE else View.GONE
        })

        viewModel.transactions.observe(this, Observer { transactions ->
            transactionAdapter.updateData(transactions)
            noTransactionsText.visibility = if (transactions.isEmpty()) View.VISIBLE else View.GONE
        })

        // --- FAB ---
        menuFab.setOnClickListener { drawerLayout.openDrawer(Gravity.END) }

        // --- Drawer nav items ---
        findViewById<TextView>(R.id.navAddAccount).setOnClickListener {
            drawerLayout.closeDrawers()
            showAddAccountDialog()
        }
        findViewById<TextView>(R.id.navRemoveAccount).setOnClickListener {
            drawerLayout.closeDrawers()
            showRemoveAccountDialog()
        }
        findViewById<TextView>(R.id.navTransfer).setOnClickListener {
            drawerLayout.closeDrawers()
            showTransferDialog()
        }
        findViewById<TextView>(R.id.navAdminTools).setOnClickListener {
            drawerLayout.closeDrawers()
            showAdminToolsDialog()
        }
        findViewById<TextView>(R.id.navLogout).setOnClickListener {
            drawerLayout.closeDrawers()
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }

        viewModel.loadAccounts(userEmail)
    }

    // =========================================
    // Add Account Dialog
    // =========================================
    private fun showAddAccountDialog() {
        val accountTypes = arrayOf("Checking", "Savings")
        AlertDialog.Builder(this)
            .setTitle("Add Account — Select Type")
            .setItems(accountTypes) { _, which ->
                val type = accountTypes[which]
                viewModel.addAccount(userEmail, type)
                Toast.makeText(this, "$type account added!", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    // =========================================
    // Remove Account Dialog
    // =========================================
    private fun showRemoveAccountDialog() {
        val accounts = viewModel.accounts.value ?: emptyList()
        if (accounts.isEmpty()) {
            Toast.makeText(this, "You have no accounts to remove.", Toast.LENGTH_SHORT).show()
            return
        }
        val options = accounts.map { "Account #${it.id} (${it.type}) — $${String.format("%.2f", it.balance)}" }.toTypedArray()
        AlertDialog.Builder(this)
            .setTitle("Remove Account (balance must be \$0.00)")
            .setItems(options) { _, which ->
                val account = accounts[which]
                viewModel.removeAccount(userEmail, account.id) { result ->
                    if (result) {
                        Toast.makeText(this, "Account #${account.id} removed.", Toast.LENGTH_SHORT).show()
                        if (selectedAccountId == account.id) {
                            selectedAccountId = -1
                            transactionAdapter.updateData(emptyList())
                            findViewById<TextView>(R.id.selectAccountHintText).visibility = View.VISIBLE
                        }
                    } else {
                        Toast.makeText(this, "Cannot remove — balance must be \$0.00 first.", Toast.LENGTH_LONG).show()
                    }
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    // =========================================
    // Transfer Dialog
    // =========================================
    private fun showTransferDialog() {
        val accounts = viewModel.accounts.value ?: emptyList()
        if (accounts.size < 2) {
            Toast.makeText(this, "You need at least 2 accounts to transfer.", Toast.LENGTH_SHORT).show()
            return
        }
        val options = accounts.map { "Account #${it.id} (${it.type}) — $${String.format("%.2f", it.balance)}" }.toTypedArray()

        AlertDialog.Builder(this)
            .setTitle("Transfer FROM which account?")
            .setItems(options) { _, fromIndex ->
                val fromAccount = accounts[fromIndex]
                val toAccounts = accounts.filter { it.id != fromAccount.id }
                val toOptions = toAccounts.map { "Account #${it.id} (${it.type}) — $${String.format("%.2f", it.balance)}" }.toTypedArray()

                AlertDialog.Builder(this)
                    .setTitle("Transfer TO which account?")
                    .setItems(toOptions) { _, toIndex ->
                        val toAccount = toAccounts[toIndex]
                        val input = EditText(this)
                        input.hint = "Amount (e.g. 50.00)"
                        input.inputType = android.text.InputType.TYPE_CLASS_NUMBER or android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL
                        val container = LinearLayout(this)
                        container.setPadding(60, 16, 60, 0)
                        container.addView(input)

                        AlertDialog.Builder(this)
                            .setTitle("#${fromAccount.id} → #${toAccount.id}: Enter amount")
                            .setView(container)
                            .setPositiveButton("Transfer") { _, _ ->
                                val amount = input.text.toString().toDoubleOrNull()
                                if (amount == null || amount <= 0) {
                                    Toast.makeText(this, "Invalid amount.", Toast.LENGTH_SHORT).show()
                                    return@setPositiveButton
                                }
                                viewModel.transfer(fromAccount.id, toAccount.id, amount) { success ->
                                    if (success) {
                                        Toast.makeText(this, "Transferred $${"%.2f".format(amount)} from #${fromAccount.id} to #${toAccount.id}.", Toast.LENGTH_SHORT).show()
                                        if (selectedAccountId == fromAccount.id || selectedAccountId == toAccount.id) {
                                            viewModel.loadTransactions(selectedAccountId)
                                        }
                                    } else {
                                        Toast.makeText(this, "Transfer failed — insufficient funds.", Toast.LENGTH_LONG).show()
                                    }
                                }
                            }
                            .setNegativeButton("Cancel", null)
                            .show()
                    }
                    .setNegativeButton("Cancel", null)
                    .show()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    // =========================================
    // Admin Tools Dialog
    // =========================================
    private fun showAdminToolsDialog() {
        val actions = arrayOf("💰  Deposit into Account", "🏧  Withdraw from Account")
        AlertDialog.Builder(this)
            .setTitle("🔧 ADMIN TOOLS")
            .setItems(actions) { _, which ->
                when (which) {
                    0 -> showAdminAmountDialog(isDeposit = true)
                    1 -> showAdminAmountDialog(isDeposit = false)
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showAdminAmountDialog(isDeposit: Boolean) {
        val accounts = viewModel.accounts.value ?: emptyList()
        if (accounts.isEmpty()) {
            Toast.makeText(this, "No accounts exist yet.", Toast.LENGTH_SHORT).show()
            return
        }
        val options = accounts.map { "Account #${it.id} (${it.type}) — $${String.format("%.2f", it.balance)}" }.toTypedArray()
        val action = if (isDeposit) "Deposit into" else "Withdraw from"

        AlertDialog.Builder(this)
            .setTitle("$action which account?")
            .setItems(options) { _, which ->
                val account = accounts[which]
                val input = EditText(this)
                input.hint = "Amount (e.g. 100.00)"
                input.inputType = android.text.InputType.TYPE_CLASS_NUMBER or android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL
                val container = LinearLayout(this)
                container.setPadding(60, 16, 60, 0)
                container.addView(input)

                AlertDialog.Builder(this)
                    .setTitle("Enter amount")
                    .setView(container)
                    .setPositiveButton("Confirm") { _, _ ->
                        val amount = input.text.toString().toDoubleOrNull()
                        if (amount == null || amount <= 0) {
                            Toast.makeText(this, "Invalid amount.", Toast.LENGTH_SHORT).show()
                            return@setPositiveButton
                        }
                        if (isDeposit) {
                            viewModel.deposit(account.id, amount)
                            Toast.makeText(this, "Deposited $${"%.2f".format(amount)} into #${account.id}.", Toast.LENGTH_SHORT).show()
                        } else {
                            viewModel.withdraw(account.id, amount) { success ->
                                if (success) {
                                    Toast.makeText(this, "Withdrew $${"%.2f".format(amount)} from #${account.id}.", Toast.LENGTH_SHORT).show()
                                } else {
                                    Toast.makeText(this, "Insufficient funds in Account #${account.id}.", Toast.LENGTH_LONG).show()
                                }
                            }
                        }
                        if (selectedAccountId == account.id) {
                            viewModel.loadTransactions(account.id)
                        }
                    }
                    .setNegativeButton("Cancel", null)
                    .show()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
}