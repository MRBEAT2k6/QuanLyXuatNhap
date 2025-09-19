package brother.market;

import java.sql.*;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.util.List;
import java.util.ArrayList;
public class NCCDao {

    // Load dữ liệu vào JTable
    public void loadNCCTable(JTable table) {
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0); // Xóa dữ liệu cũ

        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "SELECT * FROM nha_cung_cap";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Object[] row = {
                    rs.getString("ma_ncc"),
                    rs.getString("ten_ncc"),
                    rs.getString("dia_chi"),
                    rs.getString("sdt")
                };
                model.addRow(row);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    // Thêm NCC mới
    public boolean themNCC(String ma, String ten, String diaChi, String sdt) {
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "INSERT INTO nha_cung_cap(ma_ncc, ten_ncc, dia_chi, sdt) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, ma);
            ps.setString(2, ten);
            ps.setString(3, diaChi);
            ps.setString(4, sdt);
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }
    public boolean xoaNCC(String maNCC) {
    String sql = "DELETE FROM nha_cung_cap WHERE ma_ncc = ?";
    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setString(1, maNCC);
        return stmt.executeUpdate() > 0;
    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}
    public List<String> getTenNCC() {
        List<String> dsNCC = new ArrayList<>();
        String sql = "SELECT ten_ncc FROM nha_cung_cap";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                dsNCC.add(rs.getString("ten_ncc"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return dsNCC;
    }

}