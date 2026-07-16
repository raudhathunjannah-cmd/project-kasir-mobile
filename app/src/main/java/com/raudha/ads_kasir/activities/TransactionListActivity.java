package com.raudha.ads_kasir.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.raudha.ads_kasir.R;
import com.raudha.ads_kasir.adapters.TransactionAdapter;
import com.raudha.ads_kasir.models.Transaction;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class TransactionListActivity extends AppCompatActivity {
    private RecyclerView rvTransactions;
    private TransactionAdapter adapter;
    private List<Transaction> transactionList = new ArrayList<>();
    private ProgressBar progressBar;
    private TextView tvEmpty;
    private Spinner spinnerPeriod;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_transaction_list);

        rvTransactions = findViewById(R.id.rvTransactions);
        progressBar = findViewById(R.id.progressBar);
        tvEmpty = findViewById(R.id.tvEmpty);
        spinnerPeriod = findViewById(R.id.spinnerPeriod);

        rvTransactions.setLayoutManager(new LinearLayoutManager(this));
        adapter = new TransactionAdapter(transactionList, transaction -> {
            // Detail transaksi
        });
        rvTransactions.setAdapter(adapter);

        spinnerPeriod.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                loadTransactions(position);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        loadTransactions(0);
    }

    private void loadTransactions(int period) {
        progressBar.setVisibility(View.VISIBLE);
        transactionList.clear();

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());

        // Data dummy
        transactionList.add(new Transaction(1, "INV-2024001", new Date(), 150000, "Cash", "Selesai"));
        transactionList.add(new Transaction(2, "INV-2024002", new Date(), 230000, "QRIS", "Selesai"));
        transactionList.add(new Transaction(3, "INV-2024003", new Date(), 75000, "Cash", "Pending"));
        transactionList.add(new Transaction(4, "INV-2024004", new Date(), 450000, "Transfer", "Selesai"));

        // Filter berdasarkan periode
        if (period == 3) {
            // Semua
        } else {
            // Filter sesuai periode
        }

        adapter.notifyDataSetChanged();
        progressBar.setVisibility(View.GONE);

        if (transactionList.isEmpty()) {
            tvEmpty.setVisibility(View.VISIBLE);
        } else {
            tvEmpty.setVisibility(View.GONE);
        }
    }
}