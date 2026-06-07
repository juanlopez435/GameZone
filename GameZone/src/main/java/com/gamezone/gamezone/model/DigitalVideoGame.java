package com.gamezone.gamezone.model;

public class DigitalVideoGame extends VideoGame {

    private double sizeGB;

    public DigitalVideoGame(String title, String platform, double price, int stock, double sizeGB) {
        super(title, platform, price, stock);
        this.sizeGB = sizeGB;
    }

    public double getSizeGB() {
        return sizeGB;
    }

    public void setSizeGB(double sizeGB) {
        this.sizeGB = sizeGB;
    }

    @Override
    public double calculateFinalPrice() {
        if (sizeGB > 50) {
            return price + 5000;
        }
        return price;
    }

    @Override
    public String toString() {
        return "🎮 [" + getType() + "]\n" +
                "Título: " + title + "\n" +
                "Plataforma: " + platform + "\n" +
                "Precio base: $" + price + "\n" +
                "Stock: " + stock + "\n" +
                "Tamaño: " + sizeGB + " GB\n" +
                "Precio final: $" + calculateFinalPrice() + "\n" +
                "-------------------------";
    }
}