/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package simposko;



public class Logistik {


    private String idLogistik;
    private String namaBarang;
    private int jumlah;



    public Logistik(String idLogistik,
                    String namaBarang,
                    int jumlah) {


        this.idLogistik = idLogistik;
        this.namaBarang = namaBarang;
        this.jumlah = jumlah;

    }




    public String getIdLogistik() {
        return idLogistik;
    }


    public void setIdLogistik(String idLogistik) {
        this.idLogistik = idLogistik;
    }




    public String getNamaBarang() {
        return namaBarang;
    }


    public void setNamaBarang(String namaBarang) {
        this.namaBarang = namaBarang;
    }




    public int getJumlah() {
        return jumlah;
    }


    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
    }


}