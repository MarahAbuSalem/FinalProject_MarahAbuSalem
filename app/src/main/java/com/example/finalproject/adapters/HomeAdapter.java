package com.example.finalproject.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.finalproject.R;
import com.example.finalproject.models.Home;

import java.util.ArrayList;

public class HomeAdapter extends BaseAdapter {

    Context context;
    ArrayList<Home> homeArrayList;
    LayoutInflater inflater;

    public HomeAdapter(
            Context context,
            ArrayList<Home> homeArrayList
    ) {

        this.context = context;
        this.homeArrayList = homeArrayList;

        inflater = (LayoutInflater)
                context.getSystemService(
                        Context.LAYOUT_INFLATER_SERVICE
                );
    }

    @Override
    public int getCount() {
        return homeArrayList.size();
    }

    @Override
    public Object getItem(int position) {
        return homeArrayList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return homeArrayList.get(position).getId();
    }

    @Override
    public View getView(
            int position,
            View convertView,
            ViewGroup parent
    ) {

        View root = inflater.inflate(
                R.layout.home_item_design,
                null
        );

        ImageView imageHomeItem =
                root.findViewById(R.id.image_home_item);

        TextView tvHomeName =
                root.findViewById(R.id.tv_home_name);

        TextView tvHomePrice =
                root.findViewById(R.id.tv_home_price);

        TextView tvHomeRating =
                root.findViewById(R.id.tv_home_rating);

        Home home =
                homeArrayList.get(position);

        imageHomeItem.setImageResource(
                home.getImage()
        );

        tvHomeName.setText(
                home.getName()
        );

        tvHomePrice.setText(
                "$" + home.getPrice()
        );

        tvHomeRating.setText(
                String.valueOf(home.getRating())
        );

        return root;
    }
}