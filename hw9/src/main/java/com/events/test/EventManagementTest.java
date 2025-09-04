package com.events.test;

import com.events.types.privates.PrivateEvent;
import com.events.types.publics.PublicEvent;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

public class EventManagementTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PublicEvent[] publicEvents = new PublicEvent[100];
        PrivateEvent[] privateEvents = new PrivateEvent[100];
        int publicCount = 0;
        int privateCount = 0;

        while (true) {
            System.out.println("\nVui lòng chọn:");
            System.out.println("1. Nhập thông tin cho n Sự kiện Công cộng");
            System.out.println("2. Nhập thông tin cho n Sự kiện Riêng tư");
            System.out.println("3. Hiển thị thông tin các Sự kiện Công cộng (Sắp xếp theo giá vé tăng dần)");
            System.out.println("4. Hiển thị thông tin các Sự kiện Riêng tư (Sắp xếp theo tên người tổ chức A-Z)");
            System.out.println("5. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            int choice;
            try {
                choice = scanner.nextInt();
                scanner.nextInt();

                switch (choice) {
                    case 1:
                        System.out.print("Nhập số lượng sự kiện công cộng: ");
                        int publicNum = scanner.nextInt();
                        scanner.nextLine();
                        for (int i = 0; i < publicNum; i++) {
                            PublicEvent event = new PublicEvent();
                            event.input();
                            publicEvents[publicCount++] = event;
                        }
                        break;
                    case 2:
                        System.out.print("Nhập số lượng sự kiện riêng tư: ");
                        int privateNum = scanner.nextInt();
                        scanner.nextLine();
                        for (int i = 0; i < privateNum; i++) {
                            PrivateEvent event = new PrivateEvent();
                            event.input();
                            privateEvents[privateCount++] = event;
                        }
                        break;
                    case 3:
                        Arrays.sort(publicEvents, 0, publicCount, Comparator.comparingDouble(PublicEvent::getTicketPrice));
                        System.out.println("Danh sách Sự kiện Công cộng (sắp xếp theo giá vé tăng dần):");
                        for (int i = 0; i < publicCount; i++) {
                            if(publicEvents[i] != null) {
                                publicEvents[i].display();
                                System.out.println();
                            }
                        }
                        break;
                    case 4:
                        Arrays.sort(privateEvents, 0, privateCount, Comparator.comparing(PrivateEvent::getOrganizerName));
                        System.out.println("Danh sách Sự kiện Riêng tư (sắp xếp theo tên người tổ chức A-Z):");
                        for (int i = 0; i < privateCount; i++){
                            if(privateEvents[i] != null) {
                                privateEvents[i].display();
                                System.out.println();
                            }
                        }
                        break;
                    case 5:
                        System.out.println("Exiting...");
                        scanner.close();
                        System.exit(0);
                        break;
                    default:
                        System.out.println("Lựa chọn không hợp lệ! Vui lòng thử lại.");
                }
            } catch(java.util.InputMismatchException e) {
                System.out.println("Pleas enter an integer number");
                scanner.nextLine();
            }
        }
    }
}
