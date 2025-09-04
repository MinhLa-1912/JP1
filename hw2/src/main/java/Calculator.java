import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            // Hiển thị menu
            System.out.println("\n=== MÁY TÍNH ĐƠN GIẢN ===");
            System.out.println("1. Cộng");
            System.out.println("2. Trừ");
            System.out.println("3. Nhân");
            System.out.println("4. Chia");
            System.out.println("5. Thoát");
            System.out.print("Chọn phép toán (1-5): ");

            choice = scanner.nextInt();

            if (choice >= 1 && choice <= 4) {
                // Nhập hai số
                System.out.print("Nhập số thứ nhất: ");
                int a = scanner.nextInt();
                System.out.print("Nhập số thứ hai: ");
                int b = scanner.nextInt();

                // Xử lý phép toán với switch-case
                switch (choice) {
                    case 1:
                        System.out.println(a + " + " + b + " = " + (a + b));
                        break;
                    case 2:
                        System.out.println(a + " - " + b + " = " + (a - b));
                        break;
                    case 3:
                        System.out.println(a + " * " + b + " = " + (a * b));
                        break;
                    case 4:
                        if (b != 0) {
                            System.out.println(a + " / " + b + " = " + (a / (double)b));
                        } else {
                            System.out.println("Lỗi: Không thể chia cho 0!");
                        }
                        break;
                }
            } else if (choice != 5) {
                System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 5); // Thoát khi chọn 5

        scanner.close();
        System.out.println("Đã thoát chương trình!");
    }
}