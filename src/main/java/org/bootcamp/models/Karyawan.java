package org.bootcamp.models;

public class Karyawan {
    private String npk;
    private String nama;
    private Double gajiPokok;

    public Karyawan(String npk, String nama, Double gajiPokok){
        this.npk = npk;
        this.nama = nama;
        this.gajiPokok = gajiPokok;
    }

    public String getNpk() {
        return npk;
    }

    public String getNama() {
        return nama;
    }

    public Double getGajiPokok() {
        return gajiPokok;
    }

    public void setNpk(String npk) {
        this.npk = npk;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setGajiPokok(Double gajiPokok) {
        this.gajiPokok = gajiPokok;
    }
}
