package org.example.model;

public class Product {
    private String name;
    private int price;
    private int stock;
    private String category;

    public Product() {}

    public Product(String name, int price, int stock, String category) {
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.category = category;
    }

    public String getName()         { return name; }
    public int    getPrice()        { return price; }
    public int    getStock()        { return stock; }
    public String getCategory()     { return category; }

    public void setName(String name)        { this.name = name; }
    public void setPrice(int price)         { this.price = price; }
    public void setStock(int stock)         { this.stock = stock; }
    public void setCategory(String category){ this.category = category; }

    @Override
    public String toString() {
        return String.format("{name='%s', price=%,d원, stock=%d, category='%s'}", name, price, stock, category);
    }
}
