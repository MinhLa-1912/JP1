package com.jobs.recruitment.internship;

import com.jobs.recruitment.JobApplication;
import java.util.Scanner;

public class InternshipJobApplication extends JobApplication {

    private int durationMonths;
    private double stipend;

    public InternshipJobApplication() {
        super();
    }

    public InternshipJobApplication(String applicationId,
                                    String jobTitle,
                                    String applicationDate,
                                    int numberOfApplicants,
                                    int durationMonths,
                                    double stipend) {
        super(applicationId, jobTitle, applicationDate, numberOfApplicants);
        this.durationMonths = durationMonths;
        this.stipend = stipend;
    }

    public int getDurationMonths() {
        return durationMonths;
    }

    public void setDurationMonths(int durationMonths) {
        this.durationMonths = durationMonths;
    }

    public double getStipend() {
        return stipend;
    }

    public void setStipend(double stipend) {
        this.stipend = stipend;
    }

    @Override
    public void input(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Application ID: ");
        super.applicationId = scanner.nextLine();
        System.out.print("Enter Job Title: ");
        super.jobTitle = scanner.nextLine();
        System.out.print("Enter Application Date (YYYY-MM-DD): ");
        super.applicationDate = scanner.nextLine();
        System.out.print("Enter Number of Applicants: ");
        super.numberOfApplicants = scanner.nextInt();
        System.out.print("Enter Duration Months: ");
        this.durationMonths = scanner.nextInt();
        System.out.print("Enter Stipend: ");
        this.stipend = scanner.nextDouble();
        scanner.nextLine();
    }

    @Override
    public void display(){
        System.out.println("Application ID: " + applicationId);
        System.out.println("Job Title: " + jobTitle);
        System.out.println("Application Date: " + applicationDate);
        System.out.println("Number of Applicants: " + numberOfApplicants);
        System.out.println("Duration Months: " + durationMonths);
        System.out.println("Stipend: " + stipend);
        System.out.println("Estimated total stipend: " +calculateTotalStipend());

    }

    private double calculateTotalStipend() {
        return durationMonths * stipend;
    }

}
