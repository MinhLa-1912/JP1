package com.jobs.test;

import com.jobs.recruitment.fulltime.FullTimeJobApplication;
import com.jobs.recruitment.internship.InternshipJobApplication;

import java.util.Arrays;
import java.util.Scanner;

public class JobApplicationTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        FullTimeJobApplication[] fullTimeJob = new FullTimeJobApplication[100];
        InternshipJobApplication[] internshipJobs = new InternshipJobApplication[100];
        int fullTimeCount = 0;
        int internshipCount = 0;

        while (true) {
            System.out.println("\n=== JOB RECRUITMENT MANAGEMENT SYSTEM ===");
            System.out.println("1. Input information for n Full-Time Job Applications");
            System.out.println("2. Input information for n Internship Job Applications");
            System.out.println("3. Display information of n Full-Time Job Applications (Sorted by annual salary descending)");
            System.out.println("4. Display information of n Internship Job Applications (Sorted by duration months ascending)");
            System.out.println("5. Exit");
            System.out.print("Your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Enter number of Full-Time Job Applications: ");
                    int nFulltime = scanner.nextInt();
                    for (int i = 0; i < nFulltime; i++) {
                        fullTimeJob[fullTimeCount] = new FullTimeJobApplication();
                        fullTimeJob[fullTimeCount].input();
                        fullTimeCount++;
                    }
                    break;
                case 2:
                    System.out.print("Enter number of Internship Job Applications: ");
                    int nInternship = scanner.nextInt();
                    for (int i = 0; i < nInternship; i++){
                        internshipJobs[nInternship] = new InternshipJobApplication();
                        internshipJobs[nInternship].input();
                        nInternship++;
                    }
                    break;
                case 3:
                    Arrays.sort(fullTimeJob, 0, fullTimeCount, (a , b) -> {
                        if (b == null || a == null) return 0;
                        return Double.compare(b.getAnnualSalary(), a.getAnnualSalary());
                    });
                    System.out.println("\nFull-Time Job Applications (Sorted by Annual Salary Descending):");
                    for (int i = 0; i < fullTimeCount; i++) {
                        if (fullTimeJob[i] != null) {
                            fullTimeJob[i].display();
                            System.out.println();
                        }
                    }
                    break;
                case 4:
                    Arrays.sort(internshipJobs, 0, internshipCount, (a, b) -> {
                        if (b == null || a == null) return 0;
                        return Integer.compare(b.getDurationMonths(), a.getDurationMonths());
                    });
                    System.out.println("\nInternship Job Applications (Sorted by Duration Months Ascending):");
                    for (int i = 0; i < internshipCount; i++) {
                        if (internshipJobs[i] != null) {
                            internshipJobs[i].display();
                            System.out.println();
                        }
                    }
                    break;
                case 5:
                    System.out.println("Exiting program...");
                    scanner.close();
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
