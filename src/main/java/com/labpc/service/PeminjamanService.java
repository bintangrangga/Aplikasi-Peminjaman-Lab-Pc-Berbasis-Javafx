package com.labpc.service;

import com.labpc.exception.ValidationException;
import com.labpc.exception.DataNotFoundException;
import com.labpc.model.*;
import com.labpc.repository.*;

import java.time.LocalDateTime;
import java.util.List;

public class PeminjamanService {

    private final PeminjamanRepository peminjamanRepository;
    private final PCRepository pcRepository;

    public PeminjamanService() {
        this.peminjamanRepository = new PeminjamanRepositoryImpl();
        this.pcRepository = new PCRepositoryImpl();
    }

    public PeminjamanService(PeminjamanRepository peminjamanRepository, PCRepository pcRepository) {
        this.peminjamanRepository = peminjamanRepository;
        this.pcRepository = pcRepository;
    }

    // ─── Buat Peminjaman ──────────────────────────────────────────────────────

    /**
     * Membuat transaksi peminjaman baru.
     *
     * @param pc          PC yang akan dipinjam
     * @param peminjam    mahasiswa yang meminjam
     * @param waktuMulai  waktu mulai peminjaman
     * @param durasiJam   lama peminjaman dalam jam (harus > 0)
     * @param keperluan   keterangan keperluan
     */
    public Peminjaman buatPeminjaman(PC pc, Peminjam peminjam,
                                     LocalDateTime waktuMulai,
                                     int durasiJam, String keperluan) {
        // Validasi 4: durasiJam harus > 0
        if (durasiJam <= 0) {
            throw new ValidationException("Durasi jam harus lebih dari 0. Nilai yang dimasukkan: " + durasiJam);
        }

        // Validasi 5: PC harus berstatus TERSEDIA
        if (pc.getStatus() != StatusPC.TERSEDIA) {
            throw new ValidationException(
                    "PC '" + pc.getKodePC() + "' tidak dapat dipinjam karena statusnya: " + pc.getStatus() +
                    ". Hanya PC dengan status TERSEDIA yang dapat dipinjam."
            );
        }

        // validasi agar tidak double booking – tidak ada transaksi AKTIF untuk PC ini
        peminjamanRepository.findAktifByPcId(pc.getId()).ifPresent(aktif -> {
            throw new ValidationException(
                    "PC '" + pc.getKodePC() + "' sedang dalam transaksi aktif oleh peminjam: " +
                    aktif.getPeminjam().getNama() + " (NIM: " + aktif.getPeminjam().getNim() + "). " +
                    "Selesaikan peminjaman tersebut terlebih dahulu."
            );
        });

        if (waktuMulai == null) {
            waktuMulai = LocalDateTime.now();
        }

        // buat transaksi
        Peminjaman pem = new Peminjaman();
        pem.setPc(pc);
        pem.setPeminjam(peminjam);
        pem.setWaktuMulai(waktuMulai);
        pem.setDurasiJam(durasiJam);
        pem.setKeperluan(keperluan != null ? keperluan.trim() : "");
        pem.setStatus(StatusPeminjaman.AKTIF);

        peminjamanRepository.save(pem);

        // Update status PC
        pc.setStatus(StatusPC.DIPINJAM);
        pcRepository.update(pc);

        return pem;
    }


    /**
     * Menutup transaksi peminjaman (pengembalian PC).
     *
     * Pengembalian hanya boleh dilakukan untuk transaksi berstatus AKTIF.
     *
     * @param peminjamanId ID transaksi yang akan ditutup
     */
    public Peminjaman kembalikanPC(int peminjamanId) {
        Peminjaman pem = peminjamanRepository.findById(peminjamanId)
                .orElseThrow(() -> new DataNotFoundException(
                        "Transaksi peminjaman dengan ID " + peminjamanId + " tidak ditemukan."));

        // hanya bisa mengembalikan transaksi AKTIF
        if (pem.getStatus() != StatusPeminjaman.AKTIF) {
            throw new ValidationException(
                    "Transaksi ID " + peminjamanId + " sudah berstatus SELESAI. " +
                    "Pengembalian hanya dapat dilakukan pada transaksi yang masih AKTIF."
            );
        }

        // Tutup transaksi
        pem.setStatus(StatusPeminjaman.SELESAI);
        pem.setWaktuSelesai(LocalDateTime.now());
        peminjamanRepository.update(pem);

        // Update status PC kembali
        PC pc = pem.getPc();
        pc.setStatus(StatusPC.TERSEDIA);
        pcRepository.update(pc);

        return pem;
    }

    // ─── Riwayat ──────────────────────────────────────────────────────────────

    /** Semua riwayat transaksi (aktif + selesai). */
    public List<Peminjaman> semuaRiwayat() {
        return peminjamanRepository.findAll();
    }

    /** Hanya transaksi AKTIF. */
    public List<Peminjaman> transaksiAktif() {
        return peminjamanRepository.findByStatus(StatusPeminjaman.AKTIF);
    }

    /** Hanya transaksi SELESAI. */
    public List<Peminjaman> transaksiSelesai() {
        return peminjamanRepository.findByStatus(StatusPeminjaman.SELESAI);
    }

    /** Riwayat berdasarkan peminjam. */
    public List<Peminjaman> riwayatByPeminjam(int peminjamId) {
        return peminjamanRepository.findByPeminjamId(peminjamId);
    }

    public PeminjamanRepository getRepository() {
        return peminjamanRepository;
    }
}
