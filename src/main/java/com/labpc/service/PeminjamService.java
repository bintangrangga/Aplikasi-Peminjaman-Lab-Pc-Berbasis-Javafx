package com.labpc.service;

import com.labpc.exception.ValidationException;
import com.labpc.exception.DataNotFoundException;
import com.labpc.model.Peminjam;
import com.labpc.repository.PeminjamRepository;
import com.labpc.repository.PeminjamRepositoryImpl;

import java.util.List;

public class PeminjamService {

    private final PeminjamRepository peminjamRepository;

    public PeminjamService() {
        this.peminjamRepository = new PeminjamRepositoryImpl();
    }

    public PeminjamService(PeminjamRepository peminjamRepository) {
        this.peminjamRepository = peminjamRepository;
    }

    public Peminjam tambahPeminjam(String nim, String nama) {
        // nim tidak boleh kosong
        if (nim == null || nim.trim().isEmpty()) {
            throw new ValidationException("NIM tidak boleh kosong.");
        }

        // nama tidak boleh kosong
        if (nama == null || nama.trim().isEmpty()) {
            throw new ValidationException("Nama peminjam tidak boleh kosong.");
        }

        // nim harus unik
        if (peminjamRepository.existsByNim(nim.trim())) {
            throw new ValidationException("NIM '" + nim + "' sudah terdaftar.");
        }

        Peminjam p = new Peminjam(nim.trim(), nama.trim());
        peminjamRepository.save(p);
        return p;
    }

    public void updatePeminjam(int id, String nim, String nama) {
        if (nim == null || nim.trim().isEmpty()) {
            throw new ValidationException("NIM tidak boleh kosong.");
        }
        if (nama == null || nama.trim().isEmpty()) {
            throw new ValidationException("Nama tidak boleh kosong.");
        }

        Peminjam existing = peminjamRepository.findById(id)
                .orElseThrow(() -> new DataNotFoundException("Peminjam dengan ID " + id + " tidak ditemukan."));

        // cek jika NIM diubah ke NIM yang sudah dipakai orang lain
        if (!existing.getNim().equals(nim.trim()) && peminjamRepository.existsByNim(nim.trim())) {
            throw new ValidationException("NIM '" + nim + "' sudah digunakan oleh peminjam lain.");
        }

        existing.setNim(nim.trim());
        existing.setNama(nama.trim());
        peminjamRepository.update(existing);
    }

    public void hapusPeminjam(int id) {
        peminjamRepository.findById(id)
                .orElseThrow(() -> new DataNotFoundException("Peminjam dengan ID " + id + " tidak ditemukan."));
        peminjamRepository.delete(id);
    }


    public List<Peminjam> semuaPeminjam() {
        return peminjamRepository.findAll();
    }

    public Peminjam cariByNim(String nim) {
        return peminjamRepository.findByNim(nim)
                .orElseThrow(() -> new DataNotFoundException("Peminjam dengan NIM '" + nim + "' tidak ditemukan."));
    }

    public Peminjam cariById(int id) {
        return peminjamRepository.findById(id)
                .orElseThrow(() -> new DataNotFoundException("Peminjam dengan ID " + id + " tidak ditemukan."));
    }

    public PeminjamRepository getRepository() {
        return peminjamRepository;
    }
}
