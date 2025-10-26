
package client;

import database.MyConnection;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author ADMIN
 */
public class Diem extends javax.swing.JFrame {

    private Socket socket;

    public Diem(Socket socket, String user) {
        initComponents();
        this.socket = socket;
        loadTableData();
        
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tb_diem = new javax.swing.JTable();
        btn_thoat = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setText("Bảng điểm của bạn");

        tb_diem.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "STT", "Điểm", "Thời gian ", "Ngày"
            }
        ));
        jScrollPane1.setViewportView(tb_diem);
        if (tb_diem.getColumnModel().getColumnCount() > 0) {
            tb_diem.getColumnModel().getColumn(0).setPreferredWidth(40);
            tb_diem.getColumnModel().getColumn(1).setPreferredWidth(70);
            tb_diem.getColumnModel().getColumn(2).setPreferredWidth(120);
            tb_diem.getColumnModel().getColumn(3).setPreferredWidth(150);
        }

        btn_thoat.setText("Thoát");
        btn_thoat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_thoatActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(180, 180, 180)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 247, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(40, 40, 40)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 499, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(251, 251, 251)
                        .addComponent(btn_thoat)))
                .addContainerGap(45, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 255, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(btn_thoat)
                .addGap(18, 18, 18))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_thoatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_thoatActionPerformed
        Home form = new Home(socket, CurrentUser.username);
        form.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btn_thoatActionPerformed
    private void loadTableData() {
    DefaultTableModel model = (DefaultTableModel) tb_diem.getModel();
    model.setRowCount(0); // Xóa dữ liệu cũ

    try {
        DataOutputStream out = new DataOutputStream(socket.getOutputStream());
        DataInputStream in = new DataInputStream(socket.getInputStream());

        // Gửi lệnh yêu cầu lấy điểm
        out.writeUTF("GET_SCORES");
        out.writeInt(CurrentUser.userId);
        out.flush();

        // Nhận số lượng kết quả
        int count = in.readInt();
        System.out.println("📥 Nhận " + count + " dòng điểm từ server");

        for (int i = 0; i < count; i++) {
            String line = in.readUTF();
            if (line.startsWith("ERROR|")) {
                JOptionPane.showMessageDialog(this, "Lỗi từ server: " + line.substring(6));
                return;
            }

            String[] parts = line.split("\\|");
            if (parts.length >= 3) {
                float score = Float.parseFloat(parts[0]);
                int duration = Integer.parseInt(parts[1]);
                String date = parts[2];

                int minutes = duration / 60;
                int seconds = duration % 60;
                String formattedDuration = minutes + "p " + seconds + "s";

                Object[] row = {i + 1, score, formattedDuration, date};
                model.addRow(row);
            }
        }

        if (count == 0) {
            JOptionPane.showMessageDialog(this, "Chưa có kết quả nào được lưu!");
        }

    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "⚠️ Lỗi khi tải dữ liệu điểm: " + e.getMessage());
    }
}


    


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_thoat;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tb_diem;
    // End of variables declaration//GEN-END:variables
}
