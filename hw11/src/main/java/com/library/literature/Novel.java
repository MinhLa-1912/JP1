package com.library.literature;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Novel extends AbstractLiteraryWork{
    public Novel(String title, String author, int publicationYear, int pageCount) {
        super(title, author, publicationYear, pageCount);
    }

    @Override
    public void inputDetails() {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        try {
            do {
                System.out.println("Enter title: ");
                title = reader.readLine().trim();
                if (title.length() < 3) {
                    System.out.println("Title must be more than 3 characters");
                }
            } while (title.length() < 3);

            do {
                System.out.println("Enter author: ");
                author = reader.readLine().trim();
                if (author.length() < 3) {
                    System.out.println("Author must be more than 3 characters");
                }
            } while (author.length() < 3);

            int currentYear = java.time.Year.now().getValue();
            do {
                System.out.println("Enter publication year: ");
                publicationYear = Integer.parseInt(reader.readLine().trim());
                if (publicationYear < 1500 || publicationYear > currentYear) {
                    System.out.println("Publication year must be greater than 1500 or lower than now!");
                }
            } while (publicationYear < 1500 || publicationYear > currentYear);

            do {
                System.out.println("Enter pages: ");
                pageCount = Integer.parseInt(reader.readLine().trim());
                if (pageCount < 10) {
                    System.out.println("Pages must be more than 10");
                }
            } while (pageCount < 10);

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error during input: " + e.getMessage());
            System.exit(0);
        }
    };

    @Override
    public void displayDetails() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Publication Year: " + publicationYear);
        System.out.println("Page Count: " + pageCount);
        System.out.println("Rating: " + (rating > 0 ? rating : "Not yet rated"));
    };

    @Override
    public String getSummary() {
        return "'" + title + "' by " + "'" +author + "', " + pageCount + "pages";
    };

    public boolean isClassic() {
        return publicationYear < 1970;
    }

}
