package presentation;

import model.Booking;
import model.Room;
import model.Equipment;
import model.User;
import service.AdminService;
import service.RoomService;
import service.EquipmentService;
import service.UserService;
import util.InputValidate;
import util.ValidationUtil;

import java.util.List;
import java.util.Scanner;

public class MenuAdmin {
    private static RoomService roomService = new RoomService();
    private static EquipmentService equipmentService = new EquipmentService();
    private static UserService userService = new UserService();
    private static AdminService adminService = new AdminService();
    public static void showAdminMenu() {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== MENU ADMIN ===");
            System.out.println("1. Quản lý phòng họp");
            System.out.println("2. Quản lý thiết bị di động");
            System.out.println("3. Tạo tài khoản Support Staff");
            System.out.println("4. Quản lý booking (phê duyệt)");
            System.out.println("0. Đăng xuất");
            choice = InputValidate.getInteger(sc, "Chọn: ", "Lựa chọn không hợp lệ. Nhập lại!");

            switch (choice) {
                case 1 -> manageRooms(sc);
                case 2 -> manageEquipment(sc);
                case 3 -> createSupportStaff(sc);
                case 4 -> manageBookings(sc);
                case 0 -> MenuMain.main(new String[]{});
                default -> System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 0);
    }

    private static void manageRooms(Scanner sc) {
        System.out.println("\n--- Quản lý Phòng họp ---");
        System.out.println("1. Thêm phòng");
        System.out.println("2. Sửa phòng");
        System.out.println("3. Xóa phòng");
        System.out.println("4. Xem danh sách phòng");
        System.out.println("0. Thoát");
        int choice = InputValidate.getInteger(sc, "Chọn: ", "Lựa chọn không hợp lệ. Nhập lại!");

        switch (choice) {
            case 1 -> {
                String name = InputValidate.getString(sc, "Tên phòng: ");
                int capacity = InputValidate.getInteger(sc, "Sức chứa: ", "Sức chứa không hợp lệ. Nhập lại!");
                String location = InputValidate.getString(sc, "Vị trí: ");
                String fixedEq = InputValidate.getString(sc, "Thiết bị cố định: ");

                Room room = new Room(0, name, capacity, location, fixedEq);
                boolean ok = roomService.addRoom(room);
                System.out.println(ok ? "Thêm phòng thành công!" : "Thêm phòng thất bại!");
            }
            case 2 -> {
                int id = InputValidate.getInteger(sc, "ID phòng cần sửa: ", "ID phòng không hợp lệ. Nhập lại!");
                String name = InputValidate.getString(sc, "Tên mới: ");
                int capacity = InputValidate.getInteger(sc, "Sức chứa mới: ", "Sức chứa không hợp lệ. Nhập lại!");
                String location = InputValidate.getString(sc, "Vị trí mới: ");
                String fixedEq = InputValidate.getString(sc, "Thiết bị cố định mới: ");

                Room room = new Room(id, name, capacity, location, fixedEq);
                boolean ok = roomService.updateRoom(room);
                System.out.println(ok ? "Cập nhật thành công!" : "Cập nhật thất bại!");
            }
            case 3 -> {
                int id = InputValidate.getInteger(sc, "Nhập ID phòng cần xóa: ", "ID phòng không hợp lệ. Nhập lại!");
                boolean ok = roomService.deleteRoom(id);
                System.out.println(ok ? "Xóa thành công!" : "Xóa thất bại!");
            }
            case 4 -> {
                List<Room> rooms = roomService.getAllRooms();
                System.out.println("Danh sách phòng:");
                for (Room r : rooms) {
                    System.out.println(r.getId() + " - " + r.getName() + " - Sức chứa: " + r.getCapacity());
                }
            }
            case 0 -> {
                return;
            }
        }
    }

    private static void manageEquipment(Scanner sc) {
        System.out.println("\n--- Quản lý Thiết bị ---");
        System.out.println("1. Thêm thiết bị");
        System.out.println("2. Sửa thiết bị");
        System.out.println("3. Xóa thiết bị");
        System.out.println("4. Xem danh sách thiết bị");
        System.out.println("0. Thoát");
        int choice = InputValidate.getInteger(sc, "Chọn: ", "Lựa chọn không hợp lệ. Nhập lại!");

        switch (choice) {
            case 1 -> {
                String name = InputValidate.getString(sc, "Tên thiết bị: ");
                int total = InputValidate.getInteger(sc, "Tổng số lượng: ", "Số lượng không hợp lệ. Nhập lại!");
                int available = InputValidate.getInteger(sc, "Số lượng khả dụng: ", "Số lượng không hợp lệ. Nhập lại!");
                String status = InputValidate.getString(sc, "Trạng thái (AVAILABLE/BROKEN): ");

                Equipment eq = new Equipment(0, name, total, available, status);
                boolean ok = equipmentService.addEquipment(eq);
                System.out.println(ok ? "Thêm thiết bị thành công!" : "Thêm thiết bị thất bại!");
            }
            case 2 -> {
                int id = InputValidate.getInteger(sc, "ID thiết bị cần sửa: ", "ID không hợp lệ. Nhập lại!");
                String name = InputValidate.getString(sc, "Tên mới: ");
                int total = InputValidate.getInteger(sc, "Tổng số lượng mới: ", "Số lượng không hợp lệ. Nhập lại!");
                int available = InputValidate.getInteger(sc, "Số lượng khả dụng mới: ", "Số lượng không hợp lệ. Nhập lại!");
                String status = InputValidate.getString(sc, "Trạng thái mới (AVAILABLE/BROKEN): ");

                Equipment eq = new Equipment(id, name, total, available, status);
                boolean ok = equipmentService.updateEquipment(eq);
                System.out.println(ok ? "Cập nhật thiết bị thành công!" : "Cập nhật thất bại!");
            }
            case 3 -> {
                int id = InputValidate.getInteger(sc, "Nhập ID thiết bị cần xóa: ", "ID không hợp lệ. Nhập lại!");
                boolean ok = equipmentService.deleteEquipment(id);
                System.out.println(ok ? "Xóa thiết bị thành công!" : "Xóa thất bại!");
            }
            case 4 -> {
                List<Equipment> list = equipmentService.getAllEquipment();
                System.out.println("Danh sách thiết bị:");
                for (Equipment eq : list) {
                    System.out.println(eq.getId() + " - " + eq.getName() +
                            " - Tổng: " + eq.getTotalQuantity() +
                            " - Khả dụng: " + eq.getAvailableQuantity() +
                            " - Trạng thái: " + eq.getStatus());
                }
            }
            case 0 -> {
                return;
            }
        }
    }

