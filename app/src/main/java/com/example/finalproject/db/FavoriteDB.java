package com.example.finalproject.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import com.example.finalproject.models.Favorite;

import java.util.ArrayList;

public class FavoriteDB extends SQLiteOpenHelper {
    SQLiteDatabase db;
    public static final String DB_NAME = "favorites_db";
    public static final int DB_VERSION = 1;

    //db constructor
    public FavoriteDB(@Nullable Context context) {
        super(context, DB_NAME, null, DB_VERSION);
        db = getWritableDatabase();
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        sqLiteDatabase.execSQL(Favorite.CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS " + Favorite.TABLE_NAME);
        onCreate(sqLiteDatabase);
    }

    // 1. إضافة منتج للمفضلة
    public boolean insertFavorite(Favorite favorite) {
        ContentValues values = new ContentValues();
        values.put(Favorite.NAME, favorite.getName());
        values.put(Favorite.PRICE, favorite.getPrice());
        values.put(Favorite.IMAGE, favorite.getImage());
        values.put(Favorite.RATING, favorite.getRating());

        long count = db.insert(Favorite.TABLE_NAME, null, values);
        return count > 0;
    }

    // 2. جلب كل المنتجات المفضلة على شكل ArrayList
    public ArrayList<Favorite> getAllFavorites() {
        ArrayList<Favorite> list = new ArrayList<>();
        String sqlquery = "SELECT * FROM " + Favorite.TABLE_NAME + " ORDER BY " + Favorite.ID;
        Cursor cursor = db.rawQuery(sqlquery , null);

        if (cursor.moveToFirst()) {
            do {
                Favorite favorite = new Favorite();
                favorite.setId(cursor.getInt(cursor.getColumnIndexOrThrow(Favorite.ID)));
                favorite.setName(cursor.getString(cursor.getColumnIndexOrThrow(Favorite.NAME)));
                favorite.setPrice(cursor.getString(cursor.getColumnIndexOrThrow(Favorite.PRICE)));
                favorite.setImage(cursor.getInt(cursor.getColumnIndexOrThrow(Favorite.IMAGE)));
                favorite.setRating(cursor.getFloat(cursor.getColumnIndexOrThrow(Favorite.RATING)));
                list.add(favorite);
            } while (cursor.moveToNext());
        }

        cursor.close();
        return list;
    }

    // 3. حذف منتج من المفضلة باستخدام الـ id
    public boolean deleteFavorite(int id) {
        int count = db.delete(Favorite.TABLE_NAME, Favorite.ID + " = ?", new String[]{String.valueOf(id)});
        return count > 0;
    }

    // 4. فحص إذا كان المنتج موجود بالمفضلة مسبقاً (باستخدام الاسم)
    public boolean isFavorite(String name) {
        Cursor cursor = db.rawQuery("SELECT * FROM " + Favorite.TABLE_NAME + " WHERE " + Favorite.NAME + " = ?", new String[]{name});
        boolean exists = cursor.moveToFirst();
        return exists;
    }

     //5. db close
     public void closeDB() {
        SQLiteDatabase db = this.getReadableDatabase();
        if(db != null && db.isOpen())
            db.close();
    }
}
