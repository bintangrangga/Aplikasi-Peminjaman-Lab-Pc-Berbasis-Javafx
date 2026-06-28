package com.labpc.repository;

import com.labpc.exception.DatabaseException;
import com.labpc.model.*;
import com.labpc.util.DBConnection;

import java.sql.*;
// import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PeminjamanRepositoryImpl implements PeminjamanRepository {


    private Peminjaman mapRow(ResultSet rs) throws SQLException {
        PC pc = new PC(
                rs.getInt("pc_id"),
                rs.getString("kode_pc"),
                StatusPC.valueOf(rs.getString("pc_status"))
        );
        Peminjam peminjam = new Peminjam(
                rs.getInt("peminjam_id"),
                rs.getString("nim"),
                rs.getString("nama")
        );
        Timestamp tsSelesai = rs.getTimestamp("waktu_selesai");

        return new Peminjaman(
                rs.getInt("id"),
                pc,
                peminjam,
                rs.getTimestamp("waktu_mulai").toLocalDateTime(),
                rs.getInt("durasi_jam"),
                rs.getString("keperluan"),
                tsSelesai != null ? tsSelesai.toLocalDateTime() : null,
                StatusPeminjaman.valueOf(rs.getString("status"))
        );
    }

    private static final String BASE_QUERY =
            "SELECT p.id, p.waktu_mulai, p.durasi_jam, p.keperluan, p.waktu_selesai, p.status, " +
            "       pc.id AS pc_id, pc.kode_pc, pc.status AS pc_status, " +
            "       pm.id AS peminjam_id, pm.nim, pm.nama " +
            "FROM peminjaman p " +
            "JOIN pc ON p.pc_id = pc.id " +
            "JOIN peminjam pm ON p.peminjam_id = pm.id ";

    @Override
    public void save(Peminjaman pem) {
        String sql = "INSERT INTO peminjaman (pc_id, peminjam_id, waktu_mulai, durasi_jam, keperluan, status) " +
                     "VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, pem.getPc().getId());
            ps.setInt(2, pem.getPeminjam().getId());
            ps.setTimestamp(3, Timestamp.valueOf(pem.getWaktuMulai()));
            ps.setInt(4, pem.getDurasiJam());
            ps.setString(5, pem.getKeperluan());
            ps.setString(6, pem.getStatus().name());
            ps.executeUpdate();

            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) pem.setId(keys.getInt(1));
        } catch (SQLException e) {
            throw new DatabaseException("Gagal menyimpan peminjaman: " + e.getMessage(), e);
        }
    }

    @Override
    public void update(Peminjaman pem) {
        String sql = "UPDATE peminjaman SET status = ?, waktu_selesai = ? WHERE id = ?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setString(1, pem.getStatus().name());
            if (pem.getWaktuSelesai() != null) {
                ps.setTimestamp(2, Timestamp.valueOf(pem.getWaktuSelesai()));
            } else {
                ps.setNull(2, Types.TIMESTAMP);
            }
            ps.setInt(3, pem.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Gagal mengupdate peminjaman: " + e.getMessage(), e);
        }
    }

    @Override
    public Optional<Peminjaman> findById(int id) {
        String sql = BASE_QUERY + "WHERE p.id = ?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return Optional.of(mapRow(rs));
        } catch (SQLException e) {
            throw new DatabaseException("Gagal mencari peminjaman by ID: " + e.getMessage(), e);
        }
        return Optional.empty();
    }

    @Override
    public List<Peminjaman> findAll() {
        List<Peminjaman> list = new ArrayList<>();
        String sql = BASE_QUERY + "ORDER BY p.waktu_mulai DESC";
        try (Statement stmt = DBConnection.getConnection().createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) {
            throw new DatabaseException("Gagal mengambil semua peminjaman: " + e.getMessage(), e);
        }
        return list;
    }

    @Override
    public List<Peminjaman> findByStatus(StatusPeminjaman status) {
        List<Peminjaman> list = new ArrayList<>();
        String sql = BASE_QUERY + "WHERE p.status = ? ORDER BY p.waktu_mulai DESC";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setString(1, status.name());
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) {
            throw new DatabaseException("Gagal mencari peminjaman by status: " + e.getMessage(), e);
        }
        return list;
    }


    @Override
    public Optional<Peminjaman> findAktifByPcId(int pcId) {
        String sql = BASE_QUERY + "WHERE p.pc_id = ? AND p.status = 'AKTIF' LIMIT 1";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, pcId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return Optional.of(mapRow(rs));
        } catch (SQLException e) {
            throw new DatabaseException("Gagal mengecek peminjaman aktif: " + e.getMessage(), e);
        }
        return Optional.empty();
    }


    @Override
    public List<Peminjaman> findByPeminjamId(int peminjamId) {
        List<Peminjaman> list = new ArrayList<>();
        String sql = BASE_QUERY + "WHERE p.peminjam_id = ? ORDER BY p.waktu_mulai DESC";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, peminjamId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) {
            throw new DatabaseException("Gagal mencari peminjaman by peminjam: " + e.getMessage(), e);
        }
        return list;
    }
}
