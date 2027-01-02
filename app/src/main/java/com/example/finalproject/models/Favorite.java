package com.example.finalproject.models;

import java.io.Serializable;

public class Favorite implements Serializable {
    private int id;
    private String name;
    private String price;
    private int image;
    private float rating;
    public static final String TABLE_NAME="favorite_product";
    public static final String ID="id";
    public static final String NAME="name";
    public static final String PRICE="price";
    public static final String IMAGE="image";
    public static final String RATING="rating";
    public static final String CREATE_TABLE="CREATE TABLE " + TABLE_NAME + " (" +
                    ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    NAME + " TEXT NOT NULL, " +
                    PRICE + " TEXT, " +
                    IMAGE + " INTEGER, " +
                    RATING + " REAL" +
            ")";

    public Favorite() {
    }

    public Favorite(int id, String name, String price, int image, float rating) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.image = image;
        this.rating = rating;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public int getImage() {
        return image;
    }

    public void setImage(int image) {
        this.image = image;
    }

    public float getRating() {
        return rating;
    }

    public void setRating(float rating) {
        this.rating = rating;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

}