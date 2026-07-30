package com.example.finalproject.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.finalproject.R;
import com.example.finalproject.adapters.FavoriteAdapter;
import com.example.finalproject.utils.FavoriteManager;
import com.example.finalproject.models.Product;


public class FavoriteActivity extends AppCompatActivity {

    ListView listViewFavorites;
    FavoriteAdapter adapter;
    ImageView btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favorite);

        btnBack = findViewById(R.id.iv_back);
        listViewFavorites = findViewById(R.id.lv_favorites);

        btnBack.setOnClickListener(v -> finish());

        // ربط الـ Adapter بالقائمة
        adapter = new FavoriteAdapter(this, FavoriteManager.getFavoriteList());
        listViewFavorites.setAdapter(adapter);

    }

    @Override
    protected void onResume() {
        super.onResume();
        // إنعاش القائمة ليعكس أي تغيير في التقييم تمت إضافته من صفحة التفاصيل
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }
}