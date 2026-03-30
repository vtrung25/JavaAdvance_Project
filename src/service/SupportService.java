package service;

import dao.SupportDAO;
import model.Booking;
import java.util.List;

public class SupportService {
    private SupportDAO supportDAO = new SupportDAO();

    public List<Booking> getAssignedBookings(int staffId) {
        try {
            return supportDAO.getBookingsBySupportStaff(staffId);
        } catch (Exception e) {
            System.out.println("Lỗi lấy công việc: " + e.getMessage());
            return null;
        }
    }

    public boolean updatePrepareStatus(int bookingId, String status) {
        try {
            supportDAO.updatePrepareStatus(bookingId, status);
            return true;
        } catch (Exception e) {
            System.out.println("Lỗi cập nhật trạng thái: " + e.getMessage());
            return false;
        }
    }
}