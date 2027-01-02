package com.example.finalproject.models;

public class CartItem {
    private int id;
    private String name;
    private String price;
    private int image;
    private int quantity;
    public static final String TABLE_NAME="my_cart";
    public static final String ID="id";
    public static final String NAME="name";
    public static final String PRICE="price";
    public static final String IMAGE="image";
    public static final String QUANTITY="quantity";
    public static final String CREATE_TABLE="CREATE TABLE " + TABLE_NAME + " (" +
                    ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    NAME + " TEXT NOT NULL, " +
                    PRICE + " TEXT, " +
                    IMAGE + " INTEGER, " +
                    QUANTITY + " INTEGER" +
            ")";


    public CartItem(){}

    public CartItem(int id, String name, String price, int image, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.image = image;
        this.quantity = quantity;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
