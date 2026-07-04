package model;

public class Relawan {

    private String idRelawan;
    private String namaRelawan;
    private String noHp;
    private String tugas;
    private String posko;

    public Relawan() {
    }

    public Relawan(String idRelawan, String namaRelawan,
            String noHp, String tugas, String posko) {

        this.idRelawan = idRelawan;
        this.namaRelawan = namaRelawan;
        this.noHp = noHp;
        this.tugas = tugas;
        this.posko = posko;
    }

    public String getIdRelawan() {
        return idRelawan;
    }

    public void setIdRelawan(String idRelawan) {
        this.idRelawan = idRelawan;
    }

    public String getNamaRelawan() {
        return namaRelawan;
    }

    public void setNamaRelawan(String namaRelawan) {
        this.namaRelawan = namaRelawan;
    }

    public String getNoHp() {
        return noHp;
    }

    public void setNoHp(String noHp) {
        this.noHp = noHp;
    }

    public String getTugas() {
        return tugas;
    }

    public void setTugas(String tugas) {
        this.tugas = tugas;
    }

    public String getPosko() {
        return posko;
    }

    public void setPosko(String posko) {
        this.posko = posko;
    }

}