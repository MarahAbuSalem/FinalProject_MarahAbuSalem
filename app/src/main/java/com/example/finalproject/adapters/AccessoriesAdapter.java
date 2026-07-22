package com.example.finalproject.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.finalproject.R;
import com.example.finalproject.models.Accessories;

import java.util.ArrayList;

public class AccessoriesAdapter extends BaseAdapter {

    Context context;
    ArrayList<Accessories> accessoriesArrayList;
    LayoutInflater inflater;

    public AccessoriesAdapter(
            Context context,
            ArrayList<Accessories> accessoriesArrayList
    ) {

        this.context = context;
        this.accessoriesArrayList = accessoriesArrayList;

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

        return root;
    }
}