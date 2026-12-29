/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package servlets;

import classes.JDBC;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/EksperimenServlet")
public class EksperimenServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String mode = request.getParameter("m");
        String idParam = request.getParameter("id");
        String namaModel = request.getParameter("nama_model");
        String algoritma = request.getParameter("algoritma");
        String akurasiStr = request.getParameter("akurasi");

        boolean isUpdate = "upd".equalsIgnoreCase(mode);
        String targetForm = isUpdate
                ? "editeksperimen.jsp?id=" + (idParam != null ? idParam : "")
                : "tambaheksperimen.jsp";

        if (namaModel == null || namaModel.trim().isEmpty()
                || algoritma == null || algoritma.trim().isEmpty()
                || akurasiStr == null || akurasiStr.trim().isEmpty()) {
            redirectWithError(response, targetForm, "Semua field wajib diisi.");
            return;
        }

        double akurasi;
        try {
            akurasi = Double.parseDouble(akurasiStr.trim().replace(',', '.'));
            if (Double.isNaN(akurasi) || Double.isInfinite(akurasi) || akurasi < 0.0 || akurasi > 100.0) {
                redirectWithError(response, targetForm, "Akurasi harus berupa angka antara 0 sampai 100.");
                return;
            }
        } catch (NumberFormatException e) {
            redirectWithError(response, targetForm, "Akurasi harus berupa angka valid (0 - 100).");
            return;
        }

        JDBC db = new JDBC();
        boolean ok;

        try {
            if (isUpdate) {
                int id = Integer.parseInt(idParam.trim());
                String sql = "UPDATE eksperimen SET nama_model = ?, algoritma = ?, akurasi = ? WHERE id = ?";
                ok = db.runUpdate(sql, namaModel.trim(), algoritma.trim(), akurasi, id);
            } else {
                String sql = "INSERT INTO eksperimen (nama_model, algoritma, akurasi) VALUES (?, ?, ?)";
                ok = db.runUpdate(sql, namaModel.trim(), algoritma.trim(), akurasi);
            }
        } catch (NumberFormatException e) {
            db.disconnect();
            redirectWithError(response, "daftareksperimen.jsp", "ID eksperimen tidak valid.");
            return;
        } finally {
            db.disconnect();
        }

        if (ok) {
            response.sendRedirect("daftareksperimen.jsp");
        } else {
            System.err.println("EksperimenServlet DB error: " + db.getMessage());
            redirectWithError(response, targetForm, "Gagal simpan: cek log.");
        }
    }

    private void redirectWithError(HttpServletResponse response, String target, String msg)
            throws IOException {
        String sep = target.contains("?") ? "&" : "?";
        String encoded = URLEncoder.encode(msg, StandardCharsets.UTF_8.name());
        response.sendRedirect(target + sep + "error=" + encoded);
    }
}