    private static void createSupportStaff(Scanner sc) {
        System.out.println("\n--- Tạo tài khoản Support Staff ---");
        String username;
        while (true) {
            System.out.print("Username: ");
            username = sc.nextLine().trim();

            if (!ValidationUtil.validateUsername(username)) {
                System.out.println("Username không hợp lệ (>=3 ký tự, chỉ chữ/số). Nhập lại!");
                continue;
            }

            if (userService.existsByUsername(username)) {
                System.out.println("Username đã tồn tại, vui lòng nhập lại!");
                continue;
            }
            break; // hợp lệ và chưa tồn tại
        }
        String password;
        while (true) {
            System.out.print("Password: ");
            password = sc.nextLine().trim();
            if (ValidationUtil.validatePassword(password)) break;
            System.out.println("Password phải >= 6 ký tự. Nhập lại!");
        }

        String dept;
        while (true) {
            System.out.print("Department: ");
            dept = sc.nextLine().trim();
            if (ValidationUtil.validateDepartment(dept)) break;
            System.out.println("Department không hợp lệ (chỉ chữ cái và khoảng trắng). Nhập lại!");
        }

        String phone;
        while (true) {
            System.out.print("Phone: ");
            phone = sc.nextLine().trim();
            if (ValidationUtil.validatePhone(phone)) break;
            System.out.println("Số điện thoại không hợp lệ (9–11 chữ số). Nhập lại!");
        }

        boolean ok = userService.registerSupportStaff(username, password, dept, phone);
        System.out.println(ok ? "Tạo tài khoản Support Staff thành công!" : "Thất bại!");
    }

    private static void manageBookings(Scanner sc) {
        System.out.println("\n--- Quản lý Booking ---");
        System.out.println("1. Xem danh sách booking PENDING");
        System.out.println("2. Duyệt booking");
        System.out.println("3. Từ chối booking");
        System.out.println("0. Thoát");
        int choice = InputValidate.getInteger(sc, "Chọn: ", "Lựa chọn không hợp lệ!");

        switch (choice) {
            case 1 -> {
                List<Booking> pending = adminService.getPendingBookings();
                if (pending == null || pending.isEmpty()) {
                    System.out.println("Không có booking nào đang chờ duyệt.");
                } else {
                    System.out.println("=== Booking PENDING ===");
                    for (Booking b : pending) {
                        System.out.println("ID: " + b.getId() + " - Room: " + b.getRoomId() +
                                " - User: " + b.getUserId() + " - Từ " + b.getStartTime() + " đến " + b.getEndTime());
                    }
                }
            }
            case 2 -> {
                int id = InputValidate.getInteger(sc, "Nhập ID booking cần duyệt: ", "ID không hợp lệ!");

                // Hiển thị danh sách Support Staff
                List<User> staffList = userService.getSupportStaff();
                if (staffList.isEmpty()) {
                    System.out.println("Chưa có Support Staff nào để phân công.");
                    return;
                }

                System.out.println("=== Danh sách Support Staff ===");
                for (User u : staffList) {
                    System.out.println("ID: " + u.getId() +
                            " - Username: " + u.getUsername() +
                            " - Dept: " + u.getDepartment() +
                            " - Phone: " + u.getPhone());
                }

                int staffId = InputValidate.getInteger(sc, "Nhập ID Support Staff: ", "ID không hợp lệ!");
                boolean ok = adminService.approveBooking(id, staffId);
                System.out.println(ok ? "Duyệt thành công!" : "Duyệt thất bại!");
            }
            case 3 -> {
                int id = InputValidate.getInteger(sc, "Nhập ID booking cần từ chối: ", "ID không hợp lệ!");
                boolean ok = adminService.rejectBooking(id);
                System.out.println(ok ? "Từ chối thành công!" : "Từ chối thất bại!");
            }
            case 4 -> {
                return;
            }
        }
    }
}
