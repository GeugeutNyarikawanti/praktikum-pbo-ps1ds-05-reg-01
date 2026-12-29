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
    <title>Edit Eksperimen</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 24px; }
        .field { margin-bottom: 12px; }
        label { display: block; margin-bottom: 4px; font-weight: bold; }
        input { padding: 6px 8px; width: 300px; }
        .error { color: #b91c1c; margin-bottom: 12px; }
    </style>
</head>
<body>
    <h2>Edit Eksperimen</h2>

    <%
        String error = request.getParameter("error");
        if (error != null && !error.trim().isEmpty()) {
    %>
        <div class="error"><%= escHtml(error) %></div>
    <%
        }

        String idParam = request.getParameter("id");
        int id = 0;
        String namaModel = "";
        String algoritma = "";
        double akurasi = 0.0;
        boolean ditemukan = false;

        if (idParam != null) {
            try {
                id = Integer.parseInt(idParam.trim());
                JDBC db = new JDBC();
                ResultSet rs = db.getData("SELECT id, nama_model, algoritma, akurasi FROM eksperimen WHERE id = " + id);
                if (rs != null && rs.next()) {
                    ditemukan = true;
                    namaModel = rs.getString("nama_model");
                    algoritma = rs.getString("algoritma");
                    akurasi = rs.getDouble("akurasi");
                }
                db.disconnect();
            } catch (NumberFormatException ignored) {
                ditemukan = false;
            }
        }

        if (!ditemukan) {
    %>
        <p>Data eksperimen tidak ditemukan.</p>
        <a href="daftareksperimen.jsp">Kembali ke Daftar</a>
    <%
        } else {
    %>
        <form action="<%= request.getContextPath() %>/EksperimenServlet?m=upd&amp;id=<%= id %>" method="post">
            <div class="field">
                <label for="nama_model">Nama Model</label>
                <input type="text" id="nama_model" name="nama_model" value="<%= escHtml(namaModel) %>" required maxlength="50">
            </div>
            <div class="field">
                <label for="algoritma">Algoritma</label>
                <input type="text" id="algoritma" name="algoritma" value="<%= escHtml(algoritma) %>" required maxlength="30">
            </div>
            <div class="field">
                <label for="akurasi">Akurasi (%)</label>
                <input type="number" id="akurasi" name="akurasi" step="0.1" min="0" max="100" value="<%= String.format(Locale.US, "%.1f", akurasi) %>" required>
            </div>
            <button type="submit">Update</button>
            <a href="daftareksperimen.jsp">Batal</a>
        </form>
    <%
        }
    %>
</body>
</html>