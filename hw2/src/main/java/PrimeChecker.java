import java.util.Scanner;

public class PrimeChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Nhập số
        System.out.print("Nhập một số nguyên dương: ");
        int number = scanner.nextInt();

        // Kiểm tra số âm
        if (number <= 0) {
            System.out.println("Vui lòng nhập số nguyên dương!");
        } else {
            boolean isPrime = true;
            // Kiểm tra số nguyên tố với for loop
            for (int i = 2; i <= Math.sqrt(number); i++) {
                if (number % i == 0) {
                    isPrime = false;
                    break;
                }
            }

            // Hiển thị kết quả
            if (isPrime && number > 1) {
                System.out.println(number + " là số nguyên tố!");
            } else {
                System.out.println(number + " không phải là số nguyên tố!");
            }
        }

        scanner.close();
    }
}