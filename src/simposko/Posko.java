/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package simposko;



public class Posko {


    private String idPosko;
    private String namaPosko;
    private String alamat;
    private int kapasitas;



    public Posko(String idPosko, String namaPosko,
                 String alamat, int kapasitas) {


        this.idPosko = idPosko;
        this.namaPosko = namaPosko;
        this.alamat = alamat;
        this.kapasitas = kapasitas;

    }



    public String getIdPosko() {
        return idPosko;
    }


    public void setIdPosko(String idPosko) {
        this.idPosko = idPosko;
    }




    public String getNamaPosko() {
        return namaPosko;
    }


    public void setNamaPosko(String namaPosko) {
        this.namaPosko = namaPosko;
    }




    public String getAlamat() {
        return alamat;
    }


    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }




    public int getKapasitas() {
        return kapasitas;
    }


    public void setKapasitas(int kapasitas) {
        this.kapasitas = kapasitas;
    }


}