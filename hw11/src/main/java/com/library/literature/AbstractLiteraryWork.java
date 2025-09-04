package com.library.literature;

import com.library.base.IReviewable;

public abstract class AbstractLiteraryWork implements IReviewable {
    protected String title;
    protected String author;
    protected int publicationYear;
    protected int pageCount;
    protected double rating;

    public AbstractLiteraryWork(String title, String author, int publicationYear, int pageCount) {
        this.title = title;
        this.author = author;
        this.publicationYear = publicationYear;
        this.pageCount = pageCount;
        this.rating = 0.0;
    }

    // Getter and Setter methods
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

    public double getRating() {
        return rating;
    }

    @Override
    public void rate(double score) {
        if (score < 0.0 || score > 5.0) {
            throw new IllegalArgumentException("Rating must be between 0.0 and 5.0!");
        }
        this.rating = score;
    }

    // Abstract methods
    public abstract void inputDetails();
    public abstract void displayDetails();
    public abstract String getSummary();
}