package org.example.dao;

import org.example.conexion.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.LinkedHashMap;
import java.util.Map;

public class ReporteDAO {
    private final Connection conn;

    public ReporteDAO() {
        this.conn = ConexionBD.getInstancia().getConexion();
    }

    public Map<String, Integer> librosMasPrestados() {
        Map<String, Integer> reporte = new LinkedHashMap<>();

        String sql = """
            SELECT l.titulo, COUNT(p.id) AS cantidad
            FROM libros l
            JOIN prestamos p ON l.id = p.id_libro
            GROUP BY l.titulo
            ORDER BY cantidad DESC
        """;

        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                reporte.put(rs.getString("titulo"), rs.getInt("cantidad"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return reporte;
    }

    public Map<String, Integer> usuariosConMasPrestamos() {
        Map<String, Integer> reporte = new LinkedHashMap<>();

        String sql = """
            SELECT u.nombre, COUNT(p.id) AS cantidad
            FROM usuarios u
            JOIN prestamos p ON u.id = p.id_usuario
            GROUP BY u.nombre
            ORDER BY cantidad DESC
        """;

        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                reporte.put(rs.getString("nombre"), rs.getInt("cantidad"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return reporte;
    }
}