package util;

public class ValidationUtil {

    // Username: ít nhất 3 ký tự, chỉ chữ, số, dấu gạch dưới
    public static boolean validateUsername(String username) {
        return username != null && username.matches("^[a-zA-Z0-9]{3,}$");
    }

    // Password: ít nhất 6 ký tự
    public static boolean validatePassword(String password) {
        return password != null && password.length() >= 6;
    }

    // Phone: chỉ số, độ dài 9–11
    public static boolean validatePhone(String phone) {
        return phone != null && phone.matches("^\\d{9,11}$");
    }

    // Department: chỉ chữ cái và khoảng trắng
    public static boolean validateDepartment(String dept) {
        return dept != null && dept.matches("^[a-zA-Z\\s]+$");
    }

    // Capacity (sức chứa phòng): > 0
    public static boolean validateCapacity(int capacity) {
        return capacity > 0;
    }

    // Quantity (số lượng thiết bị): >= 0
    public static boolean validateQuantity(int qty) {
        return qty >= 0;
    }

    // Status thiết bị: chỉ cho phép AVAILABLE hoặc BROKEN
    public static boolean validateStatus(String status) {
        return status != null &&
                ("AVAILABLE".equalsIgnoreCase(status) || "BROKEN".equalsIgnoreCase(status));
    }
}