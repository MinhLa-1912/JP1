package com.store.products;

import java.util.Scanner;

public class Product {
    private String name;
    private String category;
    private double price;
    private int stock;

    public Product() {}

    public Product(String name, String category, double price, int stock) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.stock = stock;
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

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

     public void inputDetails() {
        Scanner scanner = new Scanner(System.in);

        do {
            System.out.println("Enter name: ");
            name = scanner.nextLine().trim();
            if (name.length() < 3) {
                System.out.println("Name must be more than 3 characters");
            }
        } while (name.length() < 3);

        do {
            System.out.println("Enter category: ");
            category = scanner.nextLine().trim();
            if (category.isEmpty()) {
                System.out.println("Category mustn't be empty");
            }
        } while (category.isEmpty());

        do {
            System.out.println("Enter price");
            price = scanner.nextDouble();
            if (price < 0) {
                System.out.println("Price must be greater than 0");
            }
        } while (price < 0);

        do {
            System.out.println("Enter stock:");
            stock = scanner.nextInt();
            if (stock < 0) {
                System.out.println("Stock must be more than 0");
            }
        } while (stock < 0);
    }

     public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("category: " + category);
        System.out.println("price: " + price);
        System.out.println("stock: " + stock);
    }
}
