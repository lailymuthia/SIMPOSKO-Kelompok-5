package controller;

import koneksi.Koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class PengungsiController {

    Connection conn = Koneksi.getConnection();

    // SIMPAN
    public void simpan(String id,
                       String nama,
                       int umur,
                       String jk,
                       String posko){

        try{

            String sql="INSERT INTO pengungsi VALUES(?,?,?,?,?)";

            PreparedStatement ps=
                    conn.prepareStatement(sql);

            ps.setString(1,id);
            ps.setString(2,nama);
            ps.setInt(3,umur);
            ps.setString(4,jk);
            ps.setString(5,posko);

            ps.executeUpdate();

        }catch(Exception e){

            System.out.println(e.getMessage());

        }

    }

    // UBAH
    public void ubah(String id,
                     String nama,
                     int umur,
                     String jk,
                     String posko){

        try{

            String sql=
            "UPDATE pengungsi SET nama_pengungsi=?,umur=?,jenis_kelamin=?,posko=? WHERE id_pengungsi=?";

            PreparedStatement ps=
                    conn.prepareStatement(sql);

            ps.setString(1,nama);
            ps.setInt(2,umur);
            ps.setString(3,jk);
            ps.setString(4,posko);
            ps.setString(5,id);

            ps.executeUpdate();

        }catch(Exception e){

            System.out.println(e.getMessage());

        }

    }

    // HAPUS
    public void hapus(String id){

        try{

            String sql=
                    "DELETE FROM pengungsi WHERE id_pengungsi=?";

            PreparedStatement ps=
                    conn.prepareStatement(sql);

            ps.setString(1,id);

            ps.executeUpdate();

        }catch(Exception e){

            System.out.println(e.getMessage());

        }

    }

    // TAMPIL DATA
    public void tampilData(JTable tabel){

        DefaultTableModel model=
                new DefaultTableModel();

        model.addColumn("ID");
        model.addColumn("Nama");
        model.addColumn("Umur");
        model.addColumn("Jenis Kelamin");
        model.addColumn("Posko");

        try{

            String sql=
                    "SELECT * FROM pengungsi";

            PreparedStatement ps=
                    conn.prepareStatement(sql);

            ResultSet rs=
                    ps.executeQuery();

            while(rs.next()){

                model.addRow(new Object[]{

                    rs.getString("id_pengungsi"),
                    rs.getString("nama_pengungsi"),
                    rs.getInt("umur"),
                    rs.getString("jenis_kelamin"),
                    rs.getString("posko")

                });

            }

            tabel.setModel(model);

        }catch(Exception e){

            System.out.println(e.getMessage());

        }

    }

}