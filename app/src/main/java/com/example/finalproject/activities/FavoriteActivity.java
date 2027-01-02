package com.example.finalproject.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.finalproject.R;
import com.example.finalproject.adapters.FavoriteAdapter;
import com.example.finalproject.db.FavoriteDB;
import com.example.finalproject.models.Favorite;

import java.util.ArrayList;

public class FavoriteActivity extends AppCompatActivity {

    ListView listViewFavorites;
    FavoriteAdapter adapter;
    ImageView btnBack;

    FavoriteDB favoriteDB;
    ArrayList<Favorite> favoriteList;
    FavoriteAdapter favoriteAdapter;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favorite);
 
        favoriteDB = new FavoriteDB(this);
        btnBack = findViewById(R.id.iv_back);
        listViewFavorites = findViewById(R.id.lv_favorites);

        btnBack.setOnClickListener(v -> finish());

         // تحميل البيانات و عرضها
        loadFavorites();

    }

    @Override
    protected void onResume() {
        super.onResume();
        // إعادة تحديث القائمة في حال أضاف أو حذف المستخدم منتجاً من شاشة التفاصيل ثم عاد
        loadFavorites();
        }

    private void loadFavorites() {
        favoriteList = favoriteDB.getAllFavorites();
        favoriteAdapter = new FavoriteAdapter(this, favoriteList);
        listViewFavorites.setAdapter(favoriteAdapter);
    }
}
