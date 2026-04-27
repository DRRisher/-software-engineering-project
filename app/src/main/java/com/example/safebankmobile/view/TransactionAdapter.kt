package com.example.safebankmobile.view

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.safebankmobile.R
import com.example.safebankmobile.model.Transaction
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class TransactionAdapter(
    private var transactions: List<Transaction>
) : RecyclerView.Adapter<TransactionAdapter.TransactionViewHolder>() {

    class TransactionViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val typeText: TextView = view.findViewById(R.id.transactionTypeTextView)
        val dateText: TextView = view.findViewById(R.id.transactionDateTextView)
        val amountText: TextView = view.findViewById(R.id.transactionAmountTextView)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TransactionViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_transaction, parent, false)
        return TransactionViewHolder(view)
    }

    override fun onBindViewHolder(holder: TransactionViewHolder, position: Int) {
        val transaction = transactions[position]
        holder.typeText.text = transaction.type
        
        val sdf = SimpleDateFormat("MMM dd, HH:mm", Locale.getDefault())
        holder.dateText.text = sdf.format(Date(transaction.timestamp))
        
        if (transaction.type.equals("Deposit", ignoreCase = true)) {
            holder.amountText.text = "+$${String.format("%.2f", transaction.amount)}"
            holder.amountText.setTextColor(holder.itemView.context.resources.getColor(android.R.color.holo_green_dark))
        } else {
            holder.amountText.text = "-$${String.format("%.2f", transaction.amount)}"
            holder.amountText.setTextColor(holder.itemView.context.resources.getColor(android.R.color.holo_red_dark))
        }
    }

    override fun getItemCount() = transactions.size

    fun updateData(newTransactions: List<Transaction>) {
        // Reverse so newest transactions show at the top
        transactions = newTransactions.reversed()
        notifyDataSetChanged()
    }
}
