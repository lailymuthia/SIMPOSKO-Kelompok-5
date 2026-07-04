package simposko;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import koneksi.Koneksi;

public class DistribusiLogistik {

    public static String hitung() {

        try {

            Connection conn = Koneksi.getConnection();

            String hasil = "";

            // ==========================
            // TOTAL LOGISTIK
            // ==========================

            int totalLogistik = 0;

            PreparedStatement psTotal =
                    conn.prepareStatement(
                    "SELECT SUM(jumlah) AS total FROM logistik");

            ResultSet rsTotal =
                    psTotal.executeQuery();

            if(rsTotal.next()){
                totalLogistik = rsTotal.getInt("total");
            }

            // ==========================
            // JUMLAH POSKO
            // ==========================

            int jumlahPosko = 1;

            PreparedStatement psJumlah =
                    conn.prepareStatement(
                    "SELECT COUNT(*) AS jumlah FROM posko");

            ResultSet rsJumlah =
                    psJumlah.executeQuery();

            if(rsJumlah.next()){
                jumlahPosko = rsJumlah.getInt("jumlah");
            }

            if(jumlahPosko == 0){
                jumlahPosko = 1;
            }

            int logistikPerPosko =
                    totalLogistik / jumlahPosko;

            // ==========================
            // DATA POSKO
            // ==========================

            PreparedStatement psPosko =
                    conn.prepareStatement(
                    "SELECT id_posko, nama_posko, alamat FROM posko");

            ResultSet rsPosko =
                    psPosko.executeQuery();

            while(rsPosko.next()){

                String id = rsPosko.getString("id_posko");
                String namaPosko = rsPosko.getString("nama_posko");

                hasil += "=================================\n";
                hasil += "POSKO : "
                        + namaPosko
                        + "\n";

                hasil += "Alamat : "
                        + rsPosko.getString("alamat")
                        + "\n\n";

                // ======================
                // PENGUNGSI
                // ======================

                hasil += "PENGUNGSI\n";

                // Diubah agar mencari berdasarkan id_posko ATAU nama_posko yang diketik di form
                PreparedStatement psP =
                        conn.prepareStatement(
                        "SELECT nama_pengungsi FROM pengungsi WHERE posko=? OR posko=?");

                psP.setString(1, id);
                psP.setString(2, namaPosko);

                ResultSet rsP =
                        psP.executeQuery();

                while(rsP.next()){

                    hasil += "- "
                            + rsP.getString("nama_pengungsi")
                            + "\n";

                }

                // ======================
                // RELAWAN
                // ======================

                hasil += "\nRELAWAN\n";

                // Diubah agar mencari berdasarkan id_posko ATAU nama_posko yang diketik di form
                PreparedStatement psR =
                        conn.prepareStatement(
                        "SELECT nama_relawan FROM relawan WHERE posko=? OR posko=?");

                psR.setString(1, id);
                psR.setString(2, namaPosko);

                ResultSet rsR =
                        psR.executeQuery();

                while(rsR.next()){

                    hasil += "- "
                            + rsR.getString("nama_relawan")
                            + "\n";

                }

                // ======================
                // LOGISTIK
                // ======================

                hasil += "\nLOGISTIK DITERIMA\n";

                hasil += logistikPerPosko
                        + " item\n\n";

            }

            hasil += "=================================\n";
            hasil += "TOTAL LOGISTIK : "
                    + totalLogistik
                    + " item\n";

            return hasil;

        } catch(Exception e){

            return "ERROR DATABASE\n\n"
                    + e.getMessage();

        }

    }

}