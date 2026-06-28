package com.labpc.repository;

import com.labpc.model.Peminjam;
import java.util.List;
import java.util.Optional;

public interface PeminjamRepository {

    void save(Peminjam peminjam);

    void update(Peminjam peminjam);

    void delete(int id);

    Optional<Peminjam> findById(int id);

    Optional<Peminjam> findByNim(String nim);

    List<Peminjam> findAll();

    boolean existsByNim(String nim);
}
