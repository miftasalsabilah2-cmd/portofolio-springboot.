
package com.portofolio.portofolio.model;

public class Skill {

    private String nama;
    private String tingkat;
    private String kategori;

    public Skill() {
    }

    public Skill(String nama, String tingkat, String kategori) {
        this.nama = nama;
        this.tingkat = tingkat;
        this.kategori = kategori;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getTingkat() {
        return tingkat;
    }

    public void setTingkat(String tingkat) {
        this.tingkat = tingkat;
    }

    public String getKategori() {
        return kategori;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }
}
