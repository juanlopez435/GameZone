package com.gamezone.gamezone.model;

public class PhysicalVideoGame extends VideoGame {

    private boolean used;

    public PhysicalVideoGame(String title, String platform, double price, int stock, boolean used) {
        super(title, platform, price, stock);
        this.used = used;
    }

    public boolean isUsed() {
        return used;
    }

    public void setUsed(boolean used) {
        this.used = used;
    }

    @Override
    public double calculateFinalPrice() {
        if (used) {
            return price * 0.75;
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
                "Usado: " + used + "\n" +
                "Precio final: $" + calculateFinalPrice() + "\n" +
                "-------------------------";
    }
}