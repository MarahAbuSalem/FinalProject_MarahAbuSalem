package com.example.finalproject.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.finalproject.R;
import com.example.finalproject.models.Electronics;

import java.util.ArrayList;

public class ElectronicsAdapter extends BaseAdapter {

    Context context;
    ArrayList<Electronics> electronicsArrayList;
    LayoutInflater inflater;

    public ElectronicsAdapter(
            Context context,
            ArrayList<Electronics> electronicsArrayList
    ) {

        this.context = context;
        this.electronicsArrayList = electronicsArrayList;

        inflater = LayoutInflater.from(context);
    }

    @Override
    public int getCount() {

        return electronicsArrayList.size();
    }

    @Override
    public Object getItem(int position) {

        return electronicsArrayList.get(position);
    }

    @Override
    public long getItemId(int position) {

        return electronicsArrayList.get(position).getId();
    }

    @Override
    public View getView(
            int position,
            View convertView,
            ViewGroup parent
    ) {

        View root = inflater.inflate(
                R.layout.electronics_item_design,
                null
        );

        ImageView imageItem =
                root.findViewById(R.id.image_item);

        TextView tvName =
                root.findViewById(R.id.tv_name);

        TextView tvPrice =
                root.findViewById(R.id.tv_price);

        TextView tvRating =
                root.findViewById(R.id.tv_rating);

        Electronics electronics =
                electronicsArrayList.get(position);

        imageItem.setImageResource(
                electronics.getImage()
        );

        tvName.setText(
                electronics.getName()
        );

        tvPrice.setText(
                "$" + electronics.getPrice()
        );

        tvRating.setText(
                String.valueOf(electronics.getRating())
        );

        return root;
    }
}