package service;

import dao.UserDAO;
import model.User;
import util.PasswordUltil;

import java.sql.SQLException;

public class UserService {
    private UserDAO userDAO = new UserDAO();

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
        if ("admin".equals(username) && "admin123".equals(password)) {
            return new User(1, "admin", null, "ADMIN", "Management", "0123456789");
        }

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
}
