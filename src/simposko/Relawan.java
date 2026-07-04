/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package simposko;


public class Relawan extends Orang {


    private String tugas;
    private String idPosko;



    public Relawan(String idOrang, String nama, String alamat,
                   String tugas, String idPosko) {


        super(idOrang, nama, alamat);


        this.tugas = tugas;
        this.idPosko = idPosko;

    }




    public String getTugas() {
        return tugas;
    }


    public void setTugas(String tugas) {
        this.tugas = tugas;
    }



    public String getIdPosko() {
        return idPosko;
    }


    public void setIdPosko(String idPosko) {
        this.idPosko = idPosko;
    }


}