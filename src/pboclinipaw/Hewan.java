/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pboclinipaw;

/**
 *
 * @author HP
 */


public abstract class Hewan {
    protected String nama;
    protected int usia; // tahun
    protected String keluhan;
    protected static final int BIAYA_KONSULTASI = 10000;

    public Hewan(String nama, int usia, String keluhan) {
        this.nama = nama;
        this.usia = usia;
        this.keluhan = keluhan;
    }

    // setiap subclass memberi biaya dasar sendiri
    public abstract int biayaDasar();

    // tambahan biaya menurut tingkat: Ringan (0), Sedang (+10000), Parah (+30000)
    public int biayaTambahan(String tingkat) {
        if (tingkat == null) return 0;
        switch (tingkat.toLowerCase()) {
            case "sedang": return 10000;
            case "parah": return 30000;
            default: return 0;
        }
    }

    public int hitungTotal(String tingkat) {
        return BIAYA_KONSULTASI + biayaDasar() + biayaTambahan(tingkat);
    }

    // getter
    public String getNama() { return nama; }
    public int getUsia() { return usia; }
    public String getKeluhan() { return keluhan; }
}
