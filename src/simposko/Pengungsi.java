/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package simposko;


public class Pengungsi extends Orang {


    private int umur;
    private String jenisKelamin;
    private String idPosko;



    public Pengungsi(String idOrang, String nama, String alamat,
                     int umur, String jenisKelamin, String idPosko) {

        super(idOrang, nama, alamat);

        this.umur = umur;
        this.jenisKelamin = jenisKelamin;
        this.idPosko = idPosko;

    }



    public int getUmur() {
        return umur;
    }


    public void setUmur(int umur) {
        this.umur = umur;
    }



    public String getJenisKelamin() {
        return jenisKelamin;
    }


    public void setJenisKelamin(String jenisKelamin) {
        this.jenisKelamin = jenisKelamin;
    }



    public String getIdPosko() {
        return idPosko;
    }


    public void setIdPosko(String idPosko) {
        this.idPosko = idPosko;
    }


}