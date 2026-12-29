<%@ page contentType="text/html;charset=UTF-8" language="java" %>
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
    <title>Tambah Eksperimen</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 24px; }
        .field { margin-bottom: 12px; }
        label { display: block; margin-bottom: 4px; font-weight: bold; }
        input { padding: 6px 8px; width: 300px; }
        .error { color: #b91c1c; margin-bottom: 12px; }
    </style>
</head>
<body>
    <h2>Tambah Eksperimen</h2>

    <%
        String error = request.getParameter("error");
        if (error != null && !error.trim().isEmpty()) {
    %>
        <div class="error"><%= escHtml(error) %></div>
    <%
        }
    %>

    <form action="<%= request.getContextPath() %>/EksperimenServlet" method="post">
        <div class="field">
            <label for="nama_model">Nama Model</label>
            <input type="text" id="nama_model" name="nama_model" required maxlength="50">
        </div>
        <div class="field">
            <label for="algoritma">Algoritma</label>
            <input type="text" id="algoritma" name="algoritma" required maxlength="30">
        </div>
        <div class="field">
            <label for="akurasi">Akurasi (%)</label>
            <input type="number" id="akurasi" name="akurasi" step="0.1" min="0" max="100" required>
        </div>
        <button type="submit">Simpan</button>
        <a href="daftareksperimen.jsp">Kembali</a>
    </form>
</body>
</html>