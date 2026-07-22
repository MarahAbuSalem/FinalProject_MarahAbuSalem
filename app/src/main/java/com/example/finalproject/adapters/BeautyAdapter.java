package com.example.finalproject.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.finalproject.R;
import com.example.finalproject.models.Beauty;

import java.util.ArrayList;

public class BeautyAdapter extends BaseAdapter {

    Context context;
    ArrayList<Beauty> beautyArrayList;
    LayoutInflater inflater;

    public BeautyAdapter(
            Context context,
            ArrayList<Beauty> beautyArrayList
    ) {

        this.context = context;
        this.beautyArrayList = beautyArrayList;

        inflater = (LayoutInflater)
                context.getSystemService(
                        Context.LAYOUT_INFLATER_SERVICE
                );
    }

    @Override
    public int getCount() {
        return beautyArrayList.size();
    }

    @Override
    public Object getItem(int position) {
        return beautyArrayList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return beautyArrayList.get(position).getId();
    }

    @Override
    public View getView(
            int position,
            View convertView,
            ViewGroup parent
    ) {

        View root = inflater.inflate(
                R.layout.beauty_item_design,
                null
        );

        ImageView imageBeautyItem =
                root.findViewById(R.id.image_beauty_item);

        TextView tvBeautyName =
                root.findViewById(R.id.tv_beauty_name);

        TextView tvBeautyPrice =
                root.findViewById(R.id.tv_beauty_price);

        TextView tvBeautyRating =
                root.findViewById(R.id.tv_beauty_rating);

        Beauty beauty =
                beautyArrayList.get(position);

        imageBeautyItem.setImageResource(
                beauty.getImage()
        );

        tvBeautyName.setText(
                beauty.getName()
        );

        tvBeautyPrice.setText(
                "$" + beauty.getPrice()
        );

        tvBeautyRating.setText(
                String.valueOf(beauty.getRating())
        );

        return root;
    }
}