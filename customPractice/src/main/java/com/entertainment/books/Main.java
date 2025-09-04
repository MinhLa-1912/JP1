package com.entertainment.books;

import com.entertainment.system.BookCollection;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BookCollection collection = new BookCollection();

        while (true) {
            System.out.println("\n=== MENU QUẢN LÝ SÁCH GIẢI TRÍ ===");
            System.out.println("1. Thêm sách");
            System.out.println("2. Hiển thị tất cả sách");
            System.out.println("3. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            int choice;
            try {
                choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1:
                        collection.addBook();
                        break;
                    case 2:
                        collection.showAllBook();
                        break;
                    case 3:
                        System.out.println("Exiting....");
                        scanner.close();
                        System.exit(0);
                    default:
                        System.out.println("Invalid number");
                }

            } catch (java.util.InputMismatchException e) {
                System.out.println("Please enter a integer number");
                scanner.nextLine();
            }

        }
    }
}