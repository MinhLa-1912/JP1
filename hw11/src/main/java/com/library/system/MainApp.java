package com.library.system;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import com.library.literature.Novel;

public class MainApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LiteratureArchive archive = new LiteratureArchive();

        while (true) {
            System.out.println("\n=== LITERATURE ARCHIVE MENU ===");
            System.out.println("1. Add Novel");
            System.out.println("2. Show All Novels");
            System.out.println("3. Rate a Novel");
            System.out.println("4. Show Classics");
            System.out.println("5. Show Novels Sorted by Rating");
            System.out.println("6. Exit");
            System.out.print("Your choice: ");

            int choice;
            try {
                choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1:
                        archive.addWork();
                        break;
                    case 2:
                        archive.showAllWorks();
                        break;
                    case 3:
                        System.out.print("Enter Novel Title to Rate: ");
                        String title = scanner.nextLine();
                        System.out.print("Enter Rating (0.0-5.0): ");
                        double score = scanner.nextDouble();
                        scanner.nextLine();
                        archive.rateWorkByTitle(title, score);
                        break;
                    case 4:
                        List<Novel> classics = archive.getClassics();
                        if (classics.isEmpty()) {
                            System.out.println("No classic novel");
                        } else {
                            System.out.println("Classic Novels:");
                            for (Novel novel : classics) {
                                novel.displayDetails();
                                System.out.println();
                            }
                        }
                        break;
                    case 5:
                        archive.sortWorkByRatingDescending();
                        break;
                    case 6:
                        System.out.println("Exiting programm...");
                        scanner.close();
                        System.exit(0);
                    default:
                        System.out.println("Invalid input, must be from 1-6");
                }

            } catch (java.util.InputMismatchException e) {
                System.out.println("Error: Please enter a number");
                scanner.nextLine();
            }
        }
    }
}
