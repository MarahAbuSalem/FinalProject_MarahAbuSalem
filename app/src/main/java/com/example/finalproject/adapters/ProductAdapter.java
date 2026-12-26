package com.example.finalproject.adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.RecyclerView;

import com.example.finalproject.R;
import com.example.finalproject.activities.ProductDetailsActivity;
import com.example.finalproject.models.Product;
import com.example.finalproject.utils.FavoriteManager;

import java.util.ArrayList;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ProductViewHolder> {

    private Context context;
    private ArrayList<Product> products;

    public ProductAdapter(Context context, ArrayList<Product> products) {
        this.context = context;
        this.products = products;
    }

    public static class ProductViewHolder extends RecyclerView.ViewHolder {
        ImageView image;
        ImageView favorite;
        TextView name;
        TextView price;
        TextView rating;

        public ProductViewHolder(View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.image_fashion_item);
            favorite = itemView.findViewById(R.id.image_fashion_favorite);
            name = itemView.findViewById(R.id.tv_fashion_name);
            price = itemView.findViewById(R.id.tv_fashion_price);
            rating = itemView.findViewById(R.id.tv_fashion_rating);
        }
    }

    @Override
    public ProductViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.fashion_item_design, parent, false);
        return new ProductViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ProductViewHolder holder, int position) {
        final Product product = products.get(position);
        final int imageResId = product.getImageResId(context);

        holder.image.setImageResource(imageResId);
        holder.name.setText(product.getName());
        holder.price.setText("$" + product.getPrice());
        holder.rating.setText(String.valueOf(product.getRating()));

        // إعادة القلب لشكله الأصلي لأن RecyclerView يعيد استخدام العناصر
        holder.favorite.setImageResource(R.drawable.ic_favorite);

        holder.favorite.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ((ImageView) v).setImageResource(R.drawable.ic_favorite_red);
                product.setImage(imageResId);
                FavoriteManager.addToFavorites(product);
                Toast.makeText(context, "Added to Favorites", Toast.LENGTH_SHORT).show();
            }
        });

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, ProductDetailsActivity.class);
                intent.putExtra("product_id", product.getId());
                intent.putExtra("product_name", product.getName());
                intent.putExtra("product_price", product.getPrice());
                intent.putExtra("product_image", imageResId);
                intent.putExtra("product_rating", product.getRating());
                intent.putExtra("category_name", product.getCategory());
                context.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return products.size();
    }
}
