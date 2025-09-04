package com.jobs.recruitment.fulltime;

import com.jobs.recruitment.JobApplication;

import java.util.Scanner;

public class FullTimeJobApplication extends JobApplication {
    private double annualSalary;
    private String jobLocation;

    public FullTimeJobApplication() {
        super();
    }

    public FullTimeJobApplication(String applicationId,
                                  String jobTitle,
                                  String applicationDate,
                                  int numberOfApplicants,
                                  double annualSalary,
                                  String jobLocation) {
        super(applicationId, jobTitle, applicationDate, numberOfApplicants);
        this.annualSalary = annualSalary;
        this.jobLocation = jobLocation;
    }

    public double getAnnualSalary() {
        return annualSalary;
    }

    public void setAnnualSalary(double annualSalary) {
        this.annualSalary = annualSalary;
    }

    public String getJobLocation() {
        return jobLocation;
    }

    public void setJobLocation(String jobLocation) {
        this.jobLocation = jobLocation;
    }

    @Override
    public void input() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter application Id:");
        super.applicationId = scanner.nextLine();
        System.out.println("Enter job title Id:");
        super.jobTitle = scanner.nextLine();
        System.out.println("Enter application date:");
        super.applicationDate = scanner.nextLine();
        System.out.println("Enter number of applicants:");
        super.numberOfApplicants = scanner.nextInt();
        System.out.println("Enter annual salary");
        this.annualSalary = scanner.nextDouble();
        System.out.println("Enter job location");
        this.jobLocation = scanner.nextLine();

    };

    @Override
    public void display() {
        System.out.println("Application ID: " + applicationId);
        System.out.println("Job Title: " + jobTitle);
        System.out.println("Application Date: " + applicationDate);
        System.out.println("Number of Applicants: " + numberOfApplicants);
        System.out.println("Annual Salary: " + annualSalary);
        System.out.println("Job Location: " + jobLocation);
    };
}
