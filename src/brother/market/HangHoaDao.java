package brother.market;

import static brother.market.DatabaseConnection.getConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HangHoaDao {

    // Lấy toàn bộ hàng hóa
    public List<Object[]> getAllHangHoa() {
        List<Object[]> list = new ArrayList<>();
        String sql = "SELECT ma_hang, ten_hang, don_gia, loai_hang FROM hang_hoa";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Object[]{
                    rs.getInt("ma_hang"),      // Mã hàng
                    rs.getString("ten_hang"),  // Tên hàng
                    rs.getDouble("don_gia"),   // Đơn giá
                    rs.getString("loai_hang")  // Loại hàng
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Thêm hàng hóa mới
    public boolean themHangHoa(String maHang, String tenHang, double donGia, String loaiHang) {
        String sql = "INSERT INTO hang_hoa(ma_hang, ten_hang, don_gia, loai_hang) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, Integer.parseInt(maHang)); // vì ma_hang là int
            ps.setString(2, tenHang);
            ps.setDouble(3, donGia);
            ps.setString(4, loaiHang);

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    public boolean xoaHangHoa(int maHang) {
    String sql = "DELETE FROM hang_hoa WHERE ma_hang = ?";
    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, maHang);
        return ps.executeUpdate() > 0;
    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}
    public List<Object[]> timKiemHangHoa(String keyword) {
    List<Object[]> list = new ArrayList<>();
    String sql = "SELECT ma_hang, ten_hang, don_gia, loai_hang FROM hang_hoa "
               + "WHERE ten_hang LIKE ? OR loai_hang LIKE ?";

    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, "%" + keyword + "%");
        ps.setString(2, "%" + keyword + "%");

        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Object[]{
                    rs.getInt("ma_hang"),
                    rs.getString("ten_hang"),
                    rs.getDouble("don_gia"),
                    rs.getString("loai_hang")
                });
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return list;
}
    public boolean suaHangHoa(int maHang, String tenHang, double donGia, String loaiHang) {
    String sql = "SELECT ma_hang, ten_hang, don_gia, loai_hang FROM hang_hoa";
    try (Connection con = getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setString(1, tenHang);
        ps.setDouble(2, donGia);
        ps.setString(3, loaiHang);
        ps.setInt(4, maHang);
        return ps.executeUpdate() > 0;
    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}
public List<Object[]> timKiemHangHoaTheoMa(int maHang) {
    List<Object[]> list = new ArrayList<>();
    String sql = "SELECT ma_hang, ten_hang, don_gia, loai_hang FROM hang_hoa WHERE ma_hang = ?";
    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setInt(1, maHang);
        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Object[]{
                    rs.getInt("ma_hang"),
                    rs.getString("ten_hang"),
                    rs.getDouble("don_gia"),
                    rs.getString("loai_hang")
                });
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return list;
}


}
