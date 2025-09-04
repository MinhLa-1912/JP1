package org.example;

public class Student {
    private String id;
    private String Fullname;
    private int age;
    private double gpa;

    public Student(String id, String Fullname, int age, double gpa) {
        this.id = id;
        this.Fullname = Fullname;
        this.age = age;
        this.gpa = gpa;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFullname() {
        return Fullname;
    }

    public void setFullname(String fullname) {
        Fullname = fullname;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    public void displayInfo() {
        System.out.println("Student id: " + id);
        System.out.println("Student fullname" + Fullname);
        System.out.println("Student age: " + age);
        System.out.println("Student gpa: " + gpa);
    }
}
