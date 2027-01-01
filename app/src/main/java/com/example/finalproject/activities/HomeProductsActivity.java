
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

public class HomeProductsActivity extends AppCompatActivity {

    RecyclerView rv;
    ArrayList<Product> products;
    ArrayList<Product> originalProducts;
    ProductAdapter productAdapter;

    ImageView imageHomeBack,
            imageHomeSearch,
            imageHomeFilter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home_products);

        rv = findViewById(R.id.rv);

        imageHomeBack = findViewById(R.id.imageHomeBack);
        imageHomeSearch = findViewById(R.id.imageHomeSearch);
        imageHomeFilter = findViewById(R.id.imageHomeFilter);

        products = new ArrayList<>();

        products.add(new Product(501, "Modern Fabric Sofa", 499, 5,
                "modern_sofa", "Home"));

        products.add(new Product(502, "Wooden Dining Table Set", 299, 5,
                "dining_table_set", "Home"));

        products.add(new Product(503, "Ceramic Table Lamp", 39, 4,
                "ceramic_lamp", "Home"));

        products.add(new Product(504, "Soft Area Rug", 89, 4,
                "area_rug", "Home"));

        products.add(new Product(505, "Comfort Bed", 399, 5,
                "bed", "Home"));

        products.add(new Product(506, "Modern Curtains", 55, 4,
                "curtains", "Home"));

        products.add(new Product(507, "Modern Fridge", 649, 5,
                "fridge", "Home"));

        originalProducts = new ArrayList<>(products);

        productAdapter = new ProductAdapter(
                products, HomeProductsActivity.this);

        rv.setLayoutManager(new LinearLayoutManager(
                HomeProductsActivity.this,
                RecyclerView.VERTICAL, false));

        rv.setAdapter(productAdapter);

        imageHomeBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        imageHomeFilter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showFilterDialog();
            }
        });

        imageHomeSearch.setOnClickListener(new View.OnClickListener() {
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
                                    HomeProductsActivity.this,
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
