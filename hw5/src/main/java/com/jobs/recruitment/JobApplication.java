package com.jobs.recruitment;

public abstract class JobApplication {
    protected String applicationId;
    protected String jobTitle;
    protected String applicationDate;
    protected int numberOfApplicants;

    public JobApplication() {}

    public JobApplication(String applicationId, String jobTitle, String applicationDate, int numberOfApplicants) {
        this.applicationId = applicationId;
        this.jobTitle = jobTitle;
        this.applicationDate = applicationDate;
        this.numberOfApplicants = numberOfApplicants;
    }

    public String getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(String applicationId) {
        this.applicationId = applicationId;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public String getApplicationDate() {
        return applicationDate;
    }

    public void setApplicationDate(String applicationDate) {
        this.applicationDate = applicationDate;
    }

    public int getNumberOfApplicants() {
        return numberOfApplicants;
    }

    public void setNumberOfApplicants(int numberOfApplicants) {
        this.numberOfApplicants = numberOfApplicants;
    }

    public abstract void input();
    public abstract void display();
}
