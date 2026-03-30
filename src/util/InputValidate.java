package util;

import java.util.Scanner;

public class InputValidate {

    // Hàm nhập số nguyên an toàn
    public static int getInteger(Scanner scanner, String suggestion, String message) {
        while (true) {
            try {
                System.out.print(suggestion);
                String input = scanner.nextLine().trim();
                return Integer.parseInt(input); // parse sang số nguyên
            } catch (NumberFormatException e) {
                System.out.println(message);
            }
        }
    }

    // Hàm nhập số thực an toàn
//    public static double getDouble(Scanner scanner, String suggestion) {
//        while (true) {
//            try {
//                System.out.print(suggestion);
//                String input = scanner.nextLine().trim();
//                return Double.parseDouble(input);
//            } catch (NumberFormatException e) {
//                System.out.println("Vui lòng nhập một số thực hợp lệ!");
//            }
//        }
//    }

    // Hàm nhập chuỗi không rỗng
    public static String getString(Scanner scanner, String suggestion) {
        while (true) {
            System.out.print(suggestion);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Không được để trống, vui lòng nhập lại!");
        }
    }
}