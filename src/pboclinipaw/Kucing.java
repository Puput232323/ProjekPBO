/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pboclinipaw;

/**
 *
 * @author HP
 */


public class Kucing extends Hewan implements InfoHewan {
    public Kucing(String nama, int usia, String keluhan) {
        super(nama, usia, keluhan);
    }

    @Override
    public int biayaDasar() {
        return 20000;
    }

    @Override
    public String getInfoRingkas() {
        return "Kucing: " + nama + " (" + usia + " th)";
    }
}
