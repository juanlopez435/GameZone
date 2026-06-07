package com.gamezone.gamezone.model;

public abstract class VideoGame {

    protected String title;
    protected String platform;
    protected double price;
    protected int stock;

    public VideoGame(String title, String platform, double price, int stock) {
        this.title = title;
        this.platform = platform;
        this.price = price;
        this.stock = stock;
    }



    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor a 0");
        }
        this.price = price;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        if (stock < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo");
        }
        this.stock = stock;
    }


    public abstract double calculateFinalPrice();


    public String getType() {
        return this.getClass().getSimpleName();
    }


    @Override
    public String toString() {
        return "🎮 [" + getType() + "]\n" +
                "Título: " + title + "\n" +
                "Plataforma: " + platform + "\n" +
                "Precio base: $" + price + "\n" +
                "Stock: " + stock + "\n" +
                "-------------------------";
    }
}