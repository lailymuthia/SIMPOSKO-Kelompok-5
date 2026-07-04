package controller;

import koneksi.Koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class RelawanController {

    Connection conn = Koneksi.getConnection();

    // SIMPAN
    public void simpan(String idRelawan,
            String namaRelawan,
            String noHp,
            String tugas,
            String posko) {

        try {

            String sql =
                    "INSERT INTO relawan VALUES(?,?,?,?,?)";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1, idRelawan);
            ps.setString(2, namaRelawan);
            ps.setString(3, noHp);
            ps.setString(4, tugas);
            ps.setString(5, posko);

            ps.executeUpdate();

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

    }

    // UBAH
    public void ubah(String idRelawan,
            String namaRelawan,
            String noHp,
            String tugas,
            String posko) {

        try {

            String sql =
                    "UPDATE relawan SET nama_relawan=?, no_hp=?, tugas=?, posko=? WHERE id_relawan=?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1, namaRelawan);
            ps.setString(2, noHp);
            ps.setString(3, tugas);
            ps.setString(4, posko);
            ps.setString(5, idRelawan);

            ps.executeUpdate();

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

    }

    // HAPUS
    public void hapus(String idRelawan) {

        try {

            String sql =
                    "DELETE FROM relawan WHERE id_relawan=?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1, idRelawan);

            ps.executeUpdate();

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

    }

    // TAMPIL DATA
    public void tampilData(JTable tabel) {

        DefaultTableModel model = new DefaultTableModel();

        model.addColumn("ID Relawan");
        model.addColumn("Nama Relawan");
        model.addColumn("No HP");
        model.addColumn("Tugas");
        model.addColumn("Posko");

        try {

            String sql =
                    "SELECT * FROM relawan";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                model.addRow(new Object[]{
                    rs.getString("id_relawan"),
                    rs.getString("nama_relawan"),
                    rs.getString("no_hp"),
                    rs.getString("tugas"),
                    rs.getString("posko")
                });

            }

            tabel.setModel(model);

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

    }

}