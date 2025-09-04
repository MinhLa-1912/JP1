package com.library.literature;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class LiteraryWork implements ILiteraryWork {
    private String title;
    private String author;
    int publicationYear;
    int pageCount;

    public LiteraryWork() {}

    public LiteraryWork(String title, String author, int publicationYear, int pageCount) {
        this.title = title;
        this.author = author;
        this.publicationYear = publicationYear;
        this.pageCount = pageCount;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }

    public int getPageCount() {
        return pageCount;
    }

    public void setPageCount(int pageCount) {
        this.pageCount = pageCount;
    }

    @Override
    public void inputDetails(){
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        try {
            do {
                System.out.println("Enter title: ");
                title = reader.readLine().trim();
                if (title.length() < 3) {
                    System.out.println("Title must have more than 3 characters");
                }
            } while (title.length() < 3);

            do {
                System.out.println("Enter author");
                author = reader.readLine().trim();
                if (author.length() < 8) {
                    System.out.println("Author name must have more than 8 characters");
                }
            } while (author.length() < 8);

            int currentYear = java.time.Year.now().getValue();
            do {
                System.out.println("Enter publication year: ");
                publicationYear = Integer.parseInt(reader.readLine().trim());
                if (publicationYear < 1500 || publicationYear > currentYear) {
                    System.out.println("Publication year must after 1000 and before " + currentYear);
                }
            } while (publicationYear < 1500 || publicationYear > currentYear);
            do {
                System.out.println("Enter pages: ");
                pageCount = Integer.parseInt(reader.readLine().trim());
                if (pageCount <= 0) {
                    System.out.println("Pages must be greater than 0");
                }
            } while (pageCount <= 0);
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error during input" + e.getMessage());
            System.exit(1);
        }
    }

    @Override
    public void displayDetails() {
        System.out.println("Tên tác phẩm: " + title);
        System.out.println("Tác giả: " + author);
        System.out.println("Năm xuất bản: " + publicationYear);
        System.out.println("Số trang: " + pageCount);

        if(isClassic()) {
            System.out.println("Literature " + title + "is a classic");
        } else {
            System.out.println("Literature " + title + "is a new");
        }
    }

    public boolean isClassic() {
        return publicationYear < 1970;
    }
}
