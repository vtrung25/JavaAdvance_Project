package util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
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

    public static LocalDateTime getDateTime(Scanner scanner, String suggestion, LocalDateTime startTime) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        while (true) {
            try {
                System.out.print(suggestion + " (định dạng yyyy-MM-dd HH:mm): ");
                String input = scanner.nextLine().trim();
                LocalDateTime dateTime = LocalDateTime.parse(input, formatter);

                // Validation: không cho phép nhập thời gian quá khứ
                if (dateTime.isBefore(LocalDateTime.now())) {
                    System.out.println("Thời gian không được ở quá khứ, vui lòng nhập lại!");
                    continue;
                }

                // Nếu đây là thời gian kết thúc, kiểm tra không được trước thời gian bắt đầu
                if (startTime != null && dateTime.isBefore(startTime)) {
                    System.out.println("Thời gian kết thúc không được trước thời gian bắt đầu!");
                    continue;
                }

                return dateTime;
            } catch (DateTimeParseException e) {
                System.out.println("Sai định dạng thời gian, vui lòng nhập lại!");
            }
        }
    }
}