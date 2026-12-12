package frame;

import CRUD.crud;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;

public class testFrame extends javax.swing.JFrame {

    crud koneksiDB = new crud();
    Connection koneksiDatabase;

    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JTextField txtGenre;
    private javax.swing.JTextField txtJudul;
    private javax.swing.JTextField txtKode;
    private javax.swing.JTextField txtStok;
    private javax.swing.JTextField txtTahun;

    public testFrame() {
        initComponents();
        this.setLocationRelativeTo(null);
        try {
            koneksiDatabase = koneksiDB.getKoneksi();
            System.out.println("Frame berhasil dikoneksikan ke database");
        } catch (SQLException e) {
            System.err.println("Koneksi gagal: " + e.toString());
        }
    }

    private void initComponents() {
        jLabel1 = new javax.swing.JLabel("Kode DVD");
        jLabel2 = new javax.swing.JLabel("Judul");
        jLabel3 = new javax.swing.JLabel("Genre");
        jLabel4 = new javax.swing.JLabel("Stok");
        jLabel5 = new javax.swing.JLabel("Tahun");

        txtKode = new javax.swing.JTextField();
        txtJudul = new javax.swing.JTextField();
        txtGenre = new javax.swing.JTextField();
        txtStok = new javax.swing.JTextField();
        txtTahun = new javax.swing.JTextField();

        jButton1 = new javax.swing.JButton("Simpan Prepared Statement Manual");
        jButton2 = new javax.swing.JButton("Simpan Prepared dari dbCRUD");
        jButton3 = new javax.swing.JButton("Simpan Statement Manual");
        jButton4 = new javax.swing.JButton("Simpan Statement dari dbCRUD");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Input Data DVD");

        jButton1.addActionListener(evt -> jButton1ActionPerformed(evt));
        jButton2.addActionListener(evt -> jButton2ActionPerformed(evt));
        jButton3.addActionListener(evt -> jButton3ActionPerformed(evt));
        jButton4.addActionListener(evt -> jButton4ActionPerformed(evt));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtKode)
                            .addComponent(txtJudul)
                            .addComponent(txtGenre)
                            .addComponent(txtStok)
                            .addComponent(txtTahun)))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, 220, Short.MAX_VALUE)
                            .addComponent(jButton2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jButton3, javax.swing.GroupLayout.DEFAULT_SIZE, 220, Short.MAX_VALUE)
                            .addComponent(jButton4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap(30, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtKode, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtJudul, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtGenre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtStok, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtTahun, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(24, 24, 24)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1)
                    .addComponent(jButton3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton2)
                    .addComponent(jButton4))
                .addContainerGap(25, Short.MAX_VALUE))
        );

        pack();
    }

    // 1. Tombol Simpan PreparedStatement Manual
    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            String SimpanData = "INSERT INTO dvd (KodeDVD, judul, genre, stok, tahun) VALUES (?, ?, ?, ?, ?)";
            Statement cekPrimaryKey = koneksiDatabase.createStatement();
            ResultSet hasilcekPrimary = cekPrimaryKey.executeQuery("SELECT * FROM dvd WHERE KodeDVD='" + txtKode.getText() + "'");

            if (hasilcekPrimary.next()) {
                JOptionPane.showMessageDialog(null, "Kode Primary Key Sudah Terdaftar");
                hasilcekPrimary.close();
                cekPrimaryKey.close();
            } else {
                PreparedStatement perintahSimpan = koneksiDatabase.prepareStatement(SimpanData);
                perintahSimpan.setString(1, txtKode.getText());
                perintahSimpan.setString(2, txtJudul.getText());
                perintahSimpan.setString(3, txtGenre.getText());
                perintahSimpan.setString(4, txtStok.getText());
                perintahSimpan.setString(5, txtTahun.getText());
                perintahSimpan.executeUpdate();

                JOptionPane.showMessageDialog(null, "Data Berhasil Disimpan");
                perintahSimpan.close();
                hasilcekPrimary.close();
                cekPrimaryKey.close();
            }
        } catch (Exception e) {
            System.err.println(e.toString());
        }
    }

    // 2. Tombol Simpan PreparedStatement Semi-Dinamis (dari class crud)
    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {
        new crud().SimpanDVDPreparedStmt(
            txtKode.getText(),
            txtJudul.getText(),
            txtGenre.getText(),
            txtStok.getText(),
            txtTahun.getText()
        );
    }

    // 3. Tombol Simpan Statement Manual
    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            String kode = txtKode.getText();
            String judul = txtJudul.getText();
            String genre = txtGenre.getText();
            String stok = txtStok.getText();
            String tahun = txtTahun.getText();
            String SQL = "INSERT INTO dvd (KodeDVD, judul, genre, stok, tahun) VALUES ('" + kode + "','" + judul + "','" + genre + "','" + stok + "','" + tahun + "')";

            Statement perintah = koneksiDatabase.createStatement();
            ResultSet hasil = perintah.executeQuery("SELECT * FROM dvd WHERE KodeDVD='" + kode + "'");

            if (hasil.next()) {
                JOptionPane.showMessageDialog(null, "Kode DVD sudah terdaftar");
                hasil.close();
                perintah.close();
            } else {
                perintah.executeUpdate(SQL);
                perintah.close();
                hasil.close();
                JOptionPane.showMessageDialog(null, "Data Berhasil Disimpan");
            }
        } catch (Exception e) {
            System.out.println(e.toString());
        }
    }

    // 4. Tombol Simpan Statement Semi-Dinamis (dari class crud)
    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            String kode = txtKode.getText();
            String judul = txtJudul.getText();
            String genre = txtGenre.getText();
            String stok = txtStok.getText();
            String tahun = txtTahun.getText();

            new crud().SimpanDVDStatement(kode, judul, genre, stok, tahun);
        } catch (Exception e) {
            System.out.println(e.toString());
        }
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            new testFrame().setVisible(true);
        });
    }
}