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

public class FashionActivity extends AppCompatActivity {
    RecyclerView rv;
    ArrayList<Product> products;
    ArrayList<Product> originalProducts;
    ProductAdapter productAdapter;
    ImageView imageFashionBack, imageFashionSearch, imageFashionFilter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fashion);

        rv = findViewById(R.id.rv);
        imageFashionBack = findViewById(R.id.imageFashionBack);
        imageFashionSearch = findViewById(R.id.imageFashionSearch);
        imageFashionFilter = findViewById(R.id.imageFashionFilter);

        products = new ArrayList<>();
        products.add(new Product(101,"Hoodie",45,5,"img_hoodie","Fashion"));
        products.add(new Product(102,"Evening Dress",120,5,"evening_dress","Fashion"));
        products.add(new Product(103,"Kids Yellow Dress",35,4,"kids_yellow_dress","Fashion"));
        products.add(new Product(104,"Jeans",40,4,"jeans","Fashion"));
        products.add(new Product(105,"White Blazer",75,5,"white_blazer","Fashion"));
        products.add(new Product(106,"Skirt",30,4,"skirt","Fashion"));
        products.add(new Product(107,"Summer Dress",50,5,"product_dress","Fashion"));
        originalProducts = new ArrayList<>(products);

        productAdapter = new ProductAdapter(products, FashionActivity.this);
        rv.setLayoutManager(new LinearLayoutManager(FashionActivity.this,RecyclerView.VERTICAL,false));
        rv.setAdapter(productAdapter);

        imageFashionBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        imageFashionFilter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showFilterDialog();
            }
        });

        imageFashionSearch.setOnClickListener(new View.OnClickListener() {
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
                            Toast.makeText(FashionActivity.this, "No products found", Toast.LENGTH_SHORT).show();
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