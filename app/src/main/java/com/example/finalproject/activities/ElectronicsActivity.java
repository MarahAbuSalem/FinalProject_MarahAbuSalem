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


public class ElectronicsActivity extends AppCompatActivity {

    RecyclerView rv;
    ImageView imageElectronicsBack, imageElectronicsFilter, imageElectronicsSearch;
    ArrayList<Product> products;
    ArrayList<Product> originalProducts;
    ProductAdapter productAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_electronics);


        rv = findViewById(R.id.rv);
        imageElectronicsBack = findViewById(R.id.imageElectronicsBack);
        imageElectronicsFilter = findViewById(R.id.imageElectronicsFilter);
        imageElectronicsSearch = findViewById(R.id.imageElectronicsSearch);

        products = new ArrayList<>();
        products.add(new Product(201,"iPhone 15",999,5,"img_iphone","Electronics"));
        products.add(new Product(202,"Samsung Galaxy S24",899,5,"galaxy_s24","Electronics"));
        products.add(new Product(203,"Sony Headphones",199,4,"product_headphone","Electronics"));
        products.add(new Product(204,"Smart Watch",149,4,"smart_watch","Electronics"));
        products.add(new Product(205,"Dell Laptop",799,5,"dell_laptop","Electronics"));
        products.add(new Product(206,"Wireless Mouse",25,4,"wireless_mouse","Electronics"));
        products.add(new Product(207,"Keyboard",45,4,"keyboard","Electronics"));
        products.add(new Product(208,"Power Bank",35,4,"power_bank","Electronics"));
        originalProducts = new ArrayList<>(products);

        productAdapter = new ProductAdapter(products, ElectronicsActivity.this);
        rv.setLayoutManager(new LinearLayoutManager(ElectronicsActivity.this,RecyclerView.VERTICAL,false));
        rv.setAdapter(productAdapter);


        imageElectronicsBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                finish();
            }
        });

        imageElectronicsFilter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showFilterDialog();
            }
        });

        imageElectronicsSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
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
                            Toast.makeText(ElectronicsActivity.this, "No products found", Toast.LENGTH_SHORT).show();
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