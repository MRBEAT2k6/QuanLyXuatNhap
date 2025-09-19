/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package brother.market;

import java.awt.Color;
import java.awt.Font;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;


public class Nha_Cung_Cap extends javax.swing.JFrame {
    
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Nha_Cung_Cap.class.getName());


    
    private void styleButton(JButton btn, Color bg, Color fg) {
    btn.setFocusPainted(false);
    btn.setContentAreaFilled(true);   // cho phép tô màu nền
    btn.setOpaque(true);              // đảm bảo màu nền hiện rõ
    btn.setBackground(bg);            // màu nền
    btn.setForeground(fg);            // màu chữ
    btn.setBorderPainted(false);      // bỏ viền
}
    
    public Nha_Cung_Cap() {
        initComponents();
        loadNCCTable();
        this.setExtendedState(javax.swing.JFrame.MAXIMIZED_BOTH);
        styleButton(txt_them, new Color(52, 152, 219), Color.WHITE);   // Thêm
        styleButton(txt_sua, new Color(230, 126, 34), Color.WHITE);   // Sửa
        styleButton(txt_Lammoi, new Color(231, 76, 60), Color.WHITE);    // Xóa
        styleButton(txt_excel, new Color(39, 174, 96), Color.WHITE);    // Xuất Excel
        styleButton(txt_xoa, new Color(41, 128, 185), Color.WHITE);   // Làm Mới
        
        // Hàm để setting cho Thanh Tìm Kiếm
        txt_timkiem.setText("Nhập Nội Dung Tìm Kiếm.....");
        txt_timkiem.setForeground(Color.GRAY);

        txt_timkiem.addFocusListener(new java.awt.event.FocusAdapter() {
        @Override
        public void focusGained(java.awt.event.FocusEvent e) {
        if (txt_timkiem.getText().equals("Nhập Nội Dung Tìm Kiếm.....")) {
            txt_timkiem.setText("");
            txt_timkiem.setForeground(Color.BLACK);
        }
        
    }
        @Override
        public void focusLost(java.awt.event.FocusEvent e) {
        if (txt_timkiem.getText().isEmpty()) {
            txt_timkiem.setText("Nhập Nội Dung Tìm Kiếm.....");
            txt_timkiem.setForeground(Color.GRAY);
        }
    }
        
});
        //  Custom JTable
    txt_bang.setFont(new Font("Arial", Font.PLAIN, 19));   // Font trong bảng
    txt_bang.setRowHeight(18); // Chiều cao mỗi dòng

    // Header font + lock
    javax.swing.table.JTableHeader header = txt_bang.getTableHeader();
    header.setFont(new Font("Tahoma", Font.BOLD, 16));
    header.setResizingAllowed(false);   // Không cho resize
    header.setReorderingAllowed(false); // Không cho di chuyển cột

        
    }
    public void loadNCCTable() {
     String[] columnNames = {"Mã NCC", "Tên NCC", "Địa chỉ", "SĐT"};
    DefaultTableModel model = new DefaultTableModel(columnNames, 0) {
    @Override
    public boolean isCellEditable(int row, int column) {
        return false; // luôn false -> không cho sửa bất kỳ ô nào
    }};

    String sql = "SELECT ma_ncc, ten_ncc, dia_chi, sdt FROM nha_cung_cap";

    try (Connection conn = DatabaseConnection.getConnection();
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery(sql)) {

        while (rs.next()) {
            Object[] row = {
                rs.getString("ma_ncc"),
                rs.getString("ten_ncc"),
                rs.getString("dia_chi"),
                rs.getString("sdt")
            };
            model.addRow(row);
        }

        txt_bang.setModel(model);

    } catch (SQLException ex) {
        ex.printStackTrace();
    }
    txt_bang.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);


}

    
    
    

    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txt_NhapKho = new javax.swing.JButton();
        txt_XuatKho = new javax.swing.JButton();
        txt_LichSu = new javax.swing.JButton();
        txt_NCC = new javax.swing.JButton();
        txt_QuanLyHH = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txt_bang = new javax.swing.JTable();
        jPanel4 = new javax.swing.JPanel();
        txt_them = new javax.swing.JButton();
        txt_Lammoi = new javax.swing.JButton();
        txt_excel = new javax.swing.JButton();
        txt_timkiem = new javax.swing.JTextField();
        txt_xoa = new javax.swing.JButton();
        txt_sua = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanel1.setForeground(new java.awt.Color(204, 204, 204));

        jPanel2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 204, 204), 1, true));

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/brother/market/img/profile.png"))); // NOI18N

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel2.setText("Nguyen Dinh Manh");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 2, 18)); // NOI18N
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel3.setText("Quản Lý");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel3)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        txt_NhapKho.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txt_NhapKho.setIcon(new javax.swing.ImageIcon(getClass().getResource("/brother/market/img/input.png"))); // NOI18N
        txt_NhapKho.setText("Nhập Kho");
        txt_NhapKho.setToolTipText("");
        txt_NhapKho.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_NhapKhoActionPerformed(evt);
            }
        });

        txt_XuatKho.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txt_XuatKho.setIcon(new javax.swing.ImageIcon(getClass().getResource("/brother/market/img/output.png"))); // NOI18N
        txt_XuatKho.setText("Xuất Kho");
        txt_XuatKho.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_XuatKhoActionPerformed(evt);
            }
        });

        txt_LichSu.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txt_LichSu.setIcon(new javax.swing.ImageIcon(getClass().getResource("/brother/market/img/history.png"))); // NOI18N
        txt_LichSu.setText("Lịch Sử Nhập-Xuất");
        txt_LichSu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_LichSuActionPerformed(evt);
            }
        });

        txt_NCC.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txt_NCC.setIcon(new javax.swing.ImageIcon(getClass().getResource("/brother/market/img/company.png"))); // NOI18N
        txt_NCC.setText("Nhà Cung Cấp");
        txt_NCC.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_NCCActionPerformed(evt);
            }
        });

        txt_QuanLyHH.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txt_QuanLyHH.setIcon(new javax.swing.ImageIcon(getClass().getResource("/brother/market/img/open.png"))); // NOI18N
        txt_QuanLyHH.setText("Quản Lý Hàng Hóa");
        txt_QuanLyHH.setBorderPainted(false);
        txt_QuanLyHH.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        txt_QuanLyHH.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_QuanLyHHActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(txt_NhapKho, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(txt_XuatKho, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(txt_QuanLyHH, javax.swing.GroupLayout.DEFAULT_SIZE, 298, Short.MAX_VALUE)
            .addComponent(txt_LichSu, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(txt_NCC, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txt_NhapKho, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_XuatKho, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_LichSu, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_QuanLyHH, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_NCC, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        txt_bang.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txt_bang.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(txt_bang);

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));

        txt_them.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txt_them.setIcon(new javax.swing.ImageIcon(getClass().getResource("/brother/market/img/add (1).png"))); // NOI18N
        txt_them.setText("Thêm");
        txt_them.setBorderPainted(false);
        txt_them.setContentAreaFilled(false);
        txt_them.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_themActionPerformed(evt);
            }
        });

        txt_Lammoi.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txt_Lammoi.setIcon(new javax.swing.ImageIcon(getClass().getResource("/brother/market/img/Loading.png"))); // NOI18N
        txt_Lammoi.setText("Làm Mới");
        txt_Lammoi.setBorderPainted(false);
        txt_Lammoi.setContentAreaFilled(false);
        txt_Lammoi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_LammoiActionPerformed(evt);
            }
        });

        txt_excel.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txt_excel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/brother/market/img/xls.png"))); // NOI18N
        txt_excel.setText("Xuất Excel");
        txt_excel.setBorderPainted(false);
        txt_excel.setContentAreaFilled(false);
        txt_excel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_excelActionPerformed(evt);
            }
        });

        txt_timkiem.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txt_timkiem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_timkiemActionPerformed(evt);
            }
        });

        txt_xoa.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txt_xoa.setIcon(new javax.swing.ImageIcon(getClass().getResource("/brother/market/img/minus (1).png"))); // NOI18N
        txt_xoa.setText("Xóa");
        txt_xoa.setBorderPainted(false);
        txt_xoa.setContentAreaFilled(false);
        txt_xoa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_xoaActionPerformed(evt);
            }
        });

        txt_sua.setBackground(new java.awt.Color(0, 51, 255));
        txt_sua.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txt_sua.setIcon(new javax.swing.ImageIcon(getClass().getResource("/brother/market/img/pencil.png"))); // NOI18N
        txt_sua.setText("Sửa");
        txt_sua.setBorderPainted(false);
        txt_sua.setContentAreaFilled(false);
        txt_sua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_suaActionPerformed(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("Quản Lý Nhà Cung Cấp");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txt_them)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_sua)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txt_xoa)
                .addGap(18, 18, 18)
                .addComponent(txt_excel, javax.swing.GroupLayout.PREFERRED_SIZE, 199, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(txt_timkiem, javax.swing.GroupLayout.DEFAULT_SIZE, 292, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txt_Lammoi, javax.swing.GroupLayout.PREFERRED_SIZE, 214, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 458, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(316, 316, 316))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 16, Short.MAX_VALUE)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txt_them)
                        .addComponent(txt_sua))
                    .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txt_Lammoi)
                        .addComponent(txt_timkiem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txt_excel)
                        .addComponent(txt_xoa)))
                .addGap(16, 16, 16))
        );

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1214, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(66, 66, 66))
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 668, Short.MAX_VALUE)
                .addGap(19, 19, 19))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(31, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txt_NhapKhoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_NhapKhoActionPerformed
     Nhap_Kho GoForm = new Nhap_Kho();
     GoForm.setLocationRelativeTo(this);
     GoForm.setVisible(true);
     this.dispose(); // đóng trang hiện tại
    }//GEN-LAST:event_txt_NhapKhoActionPerformed

    private void txt_XuatKhoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_XuatKhoActionPerformed
     Xuat_Kho GoForm = new Xuat_Kho();
     GoForm.setLocationRelativeTo(this);
     GoForm.setVisible(true);
     this.dispose(); // đóng trang hiện tại
    }//GEN-LAST:event_txt_XuatKhoActionPerformed

    private void txt_LichSuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_LichSuActionPerformed
     Lich_Su_Nhap_Xuat GoForm = new Lich_Su_Nhap_Xuat();
     GoForm.setLocationRelativeTo(this);
     GoForm.setVisible(true);
     this.dispose(); // đóng trang hiện tại
    }//GEN-LAST:event_txt_LichSuActionPerformed

    private void txt_NCCActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_NCCActionPerformed
        Nha_Cung_Cap GoForm = new Nha_Cung_Cap();
        GoForm.setLocationRelativeTo(this);
        GoForm.setVisible(true);
        this.dispose(); // đóng trang hiện tại
    }//GEN-LAST:event_txt_NCCActionPerformed

    private void txt_QuanLyHHActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_QuanLyHHActionPerformed
     Quan_Ly_Hang_Hoa GoForm = new Quan_Ly_Hang_Hoa();
     GoForm.setLocationRelativeTo(this);
     GoForm.setVisible(true);
     this.dispose(); // đóng trang hiện tại
    }//GEN-LAST:event_txt_QuanLyHHActionPerformed

    private void txt_excelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_excelActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_excelActionPerformed

    private void txt_themActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_themActionPerformed
        Them_NCC form = new Them_NCC(this);
        form.setLocationRelativeTo(this); // để form hiển thị ở giữa parent
        form.setVisible(true);
    }//GEN-LAST:event_txt_themActionPerformed

    private void txt_LammoiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_LammoiActionPerformed
        loadNCCTable();

    
        txt_timkiem.setText("Nhập Nội Dung Tìm Kiếm.....");
        txt_timkiem.setForeground(Color.GRAY);
    }//GEN-LAST:event_txt_LammoiActionPerformed

    private void txt_timkiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_timkiemActionPerformed
        String keyword = txt_timkiem.getText().trim();

    if (keyword.isEmpty()) {
        // Nếu ô tìm kiếm rỗng thì load lại toàn bộ bảng
        loadNCCTable();
        return;
    }

    try (java.sql.Connection conn = DatabaseConnection.getConnection();
         java.sql.PreparedStatement pst = conn.prepareStatement(
            "SELECT * FROM nha_cung_cap WHERE ma_ncc LIKE ? OR ten_ncc LIKE ? OR dia_chi LIKE ? OR sdt LIKE ?")) {

        String searchKey = "%" + keyword + "%"; // tìm gần đúng
        pst.setString(1, searchKey);
        pst.setString(2, searchKey);
        pst.setString(3, searchKey);
        pst.setString(4, searchKey);

        java.sql.ResultSet rs = pst.executeQuery();

        // reset bảng
        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) txt_bang.getModel();
        model.setRowCount(0);

        // đổ dữ liệu
        while (rs.next()) {
            Object[] row = {
                rs.getString("ma_ncc"),
                rs.getString("ten_ncc"),
                rs.getString("dia_chi"),
                rs.getString("sdt")
            };
            model.addRow(row);
        }

    } catch (Exception e) {
        e.printStackTrace();
        javax.swing.JOptionPane.showMessageDialog(this, "Lỗi khi tìm kiếm: " + e.getMessage());
    }
    }//GEN-LAST:event_txt_timkiemActionPerformed

    private void txt_suaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_suaActionPerformed
        int row = txt_bang.getSelectedRow();
    if (row != -1) {
        String maNCC = txt_bang.getValueAt(row, 0).toString();
        String tenNCC = txt_bang.getValueAt(row, 1).toString();
        String diaChi = txt_bang.getValueAt(row, 2).toString();
        String sdt = txt_bang.getValueAt(row, 3).toString();

        // Chỉ mở form có data
        Sua_NCC suaForm = new Sua_NCC(maNCC, tenNCC, diaChi, sdt, this);
        suaForm.setLocationRelativeTo(this); 
        suaForm.setVisible(true);
    } else {
        JOptionPane.showMessageDialog(this, "Vui lòng chọn một dòng để sửa!");
    }
    }//GEN-LAST:event_txt_suaActionPerformed

    private void txt_xoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_xoaActionPerformed
        int selectedRow = txt_bang.getSelectedRow(); 
    if (selectedRow == -1) {
        javax.swing.JOptionPane.showMessageDialog(this, "Vui lòng chọn một dòng để xóa!");
        return;
    }

    // Lấy mã nhà cung cấp từ cột đầu tiên (ma_ncc)
    String maNCC = txt_bang.getValueAt(selectedRow, 0).toString();

    int confirm = javax.swing.JOptionPane.showConfirmDialog(
            this,
            "Bạn có chắc muốn xóa nhà cung cấp có mã: " + maNCC + " ?",
            "Xác nhận xóa",
            javax.swing.JOptionPane.YES_NO_OPTION
    );

    if (confirm == javax.swing.JOptionPane.YES_OPTION) {
        NCCDao dao = new NCCDao();
        boolean success = dao.xoaNCC(maNCC);
        if (success) {
            javax.swing.JOptionPane.showMessageDialog(this, "Xóa thành công!");
            loadNCCTable(); // reload lại dữ liệu bảng
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Xóa thất bại!", "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }
    }//GEN-LAST:event_txt_xoaActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new Nha_Cung_Cap().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton txt_Lammoi;
    private javax.swing.JButton txt_LichSu;
    private javax.swing.JButton txt_NCC;
    private javax.swing.JButton txt_NhapKho;
    private javax.swing.JButton txt_QuanLyHH;
    private javax.swing.JButton txt_XuatKho;
    private javax.swing.JTable txt_bang;
    private javax.swing.JButton txt_excel;
    private javax.swing.JButton txt_sua;
    private javax.swing.JButton txt_them;
    private javax.swing.JTextField txt_timkiem;
    private javax.swing.JButton txt_xoa;
    // End of variables declaration//GEN-END:variables
}
