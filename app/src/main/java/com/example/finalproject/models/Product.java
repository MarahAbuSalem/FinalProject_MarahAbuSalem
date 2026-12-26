package com.example.finalproject.models;

import android.content.Context;

import java.io.Serializable;

public class Product implements Serializable {
    private int id;
    private String name;
    private double price;
    private float rating;
    private String imageName;   // اسم الصورة في drawable مثل "jeans"
    private String category;    // مثل "Fashion"
    private int image;          // مؤقت للكود القديم

    // مطلوب لـ Firebase
    public Product() {
    }

    // الـ constructor الجديد
    public Product(int id, String name, double price, float rating,
                   String imageName, String category) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.rating = rating;
        this.imageName = imageName;
        this.category = category;
    }

    // مؤقت: حتى لا ينكسر الكود القديم، ويُحذف بعد تحويل الشاشات
    public Product(int id, String name, String price, int image, float rating) {
        this.id = id;
        this.name = name;
        this.price = parsePrice(price);
        this.image = image;
        this.rating = rating;
    }

    private static double parsePrice(String text) {
        try {
            return Double.parseDouble(text.replaceAll("[^0-9.]", ""));
        } catch (Exception e) {
            return 0.0;
        }
    }

    // تحويل اسم الصورة إلى رقم المورد
    public int getImageResId(Context context) {
        if (image != 0) {
            return image;
        }
        return context.getResources().getIdentifier(
                imageName, "drawable", context.getPackageName());
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public float getRating() { return rating; }
    public void setRating(float rating) { this.rating = rating; }

    public String getImageName() { return imageName; }
    public void setImageName(String imageName) { this.imageName = imageName; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public int getImage() { return image; }
    public void setImage(int image) { this.image = image; }
}