package com.labpc.repository;

import com.labpc.exception.DatabaseException;
import com.labpc.model.Peminjam;
import com.labpc.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PeminjamRepositoryImpl implements PeminjamRepository {

    private Peminjam mapRow(ResultSet rs) throws SQLException {
        return new Peminjam(
                rs.getInt("id"),
                rs.getString("nim"),
                rs.getString("nama")
        );
    }

    @Override
    public void save(Peminjam peminjam) {
        String sql = "INSERT INTO peminjam (nim, nama) VALUES (?, ?)";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, peminjam.getNim());
            ps.setString(2, peminjam.getNama());
            ps.executeUpdate();

            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) peminjam.setId(keys.getInt(1));
        } catch (SQLException e) {
            throw new DatabaseException("Gagal menyimpan Peminjam: " + e.getMessage(), e);
        }
    }

    @Override
    public void update(Peminjam peminjam) {
        String sql = "UPDATE peminjam SET nim = ?, nama = ? WHERE id = ?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setString(1, peminjam.getNim());
            ps.setString(2, peminjam.getNama());
            ps.setInt(3, peminjam.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Gagal mengupdate Peminjam: " + e.getMessage(), e);
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM peminjam WHERE id = ?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Gagal menghapus Peminjam: " + e.getMessage(), e);
        }
    }

    @Override
    public Optional<Peminjam> findById(int id) {
        String sql = "SELECT * FROM peminjam WHERE id = ?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return Optional.of(mapRow(rs));
        } catch (SQLException e) {
            throw new DatabaseException("Gagal mencari Peminjam by ID: " + e.getMessage(), e);
        }
        return Optional.empty();
    }

    @Override
    public Optional<Peminjam> findByNim(String nim) {
        String sql = "SELECT * FROM peminjam WHERE nim = ?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setString(1, nim);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return Optional.of(mapRow(rs));
        } catch (SQLException e) {
            throw new DatabaseException("Gagal mencari Peminjam by NIM: " + e.getMessage(), e);
        }
        return Optional.empty();
    }

    @Override
    public List<Peminjam> findAll() {
        List<Peminjam> list = new ArrayList<>();
        String sql = "SELECT * FROM peminjam ORDER BY nama";
        try (Statement stmt = DBConnection.getConnection().createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) {
            throw new DatabaseException("Gagal mengambil semua Peminjam: " + e.getMessage(), e);
        }
        return list;
    }

    @Override
    public boolean existsByNim(String nim) {
        String sql = "SELECT COUNT(*) FROM peminjam WHERE nim = ?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setString(1, nim);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1) > 0;
        } catch (SQLException e) {
            throw new DatabaseException("Gagal mengecek NIM: " + e.getMessage(), e);
        }
        return false;
    }
}
