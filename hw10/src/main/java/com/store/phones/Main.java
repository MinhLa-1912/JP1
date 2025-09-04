package com.store.phones;

import com.store.system.PhoneStroreManagement;

import javax.imageio.plugins.tiff.ExifGPSTagSet;
import java.sql.SQLOutput;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PhoneStroreManagement store = new PhoneStroreManagement();

        while (true) {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Add Phone");
            System.out.println("2. Show All Phones");
            System.out.println("3. Find Most Expensive Phone");
            System.out.println("4. Exit");
            System.out.print("Your choice: ");

            int choice;
            try {
                choice = scanner.nextInt();
                scanner.nextLine();
                switch (choice) {
                    case 1:
                        store.addPhone();
                        break;
                    case 2:
                        store.showAllPhone();
                        break;
                    case 3:
                        store.findMostExpensive();
                        break;
                    case 4:
                        System.out.println("Exiting program...");
                        scanner.close();
                        System.exit(0);
                    default:
                        System.out.println("Invalid number, please choice from 1-4");
                }

            } catch (java.util.InputMismatchException e) {
                System.out.println("Please enter a number");
                scanner.nextLine();
            }
        }
    }


}