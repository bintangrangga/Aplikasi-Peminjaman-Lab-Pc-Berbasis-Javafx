package com.labpc.repository;

import com.labpc.exception.DatabaseException;
import com.labpc.model.PC;
import com.labpc.model.StatusPC;
import com.labpc.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PCRepositoryImpl implements PCRepository {


    private PC mapRow(ResultSet rs) throws SQLException {
        return new PC(
                rs.getInt("id"),
                rs.getString("kode_pc"),
                StatusPC.valueOf(rs.getString("status"))
        );
    }


    @Override
    public void save(PC pc) {
        String sql = "INSERT INTO pc (kode_pc, status) VALUES (?, ?)";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, pc.getKodePC());
            ps.setString(2, pc.getStatus().name());
            ps.executeUpdate();

            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) {
                pc.setId(keys.getInt(1));
            }
        } catch (SQLException e) {
            throw new DatabaseException("Gagal menyimpan PC: " + e.getMessage(), e);
        }
    }


    @Override
    public void update(PC pc) {
        String sql = "UPDATE pc SET kode_pc = ?, status = ? WHERE id = ?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setString(1, pc.getKodePC());
            ps.setString(2, pc.getStatus().name());
            ps.setInt(3, pc.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Gagal mengupdate PC: " + e.getMessage(), e);
        }
    }


    @Override
    public void delete(int id) {
        String sql = "DELETE FROM pc WHERE id = ?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Gagal menghapus PC: " + e.getMessage(), e);
        }
    }


    @Override
    public Optional<PC> findById(int id) {
        String sql = "SELECT * FROM pc WHERE id = ?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return Optional.of(mapRow(rs));
        } catch (SQLException e) {
            throw new DatabaseException("Gagal mencari PC by ID: " + e.getMessage(), e);
        }
        return Optional.empty();
    }


    @Override
    public Optional<PC> findByKodePC(String kodePC) {
        String sql = "SELECT * FROM pc WHERE kode_pc = ?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setString(1, kodePC);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return Optional.of(mapRow(rs));
        } catch (SQLException e) {
            throw new DatabaseException("Gagal mencari PC by kodePC: " + e.getMessage(), e);
        }
        return Optional.empty();
    }


    @Override
    public List<PC> findAll() {
        List<PC> list = new ArrayList<>();
        String sql = "SELECT * FROM pc ORDER BY kode_pc";
        try (Statement stmt = DBConnection.getConnection().createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) {
            throw new DatabaseException("Gagal mengambil semua PC: " + e.getMessage(), e);
        }
        return list;
    }

    @Override
    public List<PC> findByStatus(StatusPC status) {
        List<PC> list = new ArrayList<>();
        String sql = "SELECT * FROM pc WHERE status = ? ORDER BY kode_pc";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setString(1, status.name());
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) {
            throw new DatabaseException("Gagal mencari PC by status: " + e.getMessage(), e);
        }
        return list;
    }


    @Override
    public boolean existsByKodePC(String kodePC) {
        String sql = "SELECT COUNT(*) FROM pc WHERE kode_pc = ?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setString(1, kodePC);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1) > 0;
        } catch (SQLException e) {
            throw new DatabaseException("Gagal mengecek kodePC: " + e.getMessage(), e);
        }
        return false;
    }
}
