/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

import classes.JDBC;
import java.io.IOException;
import java.sql.ResultSet;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "BarangServlet", urlPatterns = {"/BarangServlet"})
public class BarangServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        JDBC db = new JDBC();
        String status = "error";

        if (db.isConnected) {
            String menu = request.getParameter("m");

            if ("upd".equals(menu)) {
                String id = request.getParameter("id");
                String nama = request.getParameter("nama");

                // Mengecek apakah nama sudah digunakan barang lain
                ResultSet rs = db.getData(
                    "select id_barang from barang "
                    + "where nama = '" + nama + "' "
                    + "and id_barang <> '" + id + "'"
                );

                try {
                    if (rs != null && rs.next()) {
                        status = "duplicate";
                    } else {
                        db.runQuery(
                            "update barang set nama = '" + nama
                            + "' where id_barang = '" + id + "'"
                        );
                        status = "success";
                    }
                } catch (java.sql.SQLException e) {
                    status = "error";
                    e.printStackTrace();
                }

            } else if ("del".equals(menu)) {
                String id = request.getParameter("id");

                db.runQuery(
                    "delete from barang where id_barang = '" + id + "'"
                );

                status = "success";

            } else {
                String nama = request.getParameter("nama");

                // Mengecek apakah nama barang sudah terdaftar
                ResultSet rs = db.getData(
                    "select id_barang from barang "
                    + "where nama = '" + nama + "'"
                );

                try {
                    if (rs != null && rs.next()) {
                        status = "duplicate";
                    } else {
                        db.runQuery(
                            "insert into barang (nama) values ('" + nama + "')"
                        );
                        status = "success";
                    }
                } catch (java.sql.SQLException e) {
                    status = "error";
                    e.printStackTrace();
                }
            }

            db.disconnect();
        }

        response.sendRedirect("daftarbarang.jsp?status=" + status);
    }

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
}