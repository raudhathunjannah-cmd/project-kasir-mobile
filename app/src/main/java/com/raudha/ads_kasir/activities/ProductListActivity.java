package com.raudha.ads_kasir.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.raudha.ads_kasir.R;
import com.raudha.ads_kasir.api.ApiClient;
import com.raudha.ads_kasir.api.ApiService;
import com.raudha.ads_kasir.adapters.ProductAdapter;
import com.raudha.ads_kasir.models.Product;
import com.raudha.ads_kasir.models.ProductResponse;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProductListActivity extends AppCompatActivity {
    private RecyclerView rvProducts;
    private ProductAdapter adapter;
    private List<Product> productList = new ArrayList<>();
    private ProgressBar progressBar;
    private TextView tvEmpty;
    private EditText etSearch;
    private Button btnSearch;
    private FloatingActionButton fabAdd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_list);

        rvProducts = findViewById(R.id.rvProducts);
        progressBar = findViewById(R.id.progressBar);
        tvEmpty = findViewById(R.id.tvEmpty);
        etSearch = findViewById(R.id.etSearchProduct);
        btnSearch = findViewById(R.id.btnSearchProduct);
        fabAdd = findViewById(R.id.fabAddProduct);

        rvProducts.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ProductAdapter(productList, product -> {
            Intent intent = new Intent(ProductListActivity.this, DetailActivity.class);
            intent.putExtra("product", product);
            startActivity(intent);
        });
        rvProducts.setAdapter(adapter);

        btnSearch.setOnClickListener(v -> searchProducts());
        fabAdd.setOnClickListener(v -> showAddProductDialog());

        loadProducts();
    }

    private void loadProducts() {
        progressBar.setVisibility(View.VISIBLE);
        tvEmpty.setVisibility(View.GONE);

        ApiService apiService = ApiClient.getClient().create(ApiService.class);
        Call<ProductResponse> call = apiService.getProducts(1);

        call.enqueue(new Callback<ProductResponse>() {
            @Override
            public void onResponse(Call<ProductResponse> call, Response<ProductResponse> response) {
                progressBar.setVisibility(View.GONE);

                if (response.isSuccessful() && response.body() != null) {
                    ProductResponse productResponse = response.body();
                    if (productResponse.isSuccess()) {
                        productList.clear();
                        productList.addAll(productResponse.getData());
                        adapter.notifyDataSetChanged();

                        if (productList.isEmpty()) {
                            tvEmpty.setVisibility(View.VISIBLE);
                            tvEmpty.setText("Belum ada produk");
                        } else {
                            tvEmpty.setVisibility(View.GONE);
                        }
                    } else {
                        Toast.makeText(ProductListActivity.this, productResponse.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(ProductListActivity.this, "Gagal mengambil data produk", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ProductResponse> call, Throwable t) {
                progressBar.setVisibility(View.GONE);
                Toast.makeText(ProductListActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void searchProducts() {
        String query = etSearch.getText().toString().trim().toLowerCase();
        if (query.isEmpty()) {
            loadProducts();
            return;
        }

        List<Product> filtered = new ArrayList<>();
        for (Product product : productList) {
            if (product.getName().toLowerCase().contains(query)) {
                filtered.add(product);
            }
        }
        adapter.updateData(filtered);

        if (filtered.isEmpty()) {
            tvEmpty.setVisibility(View.VISIBLE);
            tvEmpty.setText("Produk tidak ditemukan");
        } else {
            tvEmpty.setVisibility(View.GONE);
        }
    }

    private void showAddProductDialog() {
        Toast.makeText(this, "Fitur tambah produk", Toast.LENGTH_SHORT).show();
    }
}