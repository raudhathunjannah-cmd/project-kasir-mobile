package com.raudha.ads_kasir.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.raudha.ads_kasir.R;
import com.raudha.ads_kasir.adapters.CategoryAdapter;
import com.raudha.ads_kasir.models.Category;

import java.util.ArrayList;
import java.util.List;

public class CategoryListActivity extends AppCompatActivity {
    private RecyclerView rvCategories;
    private CategoryAdapter adapter;
    private List<Category> categoryList = new ArrayList<>();
    private ProgressBar progressBar;
    private TextView tvEmpty;
    private FloatingActionButton fabAdd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category_list);

        rvCategories = findViewById(R.id.rvCategories);
        progressBar = findViewById(R.id.progressBar);
        tvEmpty = findViewById(R.id.tvEmpty);
        fabAdd = findViewById(R.id.fabAddCategory);

        rvCategories.setLayoutManager(new LinearLayoutManager(this));
        adapter = new CategoryAdapter(categoryList, category -> {
            Toast.makeText(this, "Kategori: " + category.getName(), Toast.LENGTH_SHORT).show();
        });
        rvCategories.setAdapter(adapter);

        fabAdd.setOnClickListener(v -> showAddCategoryDialog());

        loadCategories();
    }

    private void loadCategories() {
        progressBar.setVisibility(View.VISIBLE);
        categoryList.clear();

        // Data dummy
        categoryList.add(new Category(1, "ATK", "Alat Tulis Kantor", 5));
        categoryList.add(new Category(2, "Elektronik", "Produk Elektronik", 0));
        categoryList.add(new Category(3, "Fashion", "Pakaian dan Aksesoris", 0));
        categoryList.add(new Category(4, "Makanan", "Makanan dan Minuman", 0));

        adapter.notifyDataSetChanged();
        progressBar.setVisibility(View.GONE);

        if (categoryList.isEmpty()) {
            tvEmpty.setVisibility(View.VISIBLE);
        } else {
            tvEmpty.setVisibility(View.GONE);
        }
    }

    private void showAddCategoryDialog() {
        Toast.makeText(this, "Fitur tambah kategori", Toast.LENGTH_SHORT).show();
    }
}