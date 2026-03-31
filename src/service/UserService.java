package service;

import dao.UserDAO;
import model.User;
import util.PasswordUltil;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UserService {
    private UserDAO userDAO = new UserDAO();

    public UserService() {
        // Khi khởi tạo service, đảm bảo có admin
        ensureDefaultAdmin();
    }

    private void ensureDefaultAdmin() {
        try {
            if (!userDAO.existsByUsername("admin")) {
                User admin = new User(
                        0,
                        "admin",
                        // mật khẩu nên hash bằng BCrypt, ví dụ "admin123"
                        util.PasswordUltil.hashPassword("admin123"),
                        "ADMIN",
                        "Management",
                        "000000000"
                );
                userDAO.addUser(admin);
                System.out.println("Tài khoản admin mặc định đã được tạo: username=admin, password=admin123");
            }
        } catch (Exception e) {
            System.out.println("Lỗi khi tạo admin mặc định: " + e.getMessage());
        }
    }

    // Đăng ký Employee
    public boolean registerEmployee(String username, String password, String department, String phone) {
        try {
            String hash = PasswordUltil.hashPassword(password);
            User user = new User(0, username, hash, "EMPLOYEE", department, phone);
            userDAO.addUser(user);
            return true;
        } catch (Exception e) {
            System.out.println("Lỗi đăng ký: " + e.getMessage());
            return false;
        }
    }

    // Admin tạo tài khoản Support Staff
    public boolean registerSupportStaff(String username, String password, String department, String phone) {
        try {
            String hash = PasswordUltil.hashPassword(password);
            User user = new User(0, username, hash, "SUPPORT", department, phone);
            userDAO.addUser(user);
            return true;
        } catch (Exception e) {
            System.out.println("Lỗi tạo tài khoản Support Staff: " + e.getMessage());
            return false;
        }
    }

    // Đăng nhập
    public User login(String username, String password) {

        try {
            User user = userDAO.getUserByUsername(username);
            if (user != null && PasswordUltil.verifyPassword(password, user.getPasswordHash())) {
                return user;
            }
        } catch (Exception e) {
            System.out.println("Lỗi đăng nhập: " + e.getMessage());
        }
        return null;
    }

    // Kiểm tra username đã tồn tại
    public boolean existsByUsername(String username) {
        try {
            return userDAO.existsByUsername(username);
        } catch (Exception e) {
            System.out.println("Lỗi kiểm tra username: " + e.getMessage());
            return true;
        }
    }

    public List<User> getSupportStaff() {
        try {
            return userDAO.getSupportStaff();
        } catch (SQLException e) {
            System.out.println("Lỗi khi lấy danh sách Support Staff: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
