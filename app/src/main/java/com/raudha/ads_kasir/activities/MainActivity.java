package com.raudha.ads_kasir.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.raudha.ads_kasir.R;

public class MainActivity extends AppCompatActivity {
    private BottomNavigationView bottomNavigation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bottomNavigation = findViewById(R.id.bottomNavigation);
        bottomNavigation.setOnNavigationItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.navigation_products) {
                startActivity(new Intent(MainActivity.this, ProductListActivity.class));
                return true;
            } else if (itemId == R.id.navigation_categories) {
                startActivity(new Intent(MainActivity.this, CategoryListActivity.class));
                return true;
            } else if (itemId == R.id.navigation_transactions) {
                startActivity(new Intent(MainActivity.this, TransactionListActivity.class));
                return true;
            }
            return false;
        });

        // Default ke ProductList
        bottomNavigation.setSelectedItemId(R.id.navigation_products);
    }
}