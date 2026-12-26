package com.example.finalproject.adapters;

import android.app.Activity;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.finalproject.R;
import com.example.finalproject.activities.ProductDetailsActivity;
import com.example.finalproject.models.Product;
import com.example.finalproject.utils.FavoriteManager;

import java.util.ArrayList;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ViewHolderClass> {

    ArrayList<Product> arrayList;
    Activity activity;

    public ProductAdapter(ArrayList<Product> arrayList, Activity activity) {
        this.arrayList = arrayList;
        this.activity = activity;
    }

    @NonNull
    @Override
    public ProductAdapter.ViewHolderClass onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View viewItem = LayoutInflater.from(parent.getContext()).inflate(R.layout.fashion_item_design,parent,false);
        return new ViewHolderClass(viewItem);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductAdapter.ViewHolderClass holder, int position) {
        final Product product = arrayList.get(position);
        final int image = product.getImageResId(activity);

        holder.img_product.setImageResource(image);
        holder.name_product.setText(product.getName());
        holder.price_product.setText("$" + product.getPrice());
        holder.rating_product.setText(String.valueOf(product.getRating()));
        // RecyclerView يعيد استخدام العناصر، لذلك نرجع القلب لشكله الأصلي
        holder.fav_product.setImageResource(R.drawable.ic_favorite);

        holder.fav_product.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ((ImageView) v).setImageResource(R.drawable.ic_favorite_red);
                product.setImage(image);
                FavoriteManager.addToFavorites(product);
                Toast.makeText(activity, "Added to Favorites", Toast.LENGTH_SHORT).show();
            }
        });

        holder.linear_product.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(activity, ProductDetailsActivity.class);
                i.putExtra("product_id", product.getId());
                i.putExtra("product_name", product.getName());
                i.putExtra("product_price", product.getPrice());
                i.putExtra("product_image", image);
                i.putExtra("product_rating", product.getRating());
                i.putExtra("category_name", product.getCategory());
                activity.startActivity(i);
            }
        });
    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }

    public class ViewHolderClass extends RecyclerView.ViewHolder {
        public ImageView img_product, fav_product;
        public TextView name_product, price_product, rating_product;
        public LinearLayout linear_product;

        public ViewHolderClass(@NonNull View itemView) {
            super(itemView);
            img_product = itemView.findViewById(R.id.image_fashion_item);
            fav_product = itemView.findViewById(R.id.image_fashion_favorite);
            name_product = itemView.findViewById(R.id.tv_fashion_name);
            price_product = itemView.findViewById(R.id.tv_fashion_price);
            rating_product = itemView.findViewById(R.id.tv_fashion_rating);
            linear_product = itemView.findViewById(R.id.linear_product);
        }
    }
}