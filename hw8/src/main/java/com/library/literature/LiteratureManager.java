package com.library.literature;

import java.util.ArrayList;

public class LiteratureManager {
    private ArrayList<LiteraryWork> works;

    public LiteratureManager() {
        works = new ArrayList<>();
    }

    public void addWork() {
        LiteraryWork works = new LiteraryWork();
        works.inputDetails();
        works.inputDetails();
        System.out.println("Add new Literary succesfull");
    }

    public void showAllWorks() {
        if (works.isEmpty()) {
            System.out.println("No Literature");
            return;
        }
        for (LiteraryWork work : works) {
            work.displayDetails();
            System.out.println();
        }
    }

    public void findLongestWork() {
        if (works.isEmpty()) {
            System.out.println("No Literature");
            return;
        }

        LiteraryWork longest = works.get(0);
        for (LiteraryWork work : works) {
            if (work.getPageCount() > longest.getPageCount()) {
                longest = work;
            }
        }
        System.out.println("Longest Literature");
        longest.displayDetails();;
    }
}
