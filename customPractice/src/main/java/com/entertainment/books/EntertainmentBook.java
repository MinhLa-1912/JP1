package com.entertainment.books;

import java.util.Scanner;

public class EntertainmentBook implements IBook{

    private String title;
    private String genre;
    private int releaseYear;

    public EntertainmentBook(){};
    public EntertainmentBook(String title, String genre, int releaseYear) {
        this.title = title;
        this.genre = genre;
        this.releaseYear = releaseYear;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public int getReleaseYear() {
        return releaseYear;
    }

    public void setReleaseYear(int releaseYear) {
        this.releaseYear = releaseYear;
    }

    public void inputDetails() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter title: ");
        title = scanner.nextLine().trim();

        System.out.println("Enter genre: ");
        genre = scanner.nextLine().trim();

        System.out.println("Enter release year: ");
        releaseYear = scanner.nextInt();
    };
    public void displayDetails() {
        System.out.println("Title: " + title);
        System.out.println("Genre: " + genre);
        System.out.println("Release year: " + releaseYear);
    };
}
