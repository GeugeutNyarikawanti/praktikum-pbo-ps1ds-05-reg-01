<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="classes.JDBC, java.sql.ResultSet, java.util.Locale" %>
<%!
    private String escHtml(String s) {
        if (s == null) return "";
        return s.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Daftar Eksperimen</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 24px; }
        .stats { display: flex; gap: 16px; margin-bottom: 18px; flex-wrap: wrap; }
        .card { border: 1px solid #ccc; padding: 12px 16px; border-radius: 6px; min-width: 170px; }
        table { border-collapse: collapse; width: 100%; margin-top: 12px; }
        th, td { border: 1px solid #ccc; padding: 8px 10px; text-align: left; }
        th { background-color: #f4f4f4; }
        .btn { display: inline-block; padding: 8px 14px; background: #1f6feb; color: #fff; text-decoration: none; border-radius: 4px; }
        .error { color: #b91c1c; margin-bottom: 12px; }
    </style>
</head>
<body>
    <h2>Daftar Eksperimen Model</h2>

    <%
        String error = request.getParameter("error");
        if (error != null && !error.trim().isEmpty()) {
    %>
        <div class="error"><%= escHtml(error) %></div>
    <%
        }

        JDBC db = new JDBC();
        int totalEksperimen = 0;
        double rataAkurasi = 0.0;
        double maxAkurasi = 0.0;

        ResultSet rsStat = db.getData(
            "SELECT COUNT(*) AS total, COALESCE(AVG(akurasi), 0) AS rata, COALESCE(MAX(akurasi), 0) AS tertinggi FROM eksperimen"
        );
        if (rsStat != null && rsStat.next()) {
            totalEksperimen = rsStat.getInt("total");
            rataAkurasi = rsStat.getDouble("rata");
            maxAkurasi = rsStat.getDouble("tertinggi");
        }
    %>

    <div class="stats">
        <div class="card">
            <div><strong>Total Eksperimen</strong></div>
            <div><%= totalEksperimen %></div>
        </div>
        <div class="card">
            <div><strong>Rata-rata Akurasi</strong></div>
            <div><%= String.format(Locale.US, "%.2f", rataAkurasi) %>%</div>
        </div>
        <div class="card">
            <div><strong>Akurasi Tertinggi</strong></div>
            <div><%= String.format(Locale.US, "%.2f", maxAkurasi) %>%</div>
        </div>
    </div>

    <a class="btn" href="tambaheksperimen.jsp">Tambah Eksperimen</a>

    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>Nama Model</th>
                <th>Algoritma</th>
                <th>Akurasi (%)</th>
                <th>Status</th>
                <th>Aksi</th>
            </tr>
        </thead>
        <tbody>
        <%
            ResultSet rsData = db.getData("SELECT id, nama_model, algoritma, akurasi FROM eksperimen ORDER BY id ASC");
            boolean adaData = false;
            while (rsData != null && rsData.next()) {
                adaData = true;
                int id = rsData.getInt("id");
                String namaModel = rsData.getString("nama_model");
                String algoritma = rsData.getString("algoritma");
                double akurasi = rsData.getDouble("akurasi");
                String status = (akurasi >= 80.0) ? "Baik" : "Perlu Ditingkatkan";
        %>
            <tr>
                <td><%= id %></td>
                <td><%= escHtml(namaModel) %></td>
                <td><%= escHtml(algoritma) %></td>
                <td><%= String.format(Locale.US, "%.1f", akurasi) %></td>
                <td><%= status %></td>
                <td><a href="editeksperimen.jsp?id=<%= id %>">Update</a></td>
            </tr>
        <%
            }
            if (!adaData) {
        %>
            <tr>
                <td colspan="6">Belum ada data eksperimen.</td>
            </tr>
        <%
            }
            db.disconnect();
        %>
        </tbody>
    </table>
</body>
</html>