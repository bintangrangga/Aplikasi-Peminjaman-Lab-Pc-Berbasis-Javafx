package com.labpc;

import com.labpc.exception.ValidationException;
import com.labpc.exception.DataNotFoundException;
import com.labpc.model.*;
import com.labpc.service.*;
import com.labpc.util.DBConnection;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final PCService pcService = new PCService();
    private static final PeminjamService peminjamService = new PeminjamService();
    private static final PeminjamanService peminjamanService = new PeminjamanService();
    private static final Scanner scanner = new Scanner(System.in);
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public static void main(String[] args) {
        System.out.println("=================================================");
        System.out.println("   SISTEM MANAJEMEN PEMINJAMAN PC LAB (BACKEND)  ");
        System.out.println("=================================================");

        boolean running = true;
        while (running) {
            System.out.println("\nMENU UTAMA:");
            System.out.println("1. Tampilkan Semua PC");
            System.out.println("2. Tambah PC Baru");
            System.out.println("3. Tampilkan Semua Peminjam");
            System.out.println("4. Tambah Peminjam Baru");
            System.out.println("5. Pinjam PC (Buat Transaksi)");
            System.out.println("6. Kembalikan PC (Tutup Transaksi)");
            System.out.println("7. Lihat Riwayat Peminjaman");
            System.out.println("8. Keluar");
            System.out.print("Pilih menu (1-8): ");

            String pilihan = scanner.nextLine().trim();
            System.out.println();

            try {
                switch (pilihan) {
                    case "1":
                        tampilkanSemuaPC();
                        break;
                    case "2":
                        tambahPCBaru();
                        break;
                    case "3":
                        tampilkanSemuaPeminjam();
                        break;
                    case "4":
                        tambahPeminjamBaru();
                        break;
                    case "5":
                        buatPeminjamanPC();
                        break;
                    case "6":
                        kembalikanPC();
                        break;
                    case "7":
                        tampilkanRiwayat();
                        break;
                    case "8":
                        running = false;
                        System.out.println("Terima kasih telah menggunakan sistem ini.");
                        break;
                    default:
                        System.out.println("[PERINGATAN] Pilihan tidak valid. Silakan pilih 1-8.");
                }
            } catch (ValidationException e) {
                System.out.println("[VALIDASI ERROR] " + e.getMessage());
            } catch (DataNotFoundException e) {
                System.out.println("[DATA TIDAK DITEMUKAN] " + e.getMessage());
            } catch (Exception e) {
                System.out.println("[ERROR SISTEM] Terjadi kesalahan: " + e.getMessage());
                e.printStackTrace();
            }
        }

        // Tutup koneksi database saat keluar
        DBConnection.closeConnection();
    }

    private static void tampilkanSemuaPC() {
        System.out.println("=== DAFTAR PC ===");
        List<PC> listPC = pcService.semuaPC();
        if (listPC.isEmpty()) {
            System.out.println("Belum ada PC yang terdaftar.");
        } else {
            System.out.printf("%-5s | %-15s | %-15s\n", "ID", "KODE PC", "STATUS");
            System.out.println("----------------------------------------");
            for (PC pc : listPC) {
                System.out.printf("%-5d | %-15s | %-15s\n", pc.getId(), pc.getKodePC(), pc.getStatus());
            }
        }
    }

    private static void tambahPCBaru() {
        System.out.println("=== TAMBAH PC BARU ===");
        System.out.print("Masukkan Kode PC (unik): ");
        String kodePC = scanner.nextLine().trim();

        System.out.println("Pilih Status Awal:");
        System.out.println("1. TERSEDIA");
        System.out.println("2. DIPINJAM");
        System.out.println("3. MAINTENANCE");
        System.out.print("Pilih status (1-3, default 1): ");
        String pilStatus = scanner.nextLine().trim();

        StatusPC status = StatusPC.TERSEDIA;
        if (pilStatus.equals("2")) {
            status = StatusPC.DIPINJAM;
        } else if (pilStatus.equals("3")) {
            status = StatusPC.MAINTENANCE;
        }

        PC pcBaru = pcService.tambahPC(kodePC, status);
        System.out.println("[SUKSES] PC baru berhasil didaftarkan: ID=" + pcBaru.getId() + ", Kode=" + pcBaru.getKodePC() + ", Status=" + pcBaru.getStatus());
    }

    private static void tampilkanSemuaPeminjam() {
        System.out.println("=== DAFTAR PEMINJAM ===");
        List<Peminjam> list = peminjamService.semuaPeminjam();
        if (list.isEmpty()) {
            System.out.println("Belum ada peminjam yang terdaftar.");
        } else {
            System.out.printf("%-5s | %-15s | %-30s\n", "ID", "NIM", "NAMA");
            System.out.println("---------------------------------------------------------");
            for (Peminjam p : list) {
                System.out.printf("%-5d | %-15s | %-30s\n", p.getId(), p.getNim(), p.getNama());
            }
        }
    }

    private static void tambahPeminjamBaru() {
        System.out.println("=== TAMBAH PEMINJAM BARU ===");
        System.out.print("Masukkan NIM: ");
        String nim = scanner.nextLine().trim();
        System.out.print("Masukkan Nama: ");
        String nama = scanner.nextLine().trim();

        Peminjam p = peminjamService.tambahPeminjam(nim, nama);
        System.out.println("[SUKSES] Peminjam berhasil didaftarkan: ID=" + p.getId() + ", NIM=" + p.getNim() + ", Nama=" + p.getNama());
    }

    private static void buatPeminjamanPC() {
        System.out.println("=== BUAT TRANSAKSI PEMINJAMAN ===");
        System.out.print("Masukkan Kode PC yang ingin dipinjam: ");
        String kodePC = scanner.nextLine().trim();
        PC pc = pcService.cariByKode(kodePC); // melempar DataNotFoundException jika tidak ada

        System.out.print("Masukkan NIM Peminjam: ");
        String nim = scanner.nextLine().trim();
        Peminjam peminjam = peminjamService.cariByNim(nim); // melempar DataNotFoundException jika tidak ada

        System.out.print("Masukkan Durasi Peminjaman (Jam): ");
        String durasiStr = scanner.nextLine().trim();
        int durasiJam = 0;
        try {
            durasiJam = Integer.parseInt(durasiStr);
        } catch (NumberFormatException e) {
            throw new ValidationException("Durasi jam harus berupa angka bulat.");
        }

        System.out.print("Masukkan Keperluan: ");
        String keperluan = scanner.nextLine().trim();

        Peminjaman trans = peminjamanService.buatPeminjaman(pc, peminjam, LocalDateTime.now(), durasiJam, keperluan);
        System.out.println("[SUKSES] Peminjaman berhasil dibuat!");
        System.out.println("ID Transaksi : " + trans.getId());
        System.out.println("PC           : " + trans.getPc().getKodePC());
        System.out.println("Peminjam     : " + trans.getPeminjam().getNama() + " (" + trans.getPeminjam().getNim() + ")");
        System.out.println("Waktu Mulai  : " + trans.getWaktuMulai().format(formatter));
        System.out.println("Durasi       : " + trans.getDurasiJam() + " Jam");
    }

    private static void kembalikanPC() {
        System.out.println("=== PENGEMBALIAN PC ===");
        // Tampilkan transaksi aktif terlebih dahulu
        List<Peminjaman> aktif = peminjamanService.transaksiAktif();
        if (aktif.isEmpty()) {
            System.out.println("Tidak ada transaksi peminjaman aktif yang perlu dikembalikan.");
            return;
        }

        System.out.println("Daftar Transaksi Aktif:");
        System.out.printf("%-5s | %-12s | %-12s | %-20s | %-20s\n", "ID", "KODE PC", "NIM", "PEMINJAM", "WAKTU MULAI");
        System.out.println("-----------------------------------------------------------------------------------------");
        for (Peminjaman p : aktif) {
            System.out.printf("%-5d | %-12s | %-12s | %-20s | %-20s\n",
                    p.getId(), p.getPc().getKodePC(), p.getPeminjam().getNim(), p.getPeminjam().getNama(), p.getWaktuMulai().format(formatter));
        }

        System.out.print("\nMasukkan ID Transaksi yang ingin dikembalikan: ");
        String idStr = scanner.nextLine().trim();
        int idTrans = 0;
        try {
            idTrans = Integer.parseInt(idStr);
        } catch (NumberFormatException e) {
            throw new ValidationException("ID Transaksi harus berupa angka.");
        }

        Peminjaman trans = peminjamanService.kembalikanPC(idTrans);
        System.out.println("[SUKSES] PC berhasil dikembalikan!");
        System.out.println("Transaksi ID: " + trans.getId() + " ditutup. Status PC '" + trans.getPc().getKodePC() + "' kembali TERSEDIA.");
    }

    private static void tampilkanRiwayat() {
        System.out.println("=== RIWAYAT TRANSAKSI PEMINJAMAN ===");
        List<Peminjaman> riwayat = peminjamanService.semuaRiwayat();
        if (riwayat.isEmpty()) {
            System.out.println("Belum ada riwayat transaksi.");
            return;
        }

        System.out.printf("%-5s | %-10s | %-12s | %-15s | %-20s | %-5s | %-10s\n",
                "ID", "KODE PC", "NIM", "PEMINJAM", "WAKTU MULAI", "JAM", "STATUS");
        System.out.println("-----------------------------------------------------------------------------------------");
        for (Peminjaman p : riwayat) {
            System.out.printf("%-5d | %-10s | %-12s | %-15s | %-20s | %-5d | %-10s\n",
                    p.getId(),
                    p.getPc().getKodePC(),
                    p.getPeminjam().getNim(),
                    p.getPeminjam().getNama(),
                    p.getWaktuMulai().format(formatter),
                    p.getDurasiJam(),
                    p.getStatus()
            );
        }
    }
}
