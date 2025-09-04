package com.sports.system;

import com.sports.inventory.SportItem;

import java.util.ArrayList;

public class InventoryManager {
    private ArrayList<SportItem> items;
    public InventoryManager() {
        items = new ArrayList<>();
    }
    public void addItem(){
        SportItem item = new SportItem();
        item.inputDetail();
        items.add(item);
        item.calculateTotalValue();
        System.out.println("Item added successfully!");
    }

    public void showAllItem() {
        if (items.isEmpty()) {
            System.out.println("No items in inventory");
            return;
        }
        for (SportItem item : items) {
            item.displayDetail();
            item.calculateTotalValue();
            System.out.println();
        }
    }

    public void findMostExpensive() {
        if (items.isEmpty()) {
            System.out.println("No items in inventory");
            return;
        }
        SportItem mostExpensive = items.get(0);
        for (SportItem item : items) {
            if (item.getPrice() > mostExpensive.getPrice()) {
                mostExpensive = item;
            }
        }
        System.out.println("Most expensive item:");
        mostExpensive.displayDetail();
        mostExpensive.calculateTotalValue();
    }
}
