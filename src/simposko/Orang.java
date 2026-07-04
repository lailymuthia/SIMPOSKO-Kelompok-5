/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package simposko;

public class Orang {

    protected String idOrang;
    protected String nama;
    protected String alamat;


    public Orang(String idOrang, String nama, String alamat) {
        this.idOrang = idOrang;
        this.nama = nama;
        this.alamat = alamat;
    }


    public String getIdOrang() {
        return idOrang;
    }

    public void setIdOrang(String idOrang) {
        this.idOrang = idOrang;
    }


    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }


    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

}