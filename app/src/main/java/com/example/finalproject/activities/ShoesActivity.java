package com.example.finalproject.activities;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.finalproject.R;
import com.example.finalproject.adapters.ProductAdapter;
import com.example.finalproject.models.Product;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class ShoesActivity extends AppCompatActivity {
    RecyclerView rv;
    ArrayList<Product> products;
    ArrayList<Product> originalProducts;
    ProductAdapter productAdapter;
    ImageView imageShoesBack, imageShoesSearch, imageShoesFilter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_shoes);

        rv = findViewById(R.id.rv);
        imageShoesBack = findViewById(R.id.imageShoesBack);
        imageShoesSearch = findViewById(R.id.imageShoesSearch);
        imageShoesFilter = findViewById(R.id.imageShoesFilter);

        products = new ArrayList<>();
        products.add(new Product(601,"Nike Air Max 270",129,5,"img_nike_air_max_270","Shoes"));
        products.add(new Product(602,"Sport Boot",109,5,"sport_boot","Shoes"));
        products.add(new Product(603,"Converse Chuck Taylor",65,4,"product_shoes","Shoes"));
        products.add(new Product(604,"Black High Heels",85,5,"high_heels","Shoes"));
        products.add(new Product(605,"Red Heels",75,4,"red_heels","Shoes"));
        products.add(new Product(606,"Premium Slipper",55,5,"premium_slipper","Shoes"));
        products.add(new Product(607,"Ankle Boot",95,4,"ankle_boot","Shoes"));
        originalProducts = new ArrayList<>(products);

        productAdapter = new ProductAdapter(products, ShoesActivity.this);
        rv.setLayoutManager(new LinearLayoutManager(ShoesActivity.this,RecyclerView.VERTICAL,false));
        rv.setAdapter(productAdapter);

        imageShoesBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        imageShoesFilter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showFilterDialog();
            }
        });

        imageShoesSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showSearchDialog();
            }
        });
    }

    private void showFilterDialog() {
        String[] options = {"All", "Price: Low to High", "Price: High to Low"};
        new AlertDialog.Builder(this)
                .setTitle("Filter")
                .setItems(options, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        if (which == 0) {
                            products.clear();
                            products.addAll(originalProducts);
                        } else {
                            Collections.sort(products, new Comparator<Product>() {
                                @Override
                                public int compare(Product a, Product b) {
                                    return Double.compare(a.getPrice(), b.getPrice());
                                }
                            });
                            if (which == 2) {
                                Collections.reverse(products);
                            }
                        }
                        productAdapter.notifyDataSetChanged();
                    }
                })
                .show();
    }

    private void showSearchDialog() {
        final EditText editText = new EditText(this);
        new AlertDialog.Builder(this)
                .setTitle("Search Product")
                .setView(editText)
                .setPositiveButton("Search", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        String text = editText.getText().toString().trim().toLowerCase();
                        ArrayList<Product> result = new ArrayList<>();
                        for (Product product : originalProducts) {
                            if (product.getName().toLowerCase().contains(text)) {
                                result.add(product);
                            }
                        }
                        if (result.isEmpty()) {
                            Toast.makeText(ShoesActivity.this, "No products found", Toast.LENGTH_SHORT).show();
                        } else {
                            products.clear();
                            products.addAll(result);
                            productAdapter.notifyDataSetChanged();
                        }
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}