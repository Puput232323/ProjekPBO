/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pboclinipaw;

/**
 *
 * @author HP
 */


public class Burung extends Hewan implements InfoHewan {
    public Burung(String nama, int usia, String keluhan) {
        super(nama, usia, keluhan);
    }

    @Override
    public int biayaDasar() {
        return 15000;
    }

    @Override
    public String getInfoRingkas() {
        return "Burung: " + nama + " (" + usia + " th)";
    }
}
