package com.store.system;

import com.store.products.Product;

import java.util.ArrayList;
import java.util.List;

public class StoreManagement {
    private List<Product> products;
    public StoreManagement () {
        products = new ArrayList<>();
    }

    public void addProduct() {
        Product product = new Product();
        product.inputDetails();
        products.add(product);
        System.out.println("Add new product successfully");
    }

    public void showAllProduct() {
        if (products.isEmpty()) {
            System.out.println("No product");
        }
        for (Product product : products) {
            product.displayDetails();
            System.out.println();
        }
    }

    public void checkLowStock() {
        if (products.isEmpty()) {
            System.out.println("No product");
        }
        for (Product product : products) {
            if (product.getStock() < 5) {
                System.out.println("Product with stock < 5:");
                product.displayDetails();
                System.out.println();
            }
        }
    }
}
