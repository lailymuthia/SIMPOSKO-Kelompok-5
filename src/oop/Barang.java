package oop;

public abstract class Barang {

    protected String namaBarang;
    protected int jumlah;

    public Barang(String namaBarang, int jumlah) {

        this.namaBarang = namaBarang;
        this.jumlah = jumlah;

    }

    public abstract void infoBarang();

}