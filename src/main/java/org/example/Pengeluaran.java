package org.example;

public class Pengeluaran {
    private String nama;
    private double jumlah;

    public Pengeluaran(String nama, double jumlah) {
        this.nama = nama;
        this.jumlah = jumlah;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public double getJumlah() {
        return jumlah;
    }

    public void setJumlah(double jumlah) {
        this.jumlah = jumlah;
    }

    @Override
    public String toString() {
        return nama + " - Rp" + jumlah;
    }
}

