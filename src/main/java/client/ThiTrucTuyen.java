
package client;

import database.MyConnection;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import javax.swing.JOptionPane;
import javax.swing.Timer;


public class ThiTrucTuyen extends javax.swing.JFrame {
    private Socket socket;
    private final int totalTime = 600;    
    private int timeRemaining = totalTime; 
    private boolean submitted = false; 

    
    ArrayList<Question> listCauHoi = new ArrayList<>();
    int currentIndex = 0;
    HashMap<Integer, String> userAnswers = new HashMap<>();

    
    public ThiTrucTuyen(Socket socket) {
        initComponents();
        pb_time.setMaximum(totalTime);
        pb_time.setValue(timeRemaining);
    
        this.socket = socket;
        loadQuestions();
        if (!listCauHoi.isEmpty()) {
            showQuestion(currentIndex);
        }
        
        Timer timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (timeRemaining <= 0) {
                    ((Timer) e.getSource()).stop();
                    if (!submitted) { // chỉ nộp 1 lần duy nhất
                        JOptionPane.showMessageDialog(null, "⏰ Hết giờ! Bài thi sẽ tự động nộp.");
                        btn_nopbaiActionPerformed(null);
                        }
                    return;
                }

                pb_time.setValue(timeRemaining);
                pb_time.setString((timeRemaining / 60) + " phút " + (timeRemaining % 60) + " giây");
                timeRemaining--;
            }
        });
        timer.start();

        
        rbt_a.addActionListener(e -> userAnswers.put(currentIndex, "A"));
        rbt_b.addActionListener(e -> userAnswers.put(currentIndex, "B"));
        rbt_c.addActionListener(e -> userAnswers.put(currentIndex, "C"));
        rbt_d.addActionListener(e -> userAnswers.put(currentIndex, "D"));
    }
    

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        lb_socau = new javax.swing.JLabel();
        lb_thoigian = new javax.swing.JLabel();
        pb_cauhoi = new javax.swing.JProgressBar();
        pb_time = new javax.swing.JProgressBar();
        jScrollPane1 = new javax.swing.JScrollPane();
        txt_cauhoi = new javax.swing.JTextArea();
        rbt_a = new javax.swing.JRadioButton();
        rbt_b = new javax.swing.JRadioButton();
        rbt_c = new javax.swing.JRadioButton();
        rbt_d = new javax.swing.JRadioButton();
        btn_cback = new javax.swing.JButton();
        btn_next = new javax.swing.JButton();
        btn_nopbai = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lb_socau.setText("Câu hỏi:");

        lb_thoigian.setText("Thời gian:");

        pb_cauhoi.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        pb_cauhoi.setMaximum(10);
        pb_cauhoi.setStringPainted(true);

        pb_time.setMaximum(600);
        pb_time.setValue(600);
        pb_time.setStringPainted(true);

        txt_cauhoi.setEditable(false);
        txt_cauhoi.setColumns(20);
        txt_cauhoi.setRows(5);
        jScrollPane1.setViewportView(txt_cauhoi);

        buttonGroup1.add(rbt_a);
        rbt_a.setText("A");

        buttonGroup1.add(rbt_b);
        rbt_b.setText("B");

        buttonGroup1.add(rbt_c);
        rbt_c.setText("C");

        buttonGroup1.add(rbt_d);
        rbt_d.setText("D");

        btn_cback.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btn_cback.setText("Quay Lại");
        btn_cback.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_cbackActionPerformed(evt);
            }
        });

        btn_next.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btn_next.setText("Tiếp Theo");
        btn_next.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_nextActionPerformed(evt);
            }
        });

        btn_nopbai.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btn_nopbai.setText("Nộp Bài");
        btn_nopbai.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_nopbaiActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(47, 47, 47)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btn_cback)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btn_next)
                        .addGap(147, 147, 147)
                        .addComponent(btn_nopbai))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(lb_socau)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(pb_cauhoi, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 283, Short.MAX_VALUE)
                        .addComponent(lb_thoigian)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(pb_time, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(65, 65, 65))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(61, 61, 61)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(rbt_a)
                    .addComponent(rbt_c))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(rbt_d)
                    .addComponent(rbt_b))
                .addGap(259, 259, 259))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(pb_time, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lb_socau, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lb_thoigian, javax.swing.GroupLayout.DEFAULT_SIZE, 26, Short.MAX_VALUE)
                    .addComponent(pb_cauhoi, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(45, 45, 45)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(rbt_a)
                    .addComponent(rbt_b))
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(rbt_c)
                    .addComponent(rbt_d))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 70, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_cback)
                    .addComponent(btn_next)
                    .addComponent(btn_nopbai))
                .addGap(40, 40, 40))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_nextActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_nextActionPerformed
        if (currentIndex < listCauHoi.size() - 1) {
            currentIndex++;
            showQuestion(currentIndex);
        } else {
            JOptionPane.showMessageDialog(this, "Bạn đã đến câu cuối cùng!");
        }

        btn_cback.setEnabled(currentIndex > 0);
        btn_next.setEnabled(currentIndex < listCauHoi.size() - 1);
    }//GEN-LAST:event_btn_nextActionPerformed

    private void btn_cbackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_cbackActionPerformed
        if (currentIndex > 0) {
            currentIndex--;
            showQuestion(currentIndex);
        } else {
            JOptionPane.showMessageDialog(this, "Bạn đang ở câu đầu tiên!");
        }

        btn_cback.setEnabled(currentIndex > 0);
        btn_next.setEnabled(currentIndex < listCauHoi.size() - 1);
    }//GEN-LAST:event_btn_cbackActionPerformed

    private void btn_nopbaiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_nopbaiActionPerformed
        if (submitted) return;  
        submitted = true;

        int score = 0;
        for (int i = 0; i < listCauHoi.size(); i++) {
            Question q = listCauHoi.get(i);
            String userAnswer = userAnswers.get(i);
            if (userAnswer != null && userAnswer.equalsIgnoreCase(q.getCorrectAnswer())) {
                score++;
            }
        }

        int diem = (int) Math.round(score * 10.0 / listCauHoi.size());
        int timeUsed = totalTime - timeRemaining; //thời gian đã làm (giây)
        double minutesUsed = timeUsed / 60.0;


        try {
            DataOutputStream out = new DataOutputStream(socket.getOutputStream());
            DataInputStream in = new DataInputStream(socket.getInputStream());

            out.writeUTF("SUBMIT_RESULT"); // Gửi lệnh nộp bài cho server
            out.writeInt(CurrentUser.userId); // Gửi user_id thật
            out.writeInt(diem);               // Gửi điểm
            out.writeInt(timeUsed);           // Gửi thời gian làm bài (giây)
            out.flush();

            JOptionPane.showMessageDialog(this, "✅ Bạn đã nộp bài thành công!\n"+
                    "🎯 Điểm của bạn: " + diem );
            new Home(socket, CurrentUser.username).setVisible(true);
            this.dispose();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "❌ Lỗi khi gửi kết quả về server: " + e.getMessage());
        }
    }//GEN-LAST:event_btn_nopbaiActionPerformed
    
    private void loadQuestions() {
        try {
            DataOutputStream out = new DataOutputStream(socket.getOutputStream());
            DataInputStream in = new DataInputStream(socket.getInputStream());

            out.writeUTF("GET_QUESTIONS"); // gửi yêu cầu
            out.flush();

            int size = in.readInt(); // nhận số câu hỏi
            listCauHoi.clear();

            for (int i = 0; i < size; i++) {
                String line = in.readUTF(); // câu hỏi dạng: text|A|B|C|D|correct
                String[] parts = line.split("\\|");
                Question q = new Question(
                    i+1,
                    parts[0], // question_text
                    parts[1],
                    parts[2],
                    parts[3],
                    parts[4],
                    parts[5]
                );
                listCauHoi.add(q);
            }   

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi tải câu hỏi từ server: " + e.getMessage());
        }
    }
    private void showQuestion(int index) {
        pb_cauhoi.setValue(index + 1);
        pb_cauhoi.setString("Câu " + (index + 1) + "/" + listCauHoi.size());

        if (index < 0 || index >= listCauHoi.size()) {
            JOptionPane.showMessageDialog(this, "Đã hết câu hỏi!");
            return;
        }

        Question q = listCauHoi.get(index);
        txt_cauhoi.setText("Câu " + (index + 1) + ": " + q.getQuestionText());
        rbt_a.setText("A. " + q.getOptionA());
        rbt_b.setText("B. " + q.getOptionB());
        rbt_c.setText("C. " + q.getOptionC());
        rbt_d.setText("D. " + q.getOptionD());
        buttonGroup1.clearSelection();
    }


    
    
    
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_cback;
    private javax.swing.JButton btn_next;
    private javax.swing.JButton btn_nopbai;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lb_socau;
    private javax.swing.JLabel lb_thoigian;
    private javax.swing.JProgressBar pb_cauhoi;
    private javax.swing.JProgressBar pb_time;
    private javax.swing.JRadioButton rbt_a;
    private javax.swing.JRadioButton rbt_b;
    private javax.swing.JRadioButton rbt_c;
    private javax.swing.JRadioButton rbt_d;
    private javax.swing.JTextArea txt_cauhoi;
    // End of variables declaration//GEN-END:variables
}
