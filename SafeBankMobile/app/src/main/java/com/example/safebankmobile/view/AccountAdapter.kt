package com.example.safebankmobile.view

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.safebankmobile.R
import com.example.safebankmobile.model.Account

class AccountAdapter(
    private var accounts: List<Account>,
    private val onAccountClick: (Account) -> Unit
) : RecyclerView.Adapter<AccountAdapter.AccountViewHolder>() {

    class AccountViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val typeText: TextView = view.findViewById(R.id.accountTypeTextView)
        val idText: TextView = view.findViewById(R.id.accountIdTextView)
        val balanceText: TextView = view.findViewById(R.id.accountBalanceTextView)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AccountViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_account, parent, false)
        return AccountViewHolder(view)
    }

    override fun onBindViewHolder(holder: AccountViewHolder, position: Int) {
        val account = accounts[position]
        holder.typeText.text = account.type
        holder.idText.text = "Account #${account.id}"
        holder.balanceText.text = "$ ${String.format("%.2f", account.balance)}"

        holder.itemView.setOnClickListener {
            onAccountClick(account)
        }
    }

    override fun getItemCount() = accounts.size

    fun updateData(newAccounts: List<Account>) {
        accounts = newAccounts
        notifyDataSetChanged()
    }
}
