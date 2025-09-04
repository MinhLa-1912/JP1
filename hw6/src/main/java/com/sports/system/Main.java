package com.sports.system;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        InventoryManager manager = new InventoryManager();

        while (true) {
            System.out.println("\n=== SPORTS INVENTORY MENU ===");
            System.out.println("1. Add Sport Item");
            System.out.println("2. Show All Items");
            System.out.println("3. Find Most Expensive Item");
            System.out.println("4. Exit");
            System.out.print("Your choice: ");

            int choice;
            try {
                choice = scanner.nextInt();
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a number!");
                scanner.nextLine();
                continue;
            }
            switch (choice) {
                case 1:
                    manager.addItem();
                    break;
                case 2:
                    manager.showAllItem();
                    break;
                case 3:
                    manager.findMostExpensive();
                    break;
                case 4:
                    System.out.println("Exiting program...");
                    scanner.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid choice! Please try again");
            }
        }
    }
}