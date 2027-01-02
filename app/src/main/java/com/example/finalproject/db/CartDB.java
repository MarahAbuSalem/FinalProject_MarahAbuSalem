package com.example.finalproject.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import com.example.finalproject.models.CartItem;

import java.util.ArrayList;

public class CartDB extends SQLiteOpenHelper {
    SQLiteDatabase db;
    public static final String DB_NAME = "carts_db";
    public static final int DB_VERSION = 1;

    //db constructor
    public CartDB(@Nullable Context context) {
        super(context, DB_NAME, null, DB_VERSION);
        db = getWritableDatabase();
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        sqLiteDatabase.execSQL(CartItem.CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS " + CartItem.TABLE_NAME);
        onCreate(sqLiteDatabase);
    }

    public boolean insertToCart(CartItem cart) {
        // إذا كان المنتج موجوداً نزيد كميته بدل إضافة سطر جديد
        for (CartItem item : getAllItems()) {
            if (item.getName().equals(cart.getName())) {
                return updateQuantity(item.getId(), item.getQuantity() + cart.getQuantity());
            }
        }

        ContentValues values = new ContentValues();
        values.put(CartItem.NAME, cart.getName());
        values.put(CartItem.PRICE, cart.getPrice());
        values.put(CartItem.IMAGE, cart.getImage());
        values.put(CartItem.QUANTITY, cart.getQuantity());

        long count = db.insert(CartItem.TABLE_NAME, null, values);
        return count > 0;
    }

    public ArrayList<CartItem> getAllItems() {
        ArrayList<CartItem> list = new ArrayList<>();
        String sqlquery = "SELECT * FROM " + CartItem.TABLE_NAME + " ORDER BY " + CartItem.ID;
        Cursor cursor = db.rawQuery(sqlquery , null);

        if (cursor.moveToFirst()) {
            do {
                CartItem cart= new CartItem();
                cart.setId(cursor.getInt(cursor.getColumnIndexOrThrow(CartItem.ID)));
                cart.setName(cursor.getString(cursor.getColumnIndexOrThrow(CartItem.NAME)));
                cart.setPrice(cursor.getString(cursor.getColumnIndexOrThrow(CartItem.PRICE)));
                cart.setImage(cursor.getInt(cursor.getColumnIndexOrThrow(CartItem.IMAGE)));
                cart.setQuantity(cursor.getInt(cursor.getColumnIndexOrThrow(CartItem.QUANTITY)));
                list.add(cart);
            } while (cursor.moveToNext());
        }

        cursor.close();
        return list;
    }

    public boolean deleteFromCart(int id) {
        int count = db.delete(CartItem.TABLE_NAME, CartItem .ID + " = ?", new String[]{String.valueOf(id)});
        return count > 0;
    }

    public boolean updateQuantity(int id, int newQuantity) {
        ContentValues values = new ContentValues();
        values.put(CartItem.QUANTITY, newQuantity);
        int count = db.update(CartItem.TABLE_NAME, values, CartItem .ID + " = ?", new String[]{String.valueOf(id)});
        return count > 0;
    }

    public void clearCart() {
        db.delete(CartItem.TABLE_NAME, null, null);
    }

    public void closeDB() {
        SQLiteDatabase db = this.getReadableDatabase();
        if(db != null && db.isOpen())
            db.close();
    }
}