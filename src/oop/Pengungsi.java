package oop;

public class Pengungsi extends Orang
implements IData {

    public Pengungsi(String id, String nama) {

        super(id, nama);

    }

    @Override
    public void tampilInfo() {

        System.out.println("Nama Pengungsi : " + nama);

    }

    @Override
    public void simpan() {

        System.out.println("Data Pengungsi disimpan");

    }

    @Override
    public void ubah() {

        System.out.println("Data Pengungsi diubah");

    }

    @Override
    public void hapus() {

        System.out.println("Data Pengungsi dihapus");

    }

}