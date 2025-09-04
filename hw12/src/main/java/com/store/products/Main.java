package com.store.products;

import com.store.system.StoreManagement;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StoreManagement product = new StoreManagement();

        while (true) {
            System.out.println("=== MENU QUẢN LÝ SẢN PHẨM ===");
            System.out.println("1. Thêm sản phẩm");
            System.out.println("2. Hiển thị tất cả sản phẩm");
            System.out.println("3. Kiểm tra hàng tồn kho thấp");
            System.out.println("4. Thoát");
            System.out.println("Lựa chọn của bạn: ");

            int choice;
            try {
                choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1:
                        product.addProduct();
                        break;
                    case 2:
                        product.showAllProduct();
                        break;
                    case 3:
                        product.checkLowStock();
                        break;
                    case 4:
                        System.out.println("Exiting...");
                        scanner.close();
                        System.exit(0);
                }
            } catch (java.util.InputMismatchException e) {
                System.out.println("Please enter a integer number");
                scanner.nextLine();
            }
        }
    }
}