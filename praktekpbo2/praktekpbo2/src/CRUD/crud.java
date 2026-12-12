package CRUD;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;

public class crud {
   private String url = "jdbc:mysql://localhost:3306/praktekpbo2";
    private String username = "root";
    private String password = "";

    public Connection getKoneksi() throws SQLException {
        try {
            Driver mysqldriver = new com.mysql.jdbc.Driver();
            DriverManager.registerDriver(mysqldriver);
        } catch (SQLException e) {
            System.err.println(e.toString());
        }
        return DriverManager.getConnection(this.url, this.username, this.password);
    }

    public boolean duplicateKey(String table, String primaryKey, String value) {
        boolean hasil = false;
        try {
            Statement sts = getKoneksi().createStatement();
            ResultSet rs = sts.executeQuery("SELECT * FROM " + table + " WHERE " + primaryKey + "='" + value + "'");
            hasil = rs.next();
            rs.close();
            sts.close();
            getKoneksi().close();
        } catch (Exception e) {
            System.err.println(e.toString());
        }
        return hasil;
    }

    // Metode Semi-Dinamis menggunakan PreparedStatement
    public void SimpanDVDPreparedStmt(String Kode, String Judul, String Genre, String stok, String tahun) {
        try {
            if (duplicateKey("DVD", "KodeDVD", Kode)) {
                JOptionPane.showMessageDialog(null, "Kode DVD sudah terdaftar");
            } else {
                String SQL = "INSERT INTO DVD (KodeDVD,judul,genre,stok,tahun) VALUE (?, ?, ?, ?, ?)";
                PreparedStatement simpan = getKoneksi().prepareStatement(SQL);
                simpan.setString(1, Kode);
                simpan.setString(2, Judul);
                simpan.setString(3, Genre);
                simpan.setString(4, stok);
                simpan.setString(5, tahun);
                simpan.executeUpdate();
                JOptionPane.showMessageDialog(null, "Data Berhasil Disimpan");
                simpan.close();
                getKoneksi().close();
            }
        } catch (Exception e) {
            System.err.println(e.toString());
        }
    }

    // Metode Semi-Dinamis menggunakan Statement
    public void SimpanDVDStatement(String Kode, String Judul, String Genre, String stok, String tahun) {
        try {
            if (duplicateKey("DVD", "KodeDVD", Kode)) {
                JOptionPane.showMessageDialog(null, "Kode sudah terdaftar");
            } else {
                String SQL = "INSERT INTO DVD (KodeDVD,judul,genre,stok,tahun) VALUE('" + Kode + "','" + Judul + "','" + Genre + "','" + stok + "','" + tahun + "')";
                Statement perintah = getKoneksi().createStatement();
                perintah.executeUpdate(SQL);
                perintah.close();
                getKoneksi().close();
                JOptionPane.showMessageDialog(null, "Data Berhasil Disimpan");
            }
        } catch (Exception e) {
            System.err.println(e.toString());
        }
    }
}