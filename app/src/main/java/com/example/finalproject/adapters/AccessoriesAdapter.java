package com.example.finalproject.adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.finalproject.models.Favorite;
import com.example.finalproject.db.FavoriteDB;

import com.example.finalproject.activities.ProductDetailsActivity;
import com.example.finalproject.R;
import com.example.finalproject.models.Accessories;

import java.util.ArrayList;

public class AccessoriesAdapter extends BaseAdapter {

    Context context;
    ArrayList<Accessories> accessoriesArrayList;
    LayoutInflater inflater;
    FavoriteDB favoriteDB;

    public AccessoriesAdapter(
            Context context,
            ArrayList<Accessories> accessoriesArrayList
    ) {

        this.context = context;
        this.accessoriesArrayList = accessoriesArrayList;
        this.favoriteDB = new FavoriteDB(context);

        inflater = (LayoutInflater)
                context.getSystemService(
                        Context.LAYOUT_INFLATER_SERVICE
                );
    }

    @Override
    public int getCount() {
        return accessoriesArrayList.size();
    }

    @Override
    public Object getItem(int position) {
        return accessoriesArrayList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return accessoriesArrayList.get(position).getId();
    }

    @Override
    public View getView(
            int position,
            View convertView,
            ViewGroup parent
    ) {

        View root = inflater.inflate(
                R.layout.accessories_item_design,
                null
        );

        ImageView imageAccessoriesItem =
                root.findViewById(R.id.image_accessories_item);
        ImageView imageFavorite =
                root.findViewById(R.id.image_accessories_favorite);

        TextView tvAccessoriesName =
                root.findViewById(R.id.tv_accessories_name);

        TextView tvAccessoriesPrice =
                root.findViewById(R.id.tv_accessories_price);

        TextView tvAccessoriesRating =
                root.findViewById(R.id.tv_accessories_rating);

        Accessories accessories =
                accessoriesArrayList.get(position);

        imageAccessoriesItem.setImageResource(
                accessories.getImage()
        );

        tvAccessoriesName.setText(
                accessories.getName()
        );

        tvAccessoriesPrice.setText(
                "$" + accessories.getPrice()
        );

        tvAccessoriesRating.setText(
                String.valueOf(accessories.getRating())
        );
  
        imageFavorite.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (!favoriteDB.isFavorite(accessories.getName())) {
                    Favorite favorite = new Favorite(
                            accessories.getId(),
                            accessories.getName(),
                            "$" + accessories.getPrice(),
                            accessories.getImage(),
                            accessories.getRating()
                    );
                    favoriteDB.insertFavorite(favorite);
                    imageFavorite.setImageResource(R.drawable.ic_favorite_red);
                    Toast.makeText(
                            context,
                            "Added to Favorites",
                            Toast.LENGTH_SHORT
                    ).show();
                } else {
                    Toast.makeText(
                            context,
                            "Already in Favorites",
                            Toast.LENGTH_SHORT
                    ).show();
                }
            }
        });


        root.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, ProductDetailsActivity.class);

                // إرسال تفاصيل المنتج
                intent.putExtra("product_name", accessoriesArrayList.get(position).getName());
                intent.putExtra("product_price", accessoriesArrayList.get(position).getPrice());
                intent.putExtra("product_image", accessoriesArrayList.get(position).getImage());
                intent.putExtra("product_rating", accessoriesArrayList.get(position).getRating());

                // إرسال اسم التصنيف
                intent.putExtra("category_name", "Accessories");

                context.startActivity(intent);
            }
        });



        return root;
    }
}