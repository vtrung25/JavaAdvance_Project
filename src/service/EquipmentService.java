package service;

import dao.EquipmentDAO;
import model.Equipment;

import java.util.List;

public class EquipmentService {
    private EquipmentDAO equipmentDAO = new EquipmentDAO();

    // Thêm thiết bị mới
    public boolean addEquipment(Equipment eq) {
        try {
            equipmentDAO.addEquipment(eq);
            return true;
        } catch (Exception e) {
            System.out.println("Lỗi thêm thiết bị: " + e.getMessage());
            return false;
        }
    }

    // Cập nhật thiết bị
    public boolean updateEquipment(Equipment eq) {
        try {
            equipmentDAO.updateEquipment(eq);
            return true;
        } catch (Exception e) {
            System.out.println("Lỗi cập nhật thiết bị: " + e.getMessage());
            return false;
        }
    }

    // Xóa thiết bị
    public boolean deleteEquipment(int id) {
        try {
            equipmentDAO.deleteEquipment(id);
            return true;
        } catch (Exception e) {
            System.out.println("Lỗi xóa thiết bị: " + e.getMessage());
            return false;
        }
    }

    // Lấy danh sách thiết bị
    public List<Equipment> getAllEquipment() {
        try {
            return equipmentDAO.getAllEquipment();
        } catch (Exception e) {
            System.out.println("Lỗi lấy danh sách thiết bị: " + e.getMessage());
            return null;
        }
    }
}