package org.example;

import java.util.Scanner;

public class StudentGradeAnalyzer {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhap so luong sinh vien: ");
        int numStudents = scanner.nextInt();

        if (numStudents <= 0) {
            System.out.println("So luong sinh vien phai lon hon 0");
            scanner.close();
            return;
        }

        float[] grades = new float[numStudents];

        for (int i = 0; i < numStudents; i++) {
            System.out.println("Nhap diem cho sinh vien thu " + (i + 1) + ":");
            grades[i] = scanner.nextFloat();

            if (grades[i] < 0 || grades[i] > 10) {
                System.out.println("Diem phai nam trong khoang 0 den 10");
                i--;
            }
        }

        float maxGrade = grades[0];
        float minGrade = grades[0];

        for (int i = 0; i < numStudents; i++){
            maxGrade = Math.max(maxGrade, grades[i]);
            minGrade = Math.min(minGrade, grades[i]);
        }

        float sum = 0;
        for (int i = 0; i < numStudents; i++) {
            sum += grades[i];
        }

        float average = sum / numStudents;

        System.out.println("Diem cao nhat: " + maxGrade);
        System.out.println("Diem thap nhat: " + minGrade);
        System.out.printf("Điểm trung bình: %.2f%n", average);
        System.out.println("Danh sach hoc vien tren diem trung binh:");

        boolean hasAboveAverage = false;
        for (int i = 0; i < numStudents; i++) {
            if (grades[i] >= 5) {
                if (!hasAboveAverage) {
                    System.out.println("Sinh vien: " + (i + 1) + ":" + grades[i]);
                    hasAboveAverage = true;
                } else {
                    System.out.println("Sinh vien: " + (i + 1) + ":" + grades[i]);
                }
            }
        }
        if (!hasAboveAverage) {
            System.out.println("Khong co sinh vien nao co diem tren trung binh");
        }

        scanner.close();
    }
}
