package com.library;

import java.util.ArrayList;
import java.util.Scanner;

public class LibraryManager {
    private ArrayList<Book> books;
    private Scanner scanner;

    public LibraryManager(){
        books = new ArrayList<>();
        scanner = new Scanner(System.in);
    }

    public void run(){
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
                scanner.nextLine(); // Clear buffer
                switch (choice) {
                    case 1:
                        addBook();
                        break;
                    case 2:
                        displayBooks();
                        break;
                    case 3:
                        searchBooks();
                        break;
                    case 4:
                        System.out.println("Đang thoát chương trình...");
                        scanner.close();
                        System.exit(0);
                    default:
                        System.out.println("Lựa chọn không hợp lệ! Vui lòng thử lại.");
                }
            } catch (java.util.InputMismatchException e) {
                System.out.println("Lỗi: Vui lòng nhập số nguyên!");
                scanner.nextLine();
            }
        }
    }

    private void addBook() {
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
                if (price <= 0){
                    System.out.println("Price must be greater than 0");
                }
            } while (price <= 0);
            scanner.nextLine();
        } catch (java.util.InputMismatchException e) {
            System.out.println("Lỗi: Dữ liệu nhập không hợp lệ! Vui lòng nhập lại.");
            scanner.nextInt();
        }
    }

    private void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books");
            return;
        }
        for (Book book : books) {
            System.out.println(book.toString());
        }
    }

    private void searchBooks() {
        System.out.print("Nhập từ khóa tìm kiếm: ");
        String keyword = scanner.nextLine().toLowerCase();
        boolean found = false;
        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(keyword)) {
                System.out.println(book.toString());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No matches with " +keyword);
        }
    }

    public static void main(String[] args) {
        LibraryManager manager = new LibraryManager();
        manager.run();
    }
}
