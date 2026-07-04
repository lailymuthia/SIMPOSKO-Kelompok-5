package controller;

import koneksi.Koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class LogistikController {

    Connection conn = Koneksi.getConnection();


    public void simpan(String idLogistik, String namaBarang, int jumlah, String satuan) {
        try {

            String sql = "INSERT INTO logistik (id_logistik, nama_barang, jumlah, satuan) VALUES (?, ?, ?, ?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, idLogistik);
            ps.setString(2, namaBarang);
            ps.setInt(3, jumlah);
            ps.setString(4, satuan);

            ps.executeUpdate();
            System.out.println("Data berhasil disimpan");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }


    public void ubah(String idLogistik, String namaBarang, int jumlah, String satuan) {
        try {
            String sql = "UPDATE logistik SET nama_barang=?, jumlah=?, satuan=? WHERE id_logistik=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, namaBarang);
            ps.setInt(2, jumlah);
            ps.setString(3, satuan); 
            ps.setString(4, idLogistik);

            ps.executeUpdate();
            System.out.println("Data berhasil diubah");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }


    public void hapus(String idLogistik) {
        try {
            String sql = "DELETE FROM logistik WHERE id_logistik=?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, idLogistik);

            ps.executeUpdate();
            System.out.println("Data berhasil dihapus");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

   
    public void tampilData(JTable tabel) {
        DefaultTableModel model = new DefaultTableModel();

        model.addColumn("ID Logistik");
        model.addColumn("Nama Barang");
        model.addColumn("Jumlah");
        model.addColumn("Satuan"); 

        try {
            String sql = "SELECT * FROM logistik";

            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("id_logistik"),
                    rs.getString("nama_barang"),
                    rs.getInt("jumlah"),
                    rs.getString("satuan") 
                });
            }

            tabel.setModel(model);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}