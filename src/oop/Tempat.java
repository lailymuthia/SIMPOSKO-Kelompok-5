package oop;

public abstract class Tempat {

    protected String idPosko;
    protected String namaPosko;

    public Tempat(String idPosko, String namaPosko) {

        this.idPosko = idPosko;
        this.namaPosko = namaPosko;

    }

    public abstract void infoPosko();

}