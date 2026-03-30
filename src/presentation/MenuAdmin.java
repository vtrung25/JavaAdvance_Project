package presentation;

import model.Room;
import model.Equipment;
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

    public static void showAdminMenu() {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== MENU ADMIN ===");
            System.out.println("1. Quản lý phòng họp");
            System.out.println("2. Quản lý thiết bị di động");
            System.out.println("3. Tạo tài khoản Support Staff");
            System.out.println("0. Thoát");
            choice = InputValidate.getInteger(sc, "Chọn: ", "Lựa chọn không hợp lệ. Nhập lại!");

            switch (choice) {
                case 1 -> manageRooms(sc);
                case 2 -> manageEquipment(sc);
                case 3 -> createSupportStaff(sc);
                case 0 -> System.out.println("Thoát menu Admin.");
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
        }
    }

    private static void manageEquipment(Scanner sc) {
        System.out.println("\n--- Quản lý Thiết bị ---");
        List<Equipment> list = equipmentService.getAllEquipment();
        for (Equipment eq : list) {
            System.out.println(eq.getId() + " - " + eq.getName() + " - Khả dụng: " + eq.getAvailableQuantity());
        }

        System.out.print("ID thiết bị cần cập nhật: ");
        int id = sc.nextInt(); sc.nextLine();
        System.out.print("Tên thiết bị: ");
        String name = sc.nextLine();
        System.out.print("Tổng số lượng: ");
        int total = sc.nextInt(); sc.nextLine();
        System.out.print("Số lượng khả dụng: ");
        int available = sc.nextInt(); sc.nextLine();
        System.out.print("Trạng thái (AVAILABLE/BROKEN): ");
        String status = sc.nextLine();

        Equipment eq = new Equipment(id, name, total, available, status);
        boolean ok = equipmentService.updateEquipment(eq);
        System.out.println(ok ? "Cập nhật thiết bị thành công!" : "Cập nhật thất bại!");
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
}
