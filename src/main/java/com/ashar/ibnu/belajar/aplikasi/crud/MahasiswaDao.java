package com.ashar.ibnu.belajar.aplikasi.crud;

import java.sql.*;

public class MahasiswaDao {

    private Connection koneksiDatabase;

    private String dbUrl =
        "jdbc:mysql://localhost:3306/aplikasi_crud_java"
        + "?useSSL=false"
        + "&serverTimezone=Asia/Jakarta";

    private String dbUsername = "root";
    private String dbPassword = "";

    public void connect() {
        try {
            koneksiDatabase =
                DriverManager.getConnection(dbUrl, dbUsername, dbPassword);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void disconnect() {
        try {
            if (koneksiDatabase != null) {
                koneksiDatabase.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void simpan(Mahasiswa m) {
        connect();

        String sql =
            "INSERT INTO mahasiswa " +
            "(npm, nama, tempat_lahir, tanggal_lahir, jenis_kelamin, alamat) " +
            "VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps =
                 koneksiDatabase.prepareStatement(sql)) {

            ps.setString(1, m.getNpm());
            ps.setString(2, m.getNama());
            ps.setString(3, m.getTempatLahir());
            ps.setDate(4, new java.sql.Date(m.getTanggalLahir().getTime()));
            ps.setString(5, m.getJenisKelamin().toString());
            ps.setString(6, m.getAlamat());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            disconnect();
        }
    }
}
