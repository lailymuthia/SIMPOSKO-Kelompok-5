package controller;

import koneksi.Koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class PoskoController {

    Connection conn = Koneksi.getConnection();

    // CREATE
    public void simpan(String idPosko,
                       String namaPosko,
                       String alamat,
                       int kapasitas) {

        try {

            String sql =
            "INSERT INTO posko(id_posko,nama_posko,alamat,kapasitas) VALUES(?,?,?,?)";

            PreparedStatement ps =
            conn.prepareStatement(sql);

            ps.setString(1, idPosko);
            ps.setString(2, namaPosko);
            ps.setString(3, alamat);
            ps.setInt(4, kapasitas);

            ps.executeUpdate();

            System.out.println("Data berhasil disimpan");

        } catch (Exception e) {

            System.out.println("Gagal Simpan : " + e.getMessage());

        }

    }

    // UPDATE
    public void ubah(String idPosko,
                     String namaPosko,
                     String alamat,
                     int kapasitas) {

        try {

            String sql =
            "UPDATE posko SET nama_posko=?, alamat=?, kapasitas=? WHERE id_posko=?";

            PreparedStatement ps =
            conn.prepareStatement(sql);

            ps.setString(1, namaPosko);
            ps.setString(2, alamat);
            ps.setInt(3, kapasitas);
            ps.setString(4, idPosko);

            ps.executeUpdate();

            System.out.println("Data berhasil diubah");

        } catch (Exception e) {

            System.out.println("Gagal Ubah : " + e.getMessage());

        }

    }

    // DELETE
    public void hapus(String idPosko) {

        try {

            String sql =
            "DELETE FROM posko WHERE id_posko=?";

            PreparedStatement ps =
            conn.prepareStatement(sql);

            ps.setString(1, idPosko);

            ps.executeUpdate();

            System.out.println("Data berhasil dihapus");

        } catch (Exception e) {

            System.out.println("Gagal Hapus : " + e.getMessage());

        }

    }

    // READ
    public void tampilData(JTable tabel) {

    DefaultTableModel model = new DefaultTableModel();

    model.addColumn("ID Posko");
    model.addColumn("Nama Posko");
    model.addColumn("Alamat");
    model.addColumn("Kapasitas");

    try {

        String sql = "SELECT * FROM posko";

        PreparedStatement ps =
                conn.prepareStatement(sql);

        ResultSet rs =
                ps.executeQuery();

        while (rs.next()) {

            model.addRow(new Object[]{

                rs.getString("id_posko"),
                rs.getString("nama_posko"),
                rs.getString("alamat"),
                rs.getInt("kapasitas")

            });

        }

        tabel.setModel(model);

    } catch (Exception e) {

        System.out.println(e.getMessage());

    }

}

}