package com.peminjaman.aplikasipeminjamanpc;

public class PC {

    private int id;
    private String namaPC;
    private String spesifikasi;
    private String status;
    private String lokasi;

    public PC(int id, String namaPC, String spesifikasi, String status, String lokasi) {
        this.id = id;
        this.namaPC = namaPC;
        this.spesifikasi = spesifikasi;
        this.status = status;
        this.lokasi = lokasi;
    }

    public int getId() {
        return id;
    }

    public String getNamaPC() {
        return namaPC;
    }

    public String getSpesifikasi() {
        return spesifikasi;
    }

    public String getStatus() {
        return status;
    }

    public String getLokasi() {
        return lokasi;
    }
}