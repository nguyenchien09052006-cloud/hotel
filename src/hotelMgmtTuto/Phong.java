package hotelMgmtTuto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Phong extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Phong.class.getName());

    public Phong() {
        initComponents();
        HienThiPhong();
    }
    // Khi click chuột vào 1 dòng trong JTable -> điền lại vào form

        private void HienThiPhong() {
    try {
        Con = DBConnection.connect();
        St = Con.createStatement();
        Rs = St.executeQuery("SELECT * FROM phongtb");
        DefaultTableModel model = (DefaultTableModel) phongtb.getModel();
        model.setRowCount(0);
        while (Rs.next()) {
            Object[] row = {
                Rs.getInt("RNum"),
                Rs.getString("RName"),
                Rs.getString("RType"),
                Rs.getString("RStatus"),
                Rs.getInt("Price")
            };
            model.addRow(row);
        }
        Con.close();
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Lỗi hiển thị phòng: " + e.getMessage());
    }

    }
    Connection Con = null;
    PreparedStatement Pst = null;
    ResultSet Rs = null;
    Statement St = null;
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        logout = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        tenqlp = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        giaqlp = new javax.swing.JTextField();
        trangthaiqlp = new javax.swing.JComboBox<>();
        loaiphongqlp = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        phongtb = new javax.swing.JTable();
        themvao = new javax.swing.JButton();
        chinhsua = new javax.swing.JButton();
        xoa = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jPanel2.setBackground(new java.awt.Color(0, 102, 102));
        jPanel2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel2MouseClicked(evt);
            }
        });

        jLabel8.setBackground(new java.awt.Color(255, 255, 255));
        jLabel8.setFont(new java.awt.Font("Tahoma", 3, 20)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("Quản lý phòng");
        jLabel8.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel8MouseClicked(evt);
            }
        });

        jLabel9.setBackground(new java.awt.Color(255, 255, 255));
        jLabel9.setFont(new java.awt.Font("Tahoma", 3, 20)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("Khách hàng");
        jLabel9.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel9MouseClicked(evt);
            }
        });

        jLabel10.setBackground(new java.awt.Color(255, 255, 255));
        jLabel10.setFont(new java.awt.Font("Tahoma", 3, 20)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("Đặt phòng");
        jLabel10.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel10MouseClicked(evt);
            }
        });

        logout.setBackground(new java.awt.Color(255, 255, 255));
        logout.setFont(new java.awt.Font("Tahoma", 3, 20)); // NOI18N
        logout.setForeground(new java.awt.Color(255, 255, 255));
        logout.setText("Đăng xuất");
        logout.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                logoutMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(logout, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(26, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(181, 181, 181)
                .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(37, 37, 37)
                .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(39, 39, 39)
                .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(logout, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(62, 62, 62))
        );

        jPanel3.setBackground(new java.awt.Color(0, 153, 153));

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 948, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 34, Short.MAX_VALUE)
        );

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 102, 102));
        jLabel2.setText("QUẢN LÍ PHÒNG");

        tenqlp.setFont(new java.awt.Font("Yu Gothic UI Light", 0, 12)); // NOI18N
        tenqlp.setForeground(new java.awt.Color(51, 51, 51));
        tenqlp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tenqlpActionPerformed(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 102, 102));
        jLabel3.setText("Tên phòng");

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 102, 102));
        jLabel4.setText("Loại phòng");

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(0, 102, 102));
        jLabel6.setText("Trạng thái");

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(0, 102, 102));
        jLabel7.setText("Giá phòng");

        giaqlp.setFont(new java.awt.Font("Yu Gothic UI Light", 0, 12)); // NOI18N
        giaqlp.setForeground(new java.awt.Color(51, 51, 51));
        giaqlp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                giaqlpActionPerformed(evt);
            }
        });

        trangthaiqlp.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        trangthaiqlp.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Còn trống", "Đang sử dụng", "Đang dọn dẹp" }));
        trangthaiqlp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                trangthaiqlpActionPerformed(evt);
            }
        });

        loaiphongqlp.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        loaiphongqlp.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Vip", "2 Gường", "Giường đơn", "Gia đình", " " }));
        loaiphongqlp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                loaiphongqlpActionPerformed(evt);
            }
        });

        phongtb.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        phongtb.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Số phòng", "Tên phòng", "Loại phòng", "Tình trạng phòng", "Giá "
            }
        ));
        phongtb.setGridColor(new java.awt.Color(51, 51, 51));
        phongtb.setRowHeight(25);
        phongtb.setRowMargin(1);
        phongtb.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                phongtbMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(phongtb);

        themvao.setBackground(new java.awt.Color(204, 204, 204));
        themvao.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        themvao.setText("THÊM VÀO");
        themvao.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                themvaoActionPerformed(evt);
            }
        });

        chinhsua.setBackground(new java.awt.Color(204, 204, 204));
        chinhsua.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        chinhsua.setText("CHỈNH SỬA");
        chinhsua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chinhsuaActionPerformed(evt);
            }
        });

        xoa.setBackground(new java.awt.Color(204, 204, 204));
        xoa.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        xoa.setText("XÓA");
        xoa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                xoaActionPerformed(evt);
            }
        });

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(0, 102, 102));
        jLabel5.setText("HỆ THỐNG QUẢN LÝ KHÁCH SẠN");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(tenqlp, javax.swing.GroupLayout.DEFAULT_SIZE, 227, Short.MAX_VALUE)
                                        .addComponent(jLabel4)
                                        .addComponent(jLabel6)
                                        .addComponent(jLabel7)
                                        .addComponent(trangthaiqlp, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(giaqlp, javax.swing.GroupLayout.DEFAULT_SIZE, 227, Short.MAX_VALUE)
                                        .addComponent(jLabel3)
                                        .addComponent(loaiphongqlp, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(themvao)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(chinhsua))))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(66, 66, 66)
                                .addComponent(xoa, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 347, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addComponent(jScrollPane1)))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                        .addGap(340, 340, 340)
                        .addComponent(jLabel2)
                        .addContainerGap())))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(tenqlp, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(loaiphongqlp, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(trangthaiqlp, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(24, 24, 24)
                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(giaqlp, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(30, 30, 30)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(themvao, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(chinhsua, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addComponent(xoa, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 103, Short.MAX_VALUE)))
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void tenqlpActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tenqlpActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tenqlpActionPerformed

    private void giaqlpActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_giaqlpActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_giaqlpActionPerformed

    private void loaiphongqlpActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_loaiphongqlpActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_loaiphongqlpActionPerformed

    private void themvaoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_themvaoActionPerformed
     String tenPhong = tenqlp.getText();
    String loaiPhong = (String) loaiphongqlp.getSelectedItem();
    String trangThai = (String) trangthaiqlp.getSelectedItem();
    String gia = giaqlp.getText();

    if (tenPhong.isEmpty() || gia.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin!");
        return;
    }

    try {
        Con = DBConnection.connect();
        // Lấy số phòng tự tăng dựa vào MAX(RNum)
        Statement st = Con.createStatement();
        ResultSet rs = st.executeQuery("SELECT COALESCE(MAX(RNum), 0) + 1 FROM phongtb");
        rs.next();
        int soPhong = rs.getInt(1);

        String query = "INSERT INTO phongtb (RNum, RName, RType, RStatus, Price) VALUES (?, ?, ?, ?, ?)";
        PreparedStatement pst = Con.prepareStatement(query);
        pst.setInt(1, soPhong);
        pst.setString(2, tenPhong);
        pst.setString(3, loaiPhong);
        pst.setString(4, trangThai);
        pst.setInt(5, Integer.parseInt(gia));
        pst.executeUpdate();

        JOptionPane.showMessageDialog(this, "Đã thêm phòng thành công!");
        tenqlp.setText("");
        giaqlp.setText("");
        loaiphongqlp.setSelectedIndex(0);
        trangthaiqlp.setSelectedIndex(0);

        Con.close();
        HienThiPhong();
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Lỗi khi thêm phòng: " + e.getMessage());
    }


    }//GEN-LAST:event_themvaoActionPerformed

    private void chinhsuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chinhsuaActionPerformed
    DefaultTableModel model = (DefaultTableModel) phongtb.getModel();
    int MyIndex = phongtb.getSelectedRow();

    if (MyIndex == -1) {
        JOptionPane.showMessageDialog(this, "Vui lòng chọn phòng cần chỉnh sửa!");
        return;
    }

    int RNum = Integer.parseInt(model.getValueAt(MyIndex, 0).toString());
    String RName = tenqlp.getText();
    String RType = (String) loaiphongqlp.getSelectedItem();
    String RStatus = (String) trangthaiqlp.getSelectedItem();
    String Price = giaqlp.getText();

    if (RName.isEmpty() || Price.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin!");
        return;
    }

    try {
        Con = DBConnection.connect();
        String query = "UPDATE phongtb SET RName=?, RType=?, RStatus=?, Price=? WHERE RNum=?";
        PreparedStatement pst = Con.prepareStatement(query);
        pst.setString(1, RName);
        pst.setString(2, RType);
        pst.setString(3, RStatus);
        pst.setInt(4, Integer.parseInt(Price));
        pst.setInt(5, RNum);
        pst.executeUpdate();

        JOptionPane.showMessageDialog(this, "Đã cập nhật thông tin phòng!");
        Con.close();
        HienThiPhong();
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Lỗi khi cập nhật: " + e.getMessage());
    }


    }//GEN-LAST:event_chinhsuaActionPerformed

    private void xoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_xoaActionPerformed
    DefaultTableModel model = (DefaultTableModel) phongtb.getModel();
    int MyIndex = phongtb.getSelectedRow();

    if (MyIndex == -1) {
        JOptionPane.showMessageDialog(this, "Vui lòng chọn phòng cần xóa!");
        return;
    }

    int RNum = Integer.parseInt(model.getValueAt(MyIndex, 0).toString());

    int confirm = JOptionPane.showConfirmDialog(this, 
        "Bạn có chắc muốn xóa phòng này?", 
        "Xác nhận", JOptionPane.YES_NO_OPTION);

    if (confirm == JOptionPane.YES_OPTION) {
        try {
            Con = DBConnection.connect();
            String query = "DELETE FROM Room1b WHERE RNum=?";
            PreparedStatement pst = Con.prepareStatement(query);
            pst.setInt(1, RNum);
            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Đã xóa phòng thành công!");
            Con.close();
            HienThiPhong();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Lỗi khi xóa: " + e.getMessage());
        }
    }
    }//GEN-LAST:event_xoaActionPerformed

    private void trangthaiqlpActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_trangthaiqlpActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_trangthaiqlpActionPerformed

    private void jPanel2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel2MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_jPanel2MouseClicked

    private void logoutMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_logoutMouseClicked
    new Login().setVisible(true);
    this.dispose();
    }//GEN-LAST:event_logoutMouseClicked

    private void phongtbMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_phongtbMouseClicked
        phongtb.addMouseListener(new java.awt.event.MouseAdapter() {
    public void mouseClicked(java.awt.event.MouseEvent evt) {
        phongtbMouseClicked(evt);
    }
});

    }//GEN-LAST:event_phongtbMouseClicked

    private void jLabel8MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel8MouseClicked
    jLabel8.addMouseListener(new java.awt.event.MouseAdapter() {
    public void mouseClicked(java.awt.event.MouseEvent evt) {
        jLabel8MouseClicked(evt);
    }
});
    new Phong().setVisible(true); // mở form Quản lý phòng
    this.setVisible(false);
    }//GEN-LAST:event_jLabel8MouseClicked

    private void jLabel9MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel9MouseClicked
    jLabel9.addMouseListener(new java.awt.event.MouseAdapter() {
    public void mouseClicked(java.awt.event.MouseEvent evt) {
        jLabel9MouseClicked(evt);
    }
});
     new Khachhang().setVisible(true); // reload lại trang khách hàng
    this.setVisible(false);
    }//GEN-LAST:event_jLabel9MouseClicked

    private void jLabel10MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel10MouseClicked
    jLabel10.addMouseListener(new java.awt.event.MouseAdapter() {
    public void mouseClicked(java.awt.event.MouseEvent evt) {
        jLabel10MouseClicked(evt);
    }
});
     new Datphong().setVisible(true); // chuyển qua Đặt phòng
    this.setVisible(false);
    }//GEN-LAST:event_jLabel10MouseClicked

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
        java.awt.EventQueue.invokeLater(() -> new Phong().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton chinhsua;
    private javax.swing.JTextField giaqlp;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JComboBox<String> loaiphongqlp;
    private javax.swing.JLabel logout;
    private javax.swing.JTable phongtb;
    private javax.swing.JTextField tenqlp;
    private javax.swing.JButton themvao;
    private javax.swing.JComboBox<String> trangthaiqlp;
    private javax.swing.JButton xoa;
    // End of variables declaration//GEN-END:variables
}
