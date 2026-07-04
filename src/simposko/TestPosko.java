package simposko;

import controller.PoskoController;

public class TestPosko {

    public static void main(String[] args) {

        PoskoController pc =
        new PoskoController();

        pc.hapus("P002");

        pc.tampilData();

    }

}