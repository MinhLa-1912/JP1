package com.entertainment.system;

import com.entertainment.books.EntertainmentBook;

import java.util.ArrayList;
import java.util.List;
import com.entertainment.books.EntertainmentBook;

public class BookCollection {
    private List<EntertainmentBook> books;

    public BookCollection () {
        books = new ArrayList<>();
    }

    public void addBook() {
        EntertainmentBook book = new EntertainmentBook();
        book.inputDetails();
        books.add(book);
        System.out.println("Book added succussfully");
    }

    public void showAllBook() {
        if (books.isEmpty()) {
            System.out.println("No book");
        }
        for (EntertainmentBook book : books) {
            book.displayDetails();
            System.out.println();
        }
    }
}
