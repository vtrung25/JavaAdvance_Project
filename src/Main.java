import util.DBConnection;
import java.sql.Connection;

public class Main {
    public static void main(String[] args) {
        try (Connection conn = DBConnection.getConnection()) {
            System.out.println("Kết nối DB thành công!");
        } catch (Exception e) {
            System.out.println("Lỗi kết nối DB: " + e.getMessage());
        }
    }
}
