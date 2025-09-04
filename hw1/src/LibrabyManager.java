package com.library;

import Java.util.Scanner;

import java.util.ArrayList;
import java.util.Scanner;

public class LibrabyManager {
    private ArrayList<Book> books;
    private Scanner scanner;

    public LibrabyManager() {
        books = new ArrayList<>();
        scanner = new Scanner(System.in);
    }

    public void run() {
        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Thêm sách mới");
            System.out.println("2. Hiển thị danh sách sách");
            System.out.println("3. Tìm kiếm sách theo tên");
            System.out.println("4. Thoát");
            System.out.println("=================");
            System.out.print("Nhập lựa chọn (1-4): ");

            int choice;
            try {
                choice = scanner.nextInt();
                scanner.nextLine();
                switch(choice) {
                    case 1:
                        addBook();
                        break;
                    case 2:
                        displayBook();
                        break;
                    case 3:
                        searchBook();
                        break;
                    case 4:
                        System.out.println("Đang thoát chương trình...");
                        scanner.close();
                        System.exit(0);
                    default:
                        System.out.println("Lua chon k hop le, vui long thu lai!");
                } catch (java.util.InputMismatchException e) {
                    System.out.println("Vui long nhap so nguyen");
                    scanner.nextLine()
                }
            }
        }
    }

    private void addBook(){
        try {
            System.out.print("Nhập ID sách: ");
            int id = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Nhập tiêu đề sách: ");
            String title = scanner.nextLine();

            System.out.print("Nhập tác giả: ");
            String author = scanner.nextLine();

            double price;

            do {
                System.out.print("Nhập giá sách: ");
                price = scanner.nextDouble();
                if (price <= 0) {
                    System.out.println("Price must be greater than 0");
                }
            } while (price <= 0);
            scanner.nextLine();

            Books book = new Book(id, title, author, price);
            books.add(book);
            System.out.println("Đã thêm sách thành công!");
        } catch (java.util.InputMismatchException e) {
            System.out.println("Lỗi: Dữ liệu nhập không hợp lệ! Vui lòng nhập lại.");
            scanner.nextLine();
        }
    }

    private void displayBook(){
        if (books.isEmpty()) {
            System.out.println("Danh sách sách trống!");
            return;
        }

        for (Book book : books) {
            System.out.println(books.toString());
        }
    }

    private void searchBook(){

    }
}
