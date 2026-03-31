package presentation;

import model.Booking;
import model.User;
import service.SupportService;
import util.InputValidate;

import java.util.List;
import java.util.Scanner;

public class MenuSupportStaff {
    private static SupportService supportService = new SupportService();

    public static void showSupportMenu(User staff) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("=== MENU SUPPORT STAFF ===");
            System.out.println("1. Xem công việc được phân công");
            System.out.println("2. Cập nhật trạng thái chuẩn bị");
            System.out.println("0. Đăng xuất");
            int choice = InputValidate.getInteger(sc, "Chọn: ", "Lựa chọn không hợp lệ!");

            switch (choice) {
                case 1 -> {
                    List<Booking> tasks = supportService.getAssignedBookings(staff.getId());
                    System.out.println("=== Công việc được phân công ===");
                    for (Booking b : tasks) {
                        System.out.println("Booking " + b.getId() + " - Room " + b.getRoomId() +
                                " - Trạng thái chuẩn bị: " + b.getStatus());
                    }
                }
                case 2 -> {
                    int id = InputValidate.getInteger(sc, "Nhập ID booking cần cập nhật: ", "ID không hợp lệ!");
                    System.out.println("1. PREPARING");
                    System.out.println("2. READY");
                    System.out.println("3. MISSING_EQUIPMENT");
                    int stChoice = InputValidate.getInteger(sc, "Chọn trạng thái: ", "Lựa chọn không hợp lệ!");
                    String status = switch (stChoice) {
                        case 1 -> "PREPARING";
                        case 2 -> "READY";
                        case 3 -> "MISSING_EQUIPMENT";
                        default -> "PREPARING";
                    };
                    boolean ok = supportService.updatePrepareStatus(id, status);
                    System.out.println(ok ? "Cập nhật thành công!" : "Cập nhật thất bại!");
                }
                case 0 -> {
                    MenuMain.main(new String[]{});
                    return;
                }
            }
        }
    }
}