package com.gamezone.gamezone.model;

public class Sale {

    private String title;
    private int quantity;
    private double total;

    public Sale(String title, int quantity, double total) {
        this.title = title;
        this.quantity = quantity;
        this.total = total;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    @Override
    public String toString() {
        return "Sale{" +
                "title='" + title + '\'' +
                ", quantity=" + quantity +
                ", total=" + total +
                '}';
    }
}