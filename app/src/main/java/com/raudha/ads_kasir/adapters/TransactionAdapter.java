package com.raudha.ads_kasir.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.raudha.ads_kasir.R;
import com.raudha.ads_kasir.models.Transaction;

import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;

public class TransactionAdapter extends RecyclerView.Adapter<TransactionAdapter.TransactionViewHolder> {
    private List<Transaction> transactionList;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Transaction transaction);
    }

    public TransactionAdapter(List<Transaction> transactionList, OnItemClickListener listener) {
        this.transactionList = transactionList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public TransactionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_transaction, parent, false);
        return new TransactionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TransactionViewHolder holder, int position) {
        Transaction transaction = transactionList.get(position);

        holder.tvInvoiceNumber.setText(transaction.getInvoiceNumber());

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault());
        holder.tvTransactionDate.setText(sdf.format(transaction.getTransactionDate()));

        NumberFormat format = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
        holder.tvTotalAmount.setText(format.format(transaction.getTotalAmount()));

        holder.tvPaymentMethod.setText(transaction.getPaymentMethod());
        holder.tvStatus.setText(transaction.getStatus());

        // Set warna status
        if ("Selesai".equals(transaction.getStatus())) {
            holder.tvStatus.setTextColor(0xFF4CAF50);
            holder.tvStatus.setBackgroundColor(0xFFE8F5E9);
        } else if ("Pending".equals(transaction.getStatus())) {
            holder.tvStatus.setTextColor(0xFFFF9800);
            holder.tvStatus.setBackgroundColor(0xFFFFF3E0);
        } else {
            holder.tvStatus.setTextColor(0xFFF44336);
            holder.tvStatus.setBackgroundColor(0xFFFFEBEE);
        }

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(transaction);
            }
        });
    }

    @Override
    public int getItemCount() {
        return transactionList != null ? transactionList.size() : 0;
    }

    public void updateData(List<Transaction> newList) {
        this.transactionList = newList;
        notifyDataSetChanged();
    }

    static class TransactionViewHolder extends RecyclerView.ViewHolder {
        TextView tvInvoiceNumber, tvTransactionDate, tvTotalAmount, tvPaymentMethod, tvStatus;

        TransactionViewHolder(@NonNull View itemView) {
            super(itemView);
            tvInvoiceNumber = itemView.findViewById(R.id.tvInvoiceNumber);
            tvTransactionDate = itemView.findViewById(R.id.tvTransactionDate);
            tvTotalAmount = itemView.findViewById(R.id.tvTotalAmount);
            tvPaymentMethod = itemView.findViewById(R.id.tvPaymentMethod);
            tvStatus = itemView.findViewById(R.id.tvStatus);
        }
    }
}