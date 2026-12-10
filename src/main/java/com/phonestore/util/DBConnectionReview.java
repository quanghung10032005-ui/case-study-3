package com.phonestore.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * File mẫu cấu hình kết nối Database.
 * Khi clone dự án về máy: tạo file DBConnection.java cùng thư mục,
 * copy nội dung file này sang, đổi tên class thành DBConnection và điền mật
 * khẩu MySQL.
 */
public class DBConnectionReview {
    private static final String URL = "jdbc:mysql://localhost:3306/phone_store_db"
            + "?useSSL=false&allowPublicKeyRetrieval=true"
            + "&serverTimezone=Asia/Ho_Chi_Minh&characterEncoding=UTF-8";
    private static final String USER = "root";
    private static final String PASSWORD = "YOUR_MYSQL_PASSWORD";

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Không tìm thấy MySQL JDBC Driver!", e);
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}