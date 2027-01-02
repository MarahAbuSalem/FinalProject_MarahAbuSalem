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

public class BeautyActivity extends AppCompatActivity {

    RecyclerView rv;
    ImageView imageBeautyBack, imageBeautySearch, imageBeautyFilter;
    ArrayList<Product> products;
    ArrayList<Product> originalProducts;
    ProductAdapter productAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_beauty);

        // ربط عناصر الصفحة
        rv = findViewById(R.id.rv);
        imageBeautyBack = findViewById(R.id.imageBeautyBack);
        imageBeautySearch = findViewById(R.id.imageBeautySearch);
        imageBeautyFilter = findViewById(R.id.imageBeautyFilter);

        products = new ArrayList<>();
        products.add(new Product(301,"Glow Skin Care Set",29,5,"img_glow_skin_care_set","Beauty"));
        products.add(new Product(302,"Chanel Coco",89,5,"perfume_chanel","Beauty"));
        products.add(new Product(303,"Matte Lipstick",12,4,"matte_lipstick","Beauty"));
        products.add(new Product(304,"Eyeshadow Palette",45,5,"eyeshadow_palette","Beauty"));
        products.add(new Product(305,"Foundation",18,5,"product_beauty","Beauty"));
        products.add(new Product(306,"Mascara",10,4,"mascara","Beauty"));
        products.add(new Product(307,"Cerave Cleanser",20,5,"cerave_cleanser","Beauty"));
        originalProducts = new ArrayList<>(products);

        productAdapter = new ProductAdapter(products, BeautyActivity.this);
        rv.setLayoutManager(new LinearLayoutManager(BeautyActivity.this,RecyclerView.VERTICAL,false));
        rv.setAdapter(productAdapter);

        imageBeautyBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        imageBeautyFilter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showFilterDialog();
            }
        });

        imageBeautySearch.setOnClickListener(new View.OnClickListener() {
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
                            Toast.makeText(BeautyActivity.this, "No products found", Toast.LENGTH_SHORT).show();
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