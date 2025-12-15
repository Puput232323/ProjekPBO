/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pboclinipaw;

/**
 *
 * @author HP
 */


public class Kelinci extends Hewan implements InfoHewan {
    public Kelinci(String nama, int usia, String keluhan) {
        super(nama, usia, keluhan);
    }

    @Override
    public int biayaDasar() {
        return 18000;
    }

    @Override
    public String getInfoRingkas() {
        return "Kelinci: " + nama + " (" + usia + " th)";
    }
}

