package presentation;

import model.Booking;
import model.Equipment;
import model.Room;
import model.User;
import service.BookingService;
import service.EquipmentService;
import service.RoomService;
import util.InputValidate;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class MenuEmployee {
    private static BookingService bookingService = new BookingService();
    private static EquipmentService equipmentService = new EquipmentService();
    public static void showEmployeeMenu(User user) {
        Scanner sc = new Scanner(System.in);
        while (true){
        System.out.println("=== MENU EMPLOYEE ===");
        System.out.println("1. Xem danh sách phòng trống");
        System.out.println("2. Đặt phòng");
        System.out.println("3. Xem lịch họp");
            System.out.println("0. Đăng xuất");
            int choice = InputValidate.getInteger(sc, "Chọn: ", "Lựa chọn không hợp lệ. Nhập lại!");

        if (choice == 1) {
            try {
                List<Room> rooms = bookingService.getEmptyRooms();
                if (rooms.isEmpty()) {
                    System.out.println("Hiện không có phòng nào trống.");
                } else {
                    System.out.println("=== Danh sách phòng trống ===");
                    for (Room r : rooms) {
                        System.out.println(r.getId() + " - " + r.getName() + " - Sức chứa: " + r.getCapacity());
                    }
                }
            } catch (Exception e) {
                System.out.println("Lỗi khi lấy danh sách phòng trống: " + e.getMessage());
            }

        } else if (choice == 2) {

            try {
                // kiểm tra trước khi cho đặt
                List<Room> rooms = bookingService.getEmptyRooms();
                if (rooms == null || rooms.isEmpty()) {
                    System.out.println("Không có phòng nào trống, không thể đặt phòng.");
                    continue; // quay về menu Employee
                }

                int roomId = InputValidate.getInteger(sc, "Nhập Room ID: ", "Room ID không hợp lệ. Nhập lại!");
                LocalDateTime start = InputValidate.getDateTime(sc, "Nhập thời gian bắt đầu");
                LocalDateTime end = InputValidate.getDateTime(sc, "Nhập thời gian kết thúc");

                // Hiển thị danh sách thiết bị khả dụng
                List<Equipment> eqList = equipmentService.getAllEquipment();
                System.out.println("=== Danh sách thiết bị khả dụng ===");
                for (Equipment eq : eqList) {
                    if ("AVAILABLE".equalsIgnoreCase(eq.getStatus()) && eq.getAvailableQuantity() > 0) {
                        System.out.println(eq.getId() + " - " + eq.getName() +
                                " (Khả dụng: " + eq.getAvailableQuantity() + ")");
                    }
                }

                // Nhập ID thiết bị muốn mượn
                System.out.print("Nhập ID các thiết bị muốn mượn (cách nhau dấu phẩy, bỏ trống nếu không mượn): ");
                String eqInput = sc.nextLine().trim();
                List<Integer> eqIds = new ArrayList<>();
                if (!eqInput.isEmpty()) {
                    for (String s : eqInput.split(",")) {
                        eqIds.add(Integer.parseInt(s.trim()));
                    }
                }

                boolean ok = bookingService.createBooking(user.getId(), roomId, start, end, eqIds);
                System.out.println(ok ? "Đặt phòng thành công (PENDING duyệt)" : "Đặt phòng thất bại");
            } catch (Exception e) {
                System.out.println("Lỗi khi đặt phòng: " + e.getMessage());
            }

        } else if (choice == 3) {
            List<Booking> myBookings = bookingService.getBookingsByUser(user.getId());
            if (myBookings == null || myBookings.isEmpty()) {
                System.out.println("Bạn chưa có lịch họp nào.");
            } else {
                System.out.println("=== Lịch họp của bạn ===");
                for (Booking b : myBookings) {
                    System.out.println("Booking " + b.getId() +
                            " - Phòng: " + b.getRoomId() +
                            " - Từ: " + b.getStartTime() +
                            " đến: " + b.getEndTime() +
                            " - Trạng thái: " + b.getStatus() +
                            " - Chuẩn bị: " + b.getPrepareStatus());
                }
            }

        } else if (choice == 0) {
            System.out.println("Đăng xuất. Quay về Main Menu.");
            MenuMain.main(new String[]{});
            break;

        }
        }
}
}