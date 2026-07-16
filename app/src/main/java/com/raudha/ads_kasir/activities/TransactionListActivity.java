package com.raudha.ads_kasir.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.raudha.ads_kasir.R;
import com.raudha.ads_kasir.api.ApiClient;
import com.raudha.ads_kasir.api.ApiService;
import com.raudha.ads_kasir.adapters.TransactionAdapter;
import com.raudha.ads_kasir.models.Transaction;
import com.raudha.ads_kasir.models.TransactionResponse;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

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
            Toast.makeText(this, "Transaksi: " + transaction.getInvoiceNumber(), Toast.LENGTH_SHORT).show();
        });
        rvTransactions.setAdapter(adapter);

        spinnerPeriod.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                loadTransactions();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        loadTransactions();
    }

    private void loadTransactions() {
        progressBar.setVisibility(View.VISIBLE);
        tvEmpty.setVisibility(View.GONE);

        ApiService apiService = ApiClient.getClient().create(ApiService.class);
        Call<TransactionResponse> call = apiService.getTransactions(1);

        call.enqueue(new Callback<TransactionResponse>() {
            @Override
            public void onResponse(Call<TransactionResponse> call, Response<TransactionResponse> response) {
                progressBar.setVisibility(View.GONE);

                if (response.isSuccessful() && response.body() != null) {
                    TransactionResponse transactionResponse = response.body();
                    if (transactionResponse.isSuccess()) {
                        transactionList.clear();
                        transactionList.addAll(transactionResponse.getData());
                        adapter.notifyDataSetChanged();

                        if (transactionList.isEmpty()) {
                            tvEmpty.setVisibility(View.VISIBLE);
                            tvEmpty.setText("Belum ada transaksi");
                        } else {
                            tvEmpty.setVisibility(View.GONE);
                        }
                    } else {
                        Toast.makeText(TransactionListActivity.this, transactionResponse.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(TransactionListActivity.this, "Gagal mengambil data transaksi", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<TransactionResponse> call, Throwable t) {
                progressBar.setVisibility(View.GONE);
                Toast.makeText(TransactionListActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}