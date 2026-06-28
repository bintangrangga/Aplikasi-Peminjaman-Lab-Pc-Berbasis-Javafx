package com.labpc.service;

import com.labpc.exception.ValidationException;
import com.labpc.exception.DataNotFoundException;
import com.labpc.model.PC;
import com.labpc.model.StatusPC;
import com.labpc.repository.PCRepository;
import com.labpc.repository.PCRepositoryImpl;

import java.util.List;

public class PCService {

    private final PCRepository pcRepository;

    public PCService() {
        this.pcRepository = new PCRepositoryImpl();
    }

    public PCService(PCRepository pcRepository) {
        this.pcRepository = pcRepository;
    }

    public PC tambahPC(String kodePC, StatusPC status) {
        // Validasi 1: kodePC tidak boleh kosong
        if (kodePC == null || kodePC.trim().isEmpty()) {
            throw new ValidationException("Kode PC tidak boleh kosong.");
        }

        // Validasi 2: kodePC harus unik
        if (pcRepository.existsByKodePC(kodePC.trim())) {
            throw new ValidationException("Kode PC '" + kodePC + "' sudah digunakan. Gunakan kode yang lain.");
        }

        if (status == null) {
            status = StatusPC.TERSEDIA;
        }

        PC pc = new PC(kodePC.trim(), status);
        pcRepository.save(pc);
        return pc;
    }


    public void updateStatusPC(int pcId, StatusPC statusBaru) {
        PC pc = pcRepository.findById(pcId)
                .orElseThrow(() -> new DataNotFoundException("PC dengan ID " + pcId + " tidak ditemukan."));
        pc.setStatus(statusBaru);
        pcRepository.update(pc);
    }


    public void hapusPC(int pcId) {
        pcRepository.findById(pcId)
                .orElseThrow(() -> new DataNotFoundException("PC dengan ID " + pcId + " tidak ditemukan."));
        pcRepository.delete(pcId);
    }

    public List<PC> semuaPC() {
        return pcRepository.findAll();
    }

    public List<PC> pcByStatus(StatusPC status) {
        return pcRepository.findByStatus(status);
    }

    public PC cariByKode(String kodePC) {
        return pcRepository.findByKodePC(kodePC)
                .orElseThrow(() -> new DataNotFoundException("PC dengan kode '" + kodePC + "' tidak ditemukan."));
    }

    public PC cariById(int id) {
        return pcRepository.findById(id)
                .orElseThrow(() -> new DataNotFoundException("PC dengan ID " + id + " tidak ditemukan."));
    }

    public PCRepository getRepository() {
        return pcRepository;
    }
}
