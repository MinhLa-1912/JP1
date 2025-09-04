package com.store.phones;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Phone implements IPhone {

    private String name;
    private String brand;
    private double price;
    private int quantity;

    public Phone() {};

    public Phone(String name, String brand, double price, int quantity) {
        this.name = name;
        this.brand = brand;
        this.price = price;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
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
     public void inputDetails() {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        try {
            do {
                System.out.println("Enter name: ");
                name = reader.readLine().trim();
                if (name.length() < 3) {
                    System.out.println("Name must be at least 3 characters");
                }
            } while (name.length() < 3);

            System.out.println("Enter brand: ");
            brand = reader.readLine().trim();

            do {
                System.out.println("Enter price: ");
                price = Double.parseDouble(reader.readLine().trim());
                if (price < 0) {
                    System.out.println("Price must be greater than 0");
                }
            } while (price < 0);

            do {
                System.out.println("Enter quantity: ");
                quantity = Integer.parseInt(reader.readLine().trim());
                if (quantity < 1) {
                    System.out.println("Quantity must be greater than 1");
                }
            } while (quantity < 1);
        } catch (IOException e) {
            System.err.println("Error during input: " + e.getMessage());
            System.exit(1);
        }
    };

    @Override
    public void displayDetails() {
        System.out.println("Phone name: " + name);
        System.out.println("Brand: " + brand);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
    };

    public void calculateTotalPrice() {
        double totalPrice = price * quantity;
        System.out.println("The total price for " + quantity + "units of " + name + "is " + totalPrice + "VND");
    }
}
