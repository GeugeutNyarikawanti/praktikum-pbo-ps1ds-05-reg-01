/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package classes;

/**
 *
 * @author Geugeut
 */

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBC {
    private static final String URL = "jdbc:mysql://localhost:3306/test?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "GEUsd4t4??_";

    private Connection conn;
    private Statement stmt;
    private ResultSet rs;
    private String message;

    public JDBC() {
        connect();
    }

    private void connect() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            stmt = conn.createStatement();
            message = "Koneksi berhasil";
        } catch (ClassNotFoundException | SQLException e) {
            message = "Koneksi gagal: " + e.getMessage();
        }
    }

    public boolean runQuery(String query) {
        try {
            if (conn == null || conn.isClosed()) {
                connect();
            }
            stmt.executeUpdate(query);
            message = "Query berhasil dijalankan";
            return true;
        } catch (SQLException e) {
            message = "Query gagal: " + e.getMessage();
            return false;
        }
    }

    public boolean runUpdate(String sql, Object... params) {
        try {
            if (conn == null || conn.isClosed()) {
                connect();
            }
            if (conn == null) {
                message = "Koneksi database null: " + message;
                return false;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                for (int i = 0; i < params.length; i++) {
                    ps.setObject(i + 1, params[i]);
                }
                ps.executeUpdate();
            }
            message = "Query berhasil dijalankan";
            return true;
        } catch (SQLException e) {
            message = "Query gagal: " + e.getMessage();
            return false;
        }
    }

    public ResultSet getData(String query) {
        try {
            if (conn == null || conn.isClosed() || stmt == null) {
                connect();
            }
            if (stmt == null) {
                return null;
            }
            rs = stmt.executeQuery(query);
            return rs;
        } catch (SQLException e) {
            message = "Gagal mengambil data: " + e.getMessage();
            return null;
        }
    }

    public void disconnect() {
        try {
            if (rs != null && !rs.isClosed()) {
                rs.close();
            }
            if (stmt != null && !stmt.isClosed()) {
                stmt.close();
            }
            if (conn != null && !conn.isClosed()) {
                conn.close();
            }
        } catch (SQLException e) {
            message = "Gagal menutup koneksi: " + e.getMessage();
        }
    }

    public String getMessage() {
        return message;
    }
}