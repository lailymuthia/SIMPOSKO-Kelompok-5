package oop;

public class Posko extends Tempat
implements IData, ITampil {

    public Posko(String idPosko, String namaPosko) {

        super(idPosko, namaPosko);

    }

    @Override
    public void infoPosko() {

        System.out.println("Posko : " + namaPosko);

    }

    @Override
    public void simpan() {

        System.out.println("Data Posko disimpan");

    }

    @Override
    public void ubah() {

        System.out.println("Data Posko diubah");

    }

    @Override
    public void hapus() {

        System.out.println("Data Posko dihapus");

    }

    @Override
    public void tampilData() {

        System.out.println("Menampilkan Data Posko");

    }

}