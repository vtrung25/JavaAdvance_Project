package dao;

import model.Equipment;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EquipmentDAO {
    public void updateEquipment(Equipment eq) throws SQLException {
        String sql = "UPDATE equipment SET name=?, total_quantity=?, available_quantity=?, status=? WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, eq.getName());
            stmt.setInt(2, eq.getTotalQuantity());
            stmt.setInt(3, eq.getAvailableQuantity());
            stmt.setString(4, eq.getStatus());
            stmt.setInt(5, eq.getId());
            stmt.executeUpdate();
        }
    }

    public List<Equipment> getAllEquipment() throws SQLException {
        List<Equipment> list = new ArrayList<>();
        String sql = "SELECT * FROM equipment";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Equipment(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("total_quantity"),
                        rs.getInt("available_quantity"),
                        rs.getString("status")
                ));
            }
        }
        return list;
    }
}