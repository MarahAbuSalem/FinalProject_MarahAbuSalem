package com.example.finalproject.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.finalproject.R;
import com.example.finalproject.db.FavoriteDB;
import com.example.finalproject.models.Favorite;

import java.util.ArrayList;



public class FavoriteAdapter extends BaseAdapter {
    Context context;
    ArrayList<Favorite> favoriteArrayList = new ArrayList<>();
    LayoutInflater inflater;
    FavoriteDB favoriteDB;

    public FavoriteAdapter(Context context,ArrayList<Favorite> favoriteArrayList){
        this.context=context;
        this.favoriteArrayList = favoriteArrayList;
        this.favoriteDB = new FavoriteDB(context);
        inflater=(LayoutInflater)context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
    }
    public int getCount(){
        return favoriteArrayList.size();
    }
    public Object getItem(int position){
        return favoriteArrayList.get(position);
    }
    public long getItemId(int position){
        return favoriteArrayList.get(position).getId();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View root=inflater.inflate(R.layout.item_favorite,null);
        ImageView product_img=root.findViewById(R.id.iv_product_image);
        TextView product_name=root.findViewById(R.id.tv_product_name);
        TextView product_price=root.findViewById(R.id.tv_product_price);
        TextView product_rating=root.findViewById(R.id.tv_product_rating);
        ImageView btn_fav = root.findViewById(R.id.iv_heart);

        product_img.setImageResource(favoriteArrayList.get(position).getImage());
        product_name.setText(favoriteArrayList.get(position).getName());
        product_price.setText(favoriteArrayList.get(position).getPrice()+"");
        product_rating.setText(favoriteArrayList.get(position).getRating()+"");

        if (btn_fav != null) {
            btn_fav.setOnClickListener(v -> {
                // 1. حذف من قاعدة البيانات SQLite
                favoriteDB.deleteFavorite(favoriteArrayList.get(position).getId());
                // 2. حذف من القائمة المعروضة حالياً
                favoriteArrayList.remove(position);
                // 3. تحديث الـ ListView
                notifyDataSetChanged();
                Toast.makeText(context, "Removed from favorites", Toast.LENGTH_SHORT).show();
            });
        }
        return root;
    }
}
