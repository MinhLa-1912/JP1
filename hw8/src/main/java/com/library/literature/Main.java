package com.library.literature;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LiteratureManager manager = new LiteratureManager();

        while (true) {
            System.out.println("\n=== MENU QUẢN LÝ VĂN HỌC ===");
            System.out.println("1. Thêm tác phẩm");
            System.out.println("2. Hiển thị tất cả tác phẩm");
            System.out.println("3. Tìm tác phẩm dài nhất");
            System.out.println("4. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            int choice;

            try {
                choice = scanner.nextInt();
                scanner.nextLine();
                switch (choice) {
                    case 1:
                        manager.addWork();
                        break;
                    case 2:
                        manager.showAllWorks();
                        break;
                    case 3:
                        manager.findLongestWork();
                        break;
                    case 4:
                        System.out.println("Đang thoát chương trình...");
                        scanner.close();
                        System.exit(0);
                    default:
                        System.out.println("Invalid choice, please try again");
                }
            } catch (java.util.InputMismatchException e) {
                System.out.println("Please enter a integer number");
                scanner.nextLine();
            }
        }

    }
}