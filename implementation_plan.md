# LabPC Desktop - Implementation Plan

## Stack
- Java 21, JavaFX 21, Maven
- MySQL (labpc_db) via JDBC
- 6 layer packages: model, repository, service, exception, ui, util

## Package Structure
com.labpc
├── model         -> PC, Peminjam, Peminjaman (POJO + enum)
├── repository    -> PCRepository, PeminjamRepository, PeminjamanRepository
├── service       -> PCService, PeminjamService, PeminjamanService
├── exception     -> AppException (custom exceptions)
├── ui            -> MainApp, controllers per view
└── util          -> DBConnection

## Validations (6+)
1. kodePC unik dan tidak kosong
2. nim tidak kosong
3. durasiJam > 0
4. PC harus TERSEDIA untuk dipinjam
5. Tidak boleh double booking (PC masih aktif)
6. Pengembalian hanya untuk transaksi AKTIF
