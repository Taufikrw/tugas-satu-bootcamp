package org.bootcamp.models;

public class Manager extends Karyawan {
    private Double tunjangan;

    public Manager(String npk, String nama, Double gajiPokok, Double tunjangan){
        super(npk, nama, gajiPokok);
        this.tunjangan = tunjangan;
    }

    public Double getTunjangan() {
        return tunjangan;
    }

    public Double getTotalPenghasilan() {
        return super.getGajiPokok() + this.tunjangan;
    }
}
