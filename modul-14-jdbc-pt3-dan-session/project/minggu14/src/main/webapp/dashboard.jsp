<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.Date" %>
<%
    // 1. Mencegah browser menyimpan salinan halaman di cache lokal agar tombol 'Back' tidak membocorkan isi halaman setelah logout
    response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
    response.setHeader("Pragma", "no-cache");
    response.setDateHeader("Expires", 0);

    // 2. Mengambil data dari objek implisit 'session' (wajib di-casting dari Object ke String)
    String username = (String) session.getAttribute("username");
    String namaLengkap = (String) session.getAttribute("namaLengkap");

    // 3. Proteksi Rute (Route Guard): Jika atribut bernilai null (belum login / sudah logout), tendang ke login.jsp
    if (username == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
berhasil login!
</html>