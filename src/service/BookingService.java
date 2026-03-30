package service;

import dao.BookingDAO;
import dao.RoomDAO;
import model.Booking;
import model.Room;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class BookingService {
    private BookingDAO bookingDAO = new BookingDAO();
    private RoomDAO roomDAO = new RoomDAO();
    // Kiểm tra xung đột thời gian
    public boolean isConflict(int roomId, LocalDateTime newStart, LocalDateTime newEnd) throws SQLException {
        List<Booking> existingBookings = bookingDAO.getBookingsByRoom(roomId);

        for (Booking b : existingBookings) {
            if (newStart.isBefore(b.getEndTime()) && newEnd.isAfter(b.getStartTime())) {
                return true; // có xung đột
            }
        }
        return false;
    }

    // Tạo booking mới
    public boolean createBooking(int userId, int roomId,
                                 LocalDateTime start, LocalDateTime end,
                                 List<Integer> equipmentIds) {
        try {
            if (isConflict(roomId, start, end)) {
                System.out.println("Phòng đã có người đặt trong khoảng thời gian này!");
                return false;
            }

            Booking booking = new Booking(0, userId, roomId, start, end, "PENDING");
            bookingDAO.addBooking(booking);

            // Lưu thiết bị mượn kèm theo
            if (equipmentIds != null && !equipmentIds.isEmpty()) {
                for (int eqId : equipmentIds) {
                    bookingDAO.addBookingEquipment(booking.getId(), eqId, 1);
                }
            }

            return true;
        } catch (Exception e) {
            System.out.println("Lỗi tạo booking: " + e.getMessage());
            return false;
        }
    }
    // Lấy danh sách phòng chưa có booking nào (phòng trống)
    public List<Room> getEmptyRooms() throws SQLException {
        List<Room> allRooms = roomDAO.getAllRooms();
        List<Room> emptyRooms = new ArrayList<>();

        for (Room r : allRooms) {
            if (bookingDAO.getBookingsByRoom(r.getId()).isEmpty()) {
                emptyRooms.add(r);
            }
        }
        return emptyRooms;
    }

    public List<Booking> getBookingsByUser(int userId) {
        try {
            return bookingDAO.getBookingsByUser(userId);
        } catch (Exception e) {
            System.out.println("Lỗi lấy booking theo user: " + e.getMessage());
            return null;
        }
    }


}