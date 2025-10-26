package server;

import database.MyConnection;
import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CauHoi {
    private ServerSocket serverSocket;

    public static void main(String[] args) {
        try {
            System.setOut(new PrintStream(System.out, true, "UTF-8"));
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }

        System.out.println("✅ Server đang chạy tại cổng 12345...");
        new CauHoi().startServer();
    }

    public void startServer() {
        try {
            serverSocket = new ServerSocket(12345);
            System.out.println("🚀 Đang chờ client kết nối...");

            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("🧩 Client kết nối: " + clientSocket.getInetAddress());
                new ClientHandler(clientSocket).start();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

class ClientHandler extends Thread {
    private Socket socket;
    private DataInputStream in;
    private DataOutputStream out;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try {
            in = new DataInputStream(socket.getInputStream());
            out = new DataOutputStream(socket.getOutputStream());

            while (true) {
                String command = in.readUTF(); // Nhận lệnh từ client
                System.out.println("📩 Lệnh nhận từ client: " + command);

                // === ĐĂNG NHẬP ===
                if (command.equals("LOGIN")) {
                    String username = in.readUTF();
                    String password = in.readUTF();
                    System.out.println("👤 Kiểm tra đăng nhập cho user: " + username);

                    try (Connection conn = MyConnection.getConnection()) {
                        String sql = "SELECT user_id, username FROM users WHERE username=? AND password=?";
                        PreparedStatement ps = conn.prepareStatement(sql);
                        ps.setString(1, username);
                        ps.setString(2, password);
                        ResultSet rs = ps.executeQuery();

                        if (rs.next()) {
                            int userId = rs.getInt("user_id");
                            String name = rs.getString("username");

                            out.writeUTF("SUCCESS|" + userId + "|" + name);
                            out.flush();
                            System.out.println("✅ Đăng nhập thành công! user_id=" + userId);
                        } else {
                            out.writeUTF("FAIL");
                            out.flush();
                            System.out.println("❌ Sai tài khoản hoặc mật khẩu!");
                        }
                    } catch (SQLException e) {
                        e.printStackTrace();
                        out.writeUTF("ERROR");
                        out.flush();
                    }
                }


                // === LẤY CÂU HỎI ===
                else if (command.equals("GET_QUESTIONS")) {
                    List<String> questions = getRandomQuestions();
                    out.writeInt(questions.size());
                    for (String q : questions) {
                        out.writeUTF(q);
                    }
                    out.flush();
                    System.out.println("📤 Đã gửi " + questions.size() + " câu hỏi cho client");
                }

                // === GỬI KẾT QUẢ ===
                else if (command.equals("SUBMIT_RESULT")) {
                    int userId = in.readInt();
                    int score = in.readInt();
                    int duration = in.readInt();
                    saveResult(userId, score, duration);
                    System.out.println("📊 Nhận kết quả từ user_id=" + userId + " | Điểm=" + score + " | Thời gian=" + duration + "s");
                }
                else if (command.equals("GET_SCORES")) {
                    try (Connection conn = MyConnection.getConnection()) {
                        int userId = in.readInt();
                        String sql = "SELECT score, duration, date_time FROM results WHERE user_id = ? ORDER BY date_time ASC";
                        PreparedStatement ps = conn.prepareStatement(sql);
                        ps.setInt(1, userId);
                        ResultSet rs = ps.executeQuery();
                        List<String> results = new ArrayList<>();
                        while (rs.next()) {
                            String row = rs.getFloat("score") + "|" +
                            rs.getInt("duration") + "|" +
                            rs.getTimestamp("date_time");
                            results.add(row);
                        }
                        out.writeInt(results.size());
                        for (String row : results) {
                            out.writeUTF(row);
                        }
                        out.flush();
                        System.out.println("📤 Đã gửi " + results.size() + " kết quả cho user_id=" + userId);
                        rs.close();
                        ps.close();
                    } catch (Exception e) {
                        e.printStackTrace();
                        out.writeInt(0);
                        out.writeUTF("ERROR|" + e.getMessage());
                        out.flush();
                    }               
                }
            }

        } catch (Exception e) {
            System.out.println("⚠️ Client ngắt kết nối: " + e.getMessage());
        }
    }

//    // ==============================
//    // 1️⃣ Kiểm tra đăng nhập
//    // ==============================
//    private boolean checkLogin(String username, String password) {
//        try (Connection conn = MyConnection.getConnection()) {
//            String sql = "SELECT * FROM users WHERE username=? AND password=?";
//            PreparedStatement ps = conn.prepareStatement(sql);
//            ps.setString(1, username);
//            ps.setString(2, password);
//            ResultSet rs = ps.executeQuery();
//            return rs.next();
//        } catch (SQLException e) {
//            e.printStackTrace();
//            return false;
//        }
//    }

    // ==============================
    // 2️⃣ Lấy câu hỏi
    // ==============================
    private List<String> getRandomQuestions() {
        List<String> list = new ArrayList<>();
        try (Connection conn = MyConnection.getConnection()) {
            String sql = """
                SELECT question_text, option_a, option_b, option_c, option_d, correct_answer
                FROM questions
                ORDER BY RAND() LIMIT 10
            """;
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String q = rs.getString("question_text") + "|" +
                           rs.getString("option_a") + "|" +
                           rs.getString("option_b") + "|" +
                           rs.getString("option_c") + "|" +
                           rs.getString("option_d") + "|" +
                           rs.getString("correct_answer");
                list.add(q);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // ==============================
    // 3️⃣ Lưu điểm
    // ==============================
    private void saveResult(int userId, int score, int duration) {
        try (Connection conn = MyConnection.getConnection()) {
            String sql = "INSERT INTO results (user_id, score, duration, date_time) VALUES (?, ?, ?, NOW())";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, userId);
            ps.setInt(2, score);
            ps.setInt(3, duration);
            ps.executeUpdate();
            System.out.println("💾 Đã lưu kết quả cho user_id=" + userId);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}



