/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pboclinipaw;

/**
 *
 * @author HP
 */


public class RekamPasien {
    private String id;
    private String namaHewan;
    private String jenis;
    private int usia;
    private String tingkat;
    private String keluhan;
    private String namaPemilik;
    private String noHp;
    private int totalBiaya;

    public RekamPasien(String id, String namaHewan, String jenis, int usia, String tingkat,
                       String keluhan, String namaPemilik, String noHp, int totalBiaya) {
        this.id = id;
        this.namaHewan = namaHewan;
        this.jenis = jenis;
        this.usia = usia;
        this.tingkat = tingkat;
        this.keluhan = keluhan;
        this.namaPemilik = namaPemilik;
        this.noHp = noHp;
        this.totalBiaya = totalBiaya;
    }

    // getters
    public String getId() { return id; }
    public String getNamaHewan() { return namaHewan; }
    public String getJenis() { return jenis; }
    public int getUsia() { return usia; }
    public String getTingkat() { return tingkat; }
    public String getKeluhan() { return keluhan; }
    public String getNamaPemilik() { return namaPemilik; }
    public String getNoHp() { return noHp; }
    public int getTotalBiaya() { return totalBiaya; }
}
