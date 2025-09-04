package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static Student[] students = new Student[100];
    private static int studentCount = 0;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while(true) {
            System.out.println("\n=== QUẢN LÝ THÔNG TIN SINH VIÊN ===");
            System.out.println("1. Thêm sinh viên mới");
            System.out.println("2. Hiển thị tất cả sinh viên");
            System.out.println("3. Tìm sinh viên có GPA cao nhất");
            System.out.println("4. Lọc sinh viên có GPA ≥ 3.5");
            System.out.println("5. Sắp xếp sinh viên theo GPA giảm dần");
            System.out.println("6. Thoát");
            System.out.print("Chọn chức năng (1-6): ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    displayAllStudent();
                    break;
                case 3:
                    findMaxGpaStudent();
                    break;
                case 4:
                    filterStudentsByGpa();
                    break;
                case 5:
                    sortStudentsByGpa();
                    break;
                case 6:
                    System.out.println("Thoat chuong trinh");
                    scanner.close();
                    System.exit(0);
                    break;
                default:
                    System.out.println("Lua chon k hop le");
            }
        }
    }

    private static void addStudent(){
        System.out.println("Nhap id: ");
        String id = scanner.nextLine();

        System.out.println("Nhap ten: ");
        String Fullname = scanner.nextLine();

        System.out.println("Nhap tuoi: ");
        int age = scanner.nextInt();

        System.out.println("Nhap gpa");
        double gpa = scanner.nextDouble();

        scanner.nextLine();

        students[studentCount] = new Student(id, Fullname, age, gpa);
        studentCount++;
        System.out.println("Add new student succesfull");
    }

    private static void displayAllStudent() {
        if(studentCount == 0){
            System.out.println("No student");
            return;
        }
        for (int i = 0; i < studentCount; i++) {
            System.out.println("Student" + (i + 1) + ":");
            students[i].displayInfo();
        }
    }

    private static void findMaxGpaStudent() {
        if (studentCount == 0) {
            System.out.println("No student");
        }
        Student maxGpaStudent = students[0];
        for (int i = 1; i < studentCount; i++) {
            if (students[i].getGpa() > maxGpaStudent.getGpa()) {
                maxGpaStudent = students[i];
            }
        }
        System.out.println("Student with max gpa:");
        maxGpaStudent.displayInfo();
    }

    private static void filterStudentsByGpa() {
        if (studentCount == 0) {
            System.out.println("No student");
            return;
        }
        boolean found = false;
        for (int i = 0; i < studentCount; i++) {
            if(students[i].getGpa() >= 3.5) {
                if(!found) {
                    System.out.println("Student with gpa >= 3.5:");
                    found = true;
                }
                students[i].displayInfo();
            }
        }
        if (!found) {
            System.out.println("No student with gpa >= 3.5");
        }
    }

    private static void sortStudentsByGpa() {
        if (studentCount == 0) {
            System.out.println("No student");
            return;
        }

        for (int i = 0; i < studentCount; i++) {
            for (int j = i + 1; j < studentCount; j++) {
                if (students[i].getGpa() < students[j].getGpa()) {
                    Student temp = students[i];
                    students[i] = students[j];
                    students[j] = temp;
                }
            }
        }
        System.out.println("Student list after sort bu gpa:");
        displayAllStudent();
    }
}