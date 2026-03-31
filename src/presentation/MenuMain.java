package presentation;

import model.User;
import service.UserService;
import util.InputValidate;
import util.ValidationUtil;

import java.util.Scanner;

public class MenuMain {
    private static UserService userService = new UserService();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== HỆ THỐNG QUẢN LÝ PHÒNG HỌP ===");
        System.out.println("1. Đăng ký Employee");
        System.out.println("2. Đăng nhập");
        int choice = InputValidate.getInteger(sc, "Chọn: ", "Lựa chọn không hợp lệ. Nhập lại!");
        if (choice == 1) {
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
//                while (true) {
//                    System.out.print("Department: ");
                    dept = InputValidate.getString(sc, "Department: ");
//                    if (ValidationUtil.validateDepartment(dept)) break;
//                    System.out.println("Department không hợp lệ (chỉ chữ cái và khoảng trắng). Nhập lại!");
//                }

                String phone;
                while (true) {
                    System.out.print("Phone: ");
                    phone = sc.nextLine().trim();
                    if (ValidationUtil.validatePhone(phone)) break;
                    System.out.println("Số điện thoại không hợp lệ (9–11 chữ số). Nhập lại!");
                }

                boolean ok = userService.registerEmployee(username, password, dept, phone);
                System.out.println(ok ? "Đăng ký thành công!" : "Đăng ký thất bại!");
                main(args);
            } else if (choice == 2) {
                // Đăng nhập với validation
            String username;
            while (true) {
                System.out.print("Username: ");
                username = sc.nextLine().trim();

                if (!ValidationUtil.validateUsername(username)) {
                    System.out.println("Username không hợp lệ (>=3 ký tự, chỉ chữ/số). Nhập lại!");
                    continue;
                }

                if (!userService.existsByUsername(username)) {
                    System.out.println("Username không tồn tại, vui lòng nhập lại!");
                    continue;
                }
                break; // hợp lệ và tồn tại
            }
                while (true) {
                    String password;
                    while (true) {
                        System.out.print("Password: ");
                        password = sc.nextLine().trim();
                        if (ValidationUtil.validatePassword(password)) break;
                        System.out.println("Password không hợp lệ. Nhập lại!");
                    }

                    User user = userService.login(username, password);
                    if (user != null) {
                        System.out.println("Đăng nhập thành công! Role: " + user.getRole());
                        // điều hướng
                        switch (user.getRole()) {
                            case "ADMIN" -> MenuAdmin.showAdminMenu();
                             case "EMPLOYEE" -> MenuEmployee.showEmployeeMenu(user);
                             case "SUPPORT" -> MenuSupportStaff.showSupportMenu(user);
                        }
                        break;
                    } else {
                        System.out.println("Sai password!");
                    }
                }
            }
        }
    }