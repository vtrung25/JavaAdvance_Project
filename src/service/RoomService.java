package service;

import dao.RoomDAO;
import model.Room;

import java.util.List;

public class RoomService {
    private RoomDAO roomDAO = new RoomDAO();

    public boolean addRoom(Room room) {
        try {
            roomDAO.addRoom(room);
            return true;
        } catch (Exception e) {
            System.out.println("Lỗi thêm phòng: " + e.getMessage());
            return false;
        }
    }

    public boolean updateRoom(Room room) {
        try {
            roomDAO.updateRoom(room);
            return true;
        } catch (Exception e) {
            System.out.println("Lỗi cập nhật phòng: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteRoom(int id) {
        try {
            roomDAO.deleteRoom(id);
            return true;
        } catch (Exception e) {
            System.out.println("Lỗi xóa phòng: " + e.getMessage());
            return false;
        }
    }

    public List<Room> getAllRooms() {
        try {
            return roomDAO.getAllRooms();
        } catch (Exception e) {
            System.out.println("Lỗi lấy danh sách phòng: " + e.getMessage());
            return null;
        }
    }
}