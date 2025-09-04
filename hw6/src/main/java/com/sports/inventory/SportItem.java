package com.sports.inventory;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class SportItem implements ISportItem {
    private String name;
    private String category;
    private double price;
    private int quantity;

    public SportItem(){}

    public SportItem(String name, String category, double price, int quantity) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public void inputDetail(){
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        try {
            do {
                System.out.println("Enter name:");
                name = reader.readLine().trim();
                if (name.length() < 3) {
                    System.out.println("Name must be at least 3 characters");
                }
            } while (name.length() < 3);

            System.out.println("Enter categories");
            category = reader.readLine().trim();

            do {
                System.out.println("Enter price");
                price = Double.parseDouble(reader.readLine().trim());
                if (price < 0) {
                    System.out.println("Price must be greater than 0");
                }
            } while (price < 0);

            do {
                System.out.println("Enter quantity:");
                quantity = Integer.parseInt(reader.readLine().trim());
                if (quantity < 1) {
                    System.out.println("Quantity must be greater than 0");
                }
            } while (quantity < 1);
        } catch (IOException | NumberFormatException e){
            System.out.println("Error loading input: " + e.getMessage());
            System.exit(1);
        }
    }

    @Override
    public void displayDetail(){
        System.out.println("Name: " + name);
        System.out.println("Category: " + category);
        System.out.println("Price: $" + price);
        System.out.println("Quantity: " + quantity);
    }

    public void calculateTotalValue() {
        double totalValue = price * quantity;
        System.out.println("The total value for " + quantity + " units of " + name + " is $" + totalValue);
    }
}
