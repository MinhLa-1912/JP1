import java.util.Scanner;

public class GeometryMenu {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            // Hiển thị menu
            System.out.println("\n=== MENU HÌNH HỌC ===");
            System.out.println("1. Tính chu vi và diện tích Hình vuông");
            System.out.println("2. Tính chu vi và diện tích Hình tròn");
            System.out.println("3. Thoát");
            System.out.print("Chọn hình (1-3): ");

            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Nhập cạnh hình vuông: ");
                    double side = scanner.nextDouble();
                    if (side > 0) {
                        double perimeter = 4 * side;
                        double area = side * side;
                        System.out.println("Chu vi: " + perimeter);
                        System.out.println("Diện tích: " + area);
                    } else {
                        System.out.println("Cạnh phải là số dương!");
                    }
                    break;
                case 2:
                    System.out.print("Nhập bán kính hình tròn: ");
                    double radius = scanner.nextDouble();
                    if (radius > 0) {
                        double perimeter = 2 * Math.PI * radius;
                        double area = Math.PI * radius * radius;
                        System.out.println("Chu vi: " + perimeter);
                        System.out.println("Diện tích: " + area);
                    } else {
                        System.out.println("Bán kính phải là số dương!");
                    }
                    break;
                case 3:
                    System.out.println("Thoát chương trình!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 3);

        scanner.close();
    }
}