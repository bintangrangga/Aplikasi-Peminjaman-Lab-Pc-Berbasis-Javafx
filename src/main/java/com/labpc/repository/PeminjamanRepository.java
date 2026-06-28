package com.labpc.repository;

import com.labpc.model.Peminjaman;
import com.labpc.model.StatusPeminjaman;
import java.util.List;
import java.util.Optional;

public interface PeminjamanRepository {

    void save(Peminjaman peminjaman);

    void update(Peminjaman peminjaman);

    Optional<Peminjaman> findById(int id);

    List<Peminjaman> findAll();

    List<Peminjaman> findByStatus(StatusPeminjaman status);

    Optional<Peminjaman> findAktifByPcId(int pcId);

    List<Peminjaman> findByPeminjamId(int peminjamId);
}
