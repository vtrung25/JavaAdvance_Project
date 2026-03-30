package service;

import dao.AdminDAO;
import model.Booking;
import java.util.List;

public class AdminService {
    private AdminDAO adminDAO = new AdminDAO();

    public List<Booking> getPendingBookings() {
        try {
            return adminDAO.getBookingsByStatus("PENDING");
        } catch (Exception e) {
            System.out.println("Lỗi lấy booking PENDING: " + e.getMessage());
            return null;
        }
    }

    public boolean approveBooking(int bookingId, int staffId) {
        try {
            adminDAO.updateStatus(bookingId, "APPROVED");
            adminDAO.assignSupportStaff(bookingId, staffId);
            return true;
        } catch (Exception e) {
            System.out.println("Lỗi duyệt booking: " + e.getMessage());
            return false;
        }
    }

    public boolean rejectBooking(int bookingId) {
        try {
            adminDAO.updateStatus(bookingId, "REJECTED");
            return true;
        } catch (Exception e) {
            System.out.println("Lỗi từ chối booking: " + e.getMessage());
            return false;
        }
    }
}