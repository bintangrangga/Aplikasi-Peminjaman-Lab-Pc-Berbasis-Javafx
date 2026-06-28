package com.labpc.model;

public class Peminjam {

    private int id;
    private String nim;
    private String nama;

    public Peminjam() {}

    public Peminjam(int id, String nim, String nama) {
        this.id = id;
        this.nim = nim;
        this.nama = nama;
    }

    public Peminjam(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
    }

    // ─── Getters & Setters ────────────────────────────────────────────────────

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNim() { return nim; }
    public void setNim(String nim) { this.nim = nim; }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    @Override
    public String toString() {
        return nim + " - " + nama;
    }
}
