package com.labpc.util;

import java.sql.*;

public class DbChecker {
    public static void main(String[] args) {
        System.out.println("=== PEMERIKSA STRUKTUR DATABASE ===");
        try (Connection conn = DBConnection.getConnection()) {
            DatabaseMetaData metaData = conn.getMetaData();
            
            String[] tables = {"pc", "peminjam", "peminjaman"};
            for (String tableName : tables) {
                System.out.println("\nTabel: " + tableName.toUpperCase());
                System.out.println("----------------------------------------");
                try (ResultSet rs = metaData.getColumns(null, null, tableName, null)) {
                    boolean found = false;
                    while (rs.next()) {
                        found = true;
                        String columnName = rs.getString("COLUMN_NAME");
                        String typeName = rs.getString("TYPE_NAME");
                        int columnSize = rs.getInt("COLUMN_SIZE");
                        String isNullable = rs.getString("IS_NULLABLE");
                        System.out.printf("- Kolom: %-15s | Tipe: %-10s | Size: %-5d | Nullable: %s\n", 
                                columnName, typeName, columnSize, isNullable);
                    }
                    if (!found) {
                        System.out.println("[PERINGATAN] Tabel tidak ditemukan di database!");
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("Gagal terhubung ke database: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
