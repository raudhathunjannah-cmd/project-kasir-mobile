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
import com.raudha.ads_kasir.adapters.ProductAdapter;
import com.raudha.ads_kasir.models.Product;

import java.util.ArrayList;
import java.util.List;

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
        productList.clear();

        // Data dummy
        productList.add(new Product(1, "Buku Tulis", "Buku tulis 100 lembar", 5000, 100, 1, "ATK"));
        productList.add(new Product(2, "Pensil 2B", "Pensil kayu 2B", 3000, 200, 1, "ATK"));
        productList.add(new Product(3, "Penghapus", "Penghapus putih", 2000, 150, 1, "ATK"));
        productList.add(new Product(4, "Spidol", "Spidol permanent", 8000, 50, 1, "ATK"));
        productList.add(new Product(5, "Kertas HVS", "Kertas A4 70gr", 45000, 30, 1, "ATK"));

        adapter.notifyDataSetChanged();
        progressBar.setVisibility(View.GONE);

        if (productList.isEmpty()) {
            tvEmpty.setVisibility(View.VISIBLE);
        } else {
            tvEmpty.setVisibility(View.GONE);
        }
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