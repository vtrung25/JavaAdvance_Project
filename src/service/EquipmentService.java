package service;

import dao.EquipmentDAO;
import model.Equipment;

import java.util.List;

public class EquipmentService {
    private EquipmentDAO equipmentDAO = new EquipmentDAO();

    public boolean updateEquipment(Equipment eq) {
        try {
            equipmentDAO.updateEquipment(eq);
            return true;
        } catch (Exception e) {
            System.out.println("Lỗi cập nhật thiết bị: " + e.getMessage());
            return false;
        }
    }

    public List<Equipment> getAllEquipment() {
        try {
            return equipmentDAO.getAllEquipment();
        } catch (Exception e) {
            System.out.println("Lỗi lấy danh sách thiết bị: " + e.getMessage());
            return null;
        }
    }
}