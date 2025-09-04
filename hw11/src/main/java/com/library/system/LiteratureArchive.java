package com.library.system;

import com.library.literature.Novel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;



public class LiteratureArchive {
    private ArrayList<Novel> works;
    public LiteratureArchive() {
        works = new ArrayList<>();
    }

    public void addWork() {
        Novel novel = new Novel("", "", 0, 0);
        novel.inputDetails();
        works.add(novel);
        System.out.println("Add new novel succeessfully");
    }

    public void showAllWorks() {
        if (works.isEmpty()) {
            System.out.println("No novel");
        }
        for (Novel work : works) {
            work.displayDetails();
            System.out.println();
        }
    }

    public void rateWorkByTitle(String title, double score) {
        for (Novel work : works) {
            if (work.getTitle().equalsIgnoreCase(title)) {
                try {
                    work.rate(score);
                    System.out.println("Rating updated for '" + title + "' to " + score);
                    return;
                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                    return;
                }
            }
        }
        System.out.println("Novel '" + title + "' not found!");
    }

    public void sortWorkByRatingDescending() {
        if (works.isEmpty()) {
            System.out.println("No novel");
            return;
        }
        Collections.sort(works, new Comparator<Novel>() {
            @Override
            public int compare (Novel w1, Novel w2) {
                return Double.compare(w2.getRating(), w1.getRating());
            }
        });
        System.out.println("Novels sorted by rating (descending):");
        showAllWorks();
    }

    public List<Novel> getClassics() {
        List<Novel> classics = new ArrayList<>();
        for (Novel work : works) {
            if (work.isClassic()) {
                classics.add(work);
            }
        }
        return classics;
    }
}
