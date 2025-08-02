package org.example.dao;

import org.example.conexion.ConexionBD;
import org.example.modelo.Libro;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LibroDAO {

    private final Connection conn;

    public LibroDAO() {
        this.conn = ConexionBD.getInstancia().getConexion();
    }

    public void insertarLibro(Libro libro) {
        String sql = "INSERT INTO libros (id, titulo, autor, disponible) VALUES (?, ?, ?, ?)";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, libro.getId());
            stmt.setString(2, libro.getTitulo());
            stmt.setString(3, libro.getAutor());
            stmt.setBoolean(4, libro.isDisponible());
            stmt.executeUpdate();
            System.out.println("Libro insertado correctamente.");
        } catch (SQLException e) {
            System.out.println("Error al insertar libro:");
            e.printStackTrace();
        }
    }

    public List<Libro> obtenerTodosLosLibros() {
        List<Libro> libros = new ArrayList<>();
        String sql = "SELECT * FROM libros";

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String titulo = rs.getString("titulo");
                String autor = rs.getString("autor");
                boolean disponible = rs.getBoolean("disponible");

                libros.add(new Libro(id, titulo, autor, disponible));
            }

        } catch (SQLException e) {
            System.out.println("rror al obtener libros:");
            e.printStackTrace();
        }

        return libros;
    }

    public Libro buscarLibroPorId(int id) {
        String sql = "SELECT * FROM libros WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Libro(
                        rs.getInt("id"),
                        rs.getString("titulo"),
                        rs.getString("autor"),
                        rs.getBoolean("disponible")
                );
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar libro:");
            e.printStackTrace();
        }
        return null;
    }

    public void eliminarLibro(int id) {
        String sql = "DELETE FROM libros WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
            System.out.println("Libro eliminado correctamente.");
        } catch (SQLException e) {
            System.out.println("Error al eliminar libro:");
            e.printStackTrace();
        }
    }
}
