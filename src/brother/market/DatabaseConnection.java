package brother.market;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    // Thông tin kết nối
        private static final String URL = "jdbc:mysql://localhost:3306/brother_market?useUnicode=true&characterEncoding=utf8&serverTimezone=Asia/Bangkok";
        private static final String USER = "brother_market";
        private static final String PASSWORD = "Manh23@23@";

    // Load driver (tùy MySQL version, nếu là 8.x driver tự load cũng được)
    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            ex.printStackTrace();
        }
    }

    // Phương thức lấy Connection
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // Optional: kiểm tra kết nối
    public static void main(String[] args) {
        try (Connection conn = DatabaseConnection.getConnection()) {
            if (conn != null) {
                System.out.println("Kết nối database thành công!");
            }
        } catch (SQLException ex) {
            System.err.println("Kết nối thất bại: " + ex.getMessage());
        }
    }
}
