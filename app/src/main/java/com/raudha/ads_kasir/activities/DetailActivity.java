package com.raudha.ads_kasir.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.raudha.ads_kasir.R;
import com.raudha.ads_kasir.models.Product;

import java.text.NumberFormat;
import java.util.Locale;

public class DetailActivity extends AppCompatActivity {
    private TextView tvProductName, tvProductCategory, tvProductPrice, tvProductStock, tvProductDescription;
    private Button btnEdit, btnDelete;
    private Product product;

    public static void start(Context context, Product product) {
        Intent intent = new Intent(context, DetailActivity.class);
        intent.putExtra("product", product);
        context.startActivity(intent);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        tvProductName = findViewById(R.id.tvProductName);
        tvProductCategory = findViewById(R.id.tvProductCategory);
        tvProductPrice = findViewById(R.id.tvProductPrice);
        tvProductStock = findViewById(R.id.tvProductStock);
        tvProductDescription = findViewById(R.id.tvProductDescription);
        btnEdit = findViewById(R.id.btnEditProduct);
        btnDelete = findViewById(R.id.btnDeleteProduct);

        product = (Product) getIntent().getSerializableExtra("product");

        if (product != null) {
            displayProduct();
        }

        btnEdit.setOnClickListener(v -> {
            Toast.makeText(this, "Edit produk: " + product.getName(), Toast.LENGTH_SHORT).show();
        });

        btnDelete.setOnClickListener(v -> {
            Toast.makeText(this, "Hapus produk: " + product.getName(), Toast.LENGTH_SHORT).show();
            finish();
        });
    }

    private void displayProduct() {
        tvProductName.setText(product.getName());
        tvProductCategory.setText("Kategori: " + (product.getCategoryName() != null ? product.getCategoryName() : "Tanpa Kategori"));

        NumberFormat format = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
        tvProductPrice.setText(format.format(product.getPrice()));

        tvProductStock.setText(String.valueOf(product.getStock()) + " unit");
        tvProductDescription.setText(product.getDescription() != null ? product.getDescription() : "Tidak ada deskripsi");
    }
}