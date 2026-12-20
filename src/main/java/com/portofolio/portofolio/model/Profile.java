
package com.portofolio.portofolio.model;

public class Profile {

    private String nama;
    private String nim;
    private String programStudi;
    private String foto;
    private String deskripsi;

    public Profile() {
    }

    public Profile(String nama, String nim, String programStudi,
                   String foto, String deskripsi) {
        this.nama = nama;
        this.nim = nim;
        this.programStudi = programStudi;
        this.foto = foto;
        this.deskripsi = deskripsi;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getNim() {
        return nim;
    }

    public void setNim(String nim) {
        this.nim = nim;
    }

    public String getProgramStudi() {
        return programStudi;
    }

    public void setProgramStudi(String programStudi) {
        this.programStudi = programStudi;
    }

    public String getFoto() {
        return foto;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }
}
