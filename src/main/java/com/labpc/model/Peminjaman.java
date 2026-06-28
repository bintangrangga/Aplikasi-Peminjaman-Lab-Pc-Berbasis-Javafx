package com.labpc.model;

import java.time.LocalDateTime;

public class Peminjaman {

    private int id;
    private PC pc;
    private Peminjam peminjam;
    private LocalDateTime waktuMulai;
    private int durasiJam;
    private String keperluan;
    private LocalDateTime waktuSelesai;
    private StatusPeminjaman status;

    public Peminjaman() {}

    public Peminjaman(int id, PC pc, Peminjam peminjam,
                      LocalDateTime waktuMulai, int durasiJam,
                      String keperluan, LocalDateTime waktuSelesai,
                      StatusPeminjaman status) {
        this.id = id;
        this.pc = pc;
        this.peminjam = peminjam;
        this.waktuMulai = waktuMulai;
        this.durasiJam = durasiJam;
        this.keperluan = keperluan;
        this.waktuSelesai = waktuSelesai;
        this.status = status;
    }


    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public PC getPc() { return pc; }
    public void setPc(PC pc) { this.pc = pc; }

    public Peminjam getPeminjam() { return peminjam; }
    public void setPeminjam(Peminjam peminjam) { this.peminjam = peminjam; }

    public LocalDateTime getWaktuMulai() { return waktuMulai; }
    public void setWaktuMulai(LocalDateTime waktuMulai) { this.waktuMulai = waktuMulai; }

    public int getDurasiJam() { return durasiJam; }
    public void setDurasiJam(int durasiJam) { this.durasiJam = durasiJam; }

    public String getKeperluan() { return keperluan; }
    public void setKeperluan(String keperluan) { this.keperluan = keperluan; }

    public LocalDateTime getWaktuSelesai() { return waktuSelesai; }
    public void setWaktuSelesai(LocalDateTime waktuSelesai) { this.waktuSelesai = waktuSelesai; }

    public StatusPeminjaman getStatus() { return status; }
    public void setStatus(StatusPeminjaman status) { this.status = status; }

    @Override
    public String toString() {
        return "Peminjaman{id=" + id
                + ", pc=" + (pc != null ? pc.getKodePC() : "null")
                + ", peminjam=" + (peminjam != null ? peminjam.getNim() : "null")
                + ", status=" + status + "}";
    }
}
