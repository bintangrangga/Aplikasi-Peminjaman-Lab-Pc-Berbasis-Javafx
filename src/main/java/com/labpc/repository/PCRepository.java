package com.labpc.repository;

import com.labpc.model.PC;
import com.labpc.model.StatusPC;
import java.util.List;
import java.util.Optional;

public interface PCRepository {

    /**
     * Menyimpan PC baru ke database.
     * @param pc objek PC yang akan disimpan (id akan di-set otomatis)
     */
    void save(PC pc);

    /**
     * Mengupdate data PC yang ada.
     * @param pc objek PC yang akan diupdate
     */
    void update(PC pc);

    /**
     * Menghapus PC berdasarkan ID.
     * @param id ID PC
     */
    void delete(int id);

    /**
     * Mencari PC berdasarkan ID.
     * @param id ID PC
     * @return Optional berisi PC, atau empty jika tidak ditemukan
     */
    Optional<PC> findById(int id);

    /**
     * Mencari PC berdasarkan kodePC.
     * @param kodePC kode unik PC
     * @return Optional berisi PC, atau empty jika tidak ditemukan
     */
    Optional<PC> findByKodePC(String kodePC);

    /**
     * Mengambil semua data PC.
     * @return list semua PC
     */
    List<PC> findAll();

    /**
     * Mengambil semua PC berdasarkan status.
     * @param status status PC yang dicari
     * @return list PC dengan status yang diminta
     */
    List<PC> findByStatus(StatusPC status);

    /**
     * Mengecek apakah kodePC sudah digunakan.
     * @param kodePC kode yang akan dicek
     * @return true jika sudah ada
     */
    boolean existsByKodePC(String kodePC);
}
