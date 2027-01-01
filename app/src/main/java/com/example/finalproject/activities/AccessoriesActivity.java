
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

public class AccessoriesActivity extends AppCompatActivity {

    RecyclerView rv;
    ArrayList<Product> products;
    ArrayList<Product> originalProducts;
    ProductAdapter productAdapter;

    ImageView imageAccessoriesBack,
            imageAccessoriesSearch,
            imageAccessoriesFilter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_accessories);

        rv = findViewById(R.id.rv);

        imageAccessoriesBack = findViewById(R.id.imageAccessoriesBack);
        imageAccessoriesSearch = findViewById(R.id.imageAccessoriesSearch);
        imageAccessoriesFilter = findViewById(R.id.imageAccessoriesFilter);

        products = new ArrayList<>();

        products.add(new Product(401, "Leather Bag", 65, 5,
                "img_elegant_shoulder_bag", "Accessories"));

        products.add(new Product(402, "Rose Gold Watch", 120, 5,
                "rose_gold_watch", "Accessories"));

        products.add(new Product(403, "Sunglasses", 35, 4,
                "product_sunglasses", "Accessories"));

        products.add(new Product(404, "Necklace", 55, 5,
                "necklace", "Accessories"));

        products.add(new Product(405, "Bridal Tiara", 80, 5,
                "bridal_tiara", "Accessories"));

        products.add(new Product(406, "Scrunchie", 8, 4,
                "scrunchie", "Accessories"));

        products.add(new Product(407, "Cap", 20, 4,
                "cap", "Accessories"));

        originalProducts = new ArrayList<>(products);

        productAdapter = new ProductAdapter(
                products, AccessoriesActivity.this);

        rv.setLayoutManager(new LinearLayoutManager(
                AccessoriesActivity.this,
                RecyclerView.VERTICAL, false));

        rv.setAdapter(productAdapter);

        imageAccessoriesBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        imageAccessoriesFilter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showFilterDialog();
            }
        });

        imageAccessoriesSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showSearchDialog();
            }
        });
    }

    private void showFilterDialog() {

        String[] options = {
                "All",
                "Price: Low to High",
                "Price: High to Low"
        };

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

                        String text = editText.getText()
                                .toString().trim().toLowerCase();

                        ArrayList<Product> result = new ArrayList<>();

                        for (Product product : originalProducts) {
                            if (product.getName().toLowerCase().contains(text)) {
                                result.add(product);
                            }
                        }

                        if (result.isEmpty()) {

                            Toast.makeText(
                                    AccessoriesActivity.this,
                                    "No products found",
                                    Toast.LENGTH_SHORT
                            ).show();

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
