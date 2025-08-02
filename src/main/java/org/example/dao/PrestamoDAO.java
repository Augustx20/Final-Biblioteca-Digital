package org.example.dao;

import org.example.conexion.ConexionBD;
import org.example.modelo.*;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PrestamoDAO {

    private final Connection conn;
    private final UsuarioDAO usuarioDAO;
    private final LibroDAO libroDAO;

    public PrestamoDAO() {
        this.conn = ConexionBD.getInstancia().getConexion();
        this.usuarioDAO = new UsuarioDAO();
        this.libroDAO = new LibroDAO();
    }

    public void registrarPrestamo(Prestamo p) {
        String sql = "INSERT INTO prestamos (id, id_usuario, id_libro, fecha_prestamo, fecha_devolucion) VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, p.getId());
            stmt.setInt(2, p.getUsuario().getId());
            stmt.setInt(3, p.getLibro().getId());
            stmt.setDate(4, Date.valueOf(p.getFechaPrestamo()));
            stmt.setDate(5, null); // al inicio, no devuelto
            stmt.executeUpdate();

            System.out.println("📚 Préstamo registrado correctamente.");
        } catch (SQLException e) {
            System.out.println("❌ Error al registrar préstamo:");
            e.printStackTrace();
        }
    }

    public void marcarComoDevuelto(int id) {
        String sql = "UPDATE prestamos SET fecha_devolucion = ? WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setDate(1, Date.valueOf(LocalDate.now()));
            stmt.setInt(2, id);
            stmt.executeUpdate();
            System.out.println("🔁 Préstamo marcado como devuelto.");
        } catch (SQLException e) {
            System.out.println("❌ Error al marcar como devuelto:");
            e.printStackTrace();
        }
    }

    public List<Prestamo> obtenerTodosLosPrestamos() {
        List<Prestamo> prestamos = new ArrayList<>();
        String sql = "SELECT * FROM prestamos";

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                int id = rs.getInt("id");
                int idUsuario = rs.getInt("id_usuario");
                int idLibro = rs.getInt("id_libro");
                LocalDate fechaPrestamo = rs.getDate("fecha_prestamo").toLocalDate();
                Date devDate = rs.getDate("fecha_devolucion");
                LocalDate fechaDevolucion = devDate != null ? devDate.toLocalDate() : null;

                Usuario u = usuarioDAO.buscarUsuarioPorId(idUsuario);
                Libro l = libroDAO.buscarLibroPorId(idLibro);

                Prestamo p = new Prestamo(id, u, l);
                if (fechaDevolucion != null) {
                    p.devolver(); // también podrías modificar el constructor si preferís
                }

                prestamos.add(p);
            }

        } catch (SQLException e) {
            System.out.println("❌ Error al obtener préstamos:");
            e.printStackTrace();
        }

        return prestamos;
    }

    public Prestamo buscarPrestamoPorId(int id) {
        String sql = "SELECT * FROM prestamos WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                int idUsuario = rs.getInt("id_usuario");
                int idLibro = rs.getInt("id_libro");
                LocalDate fechaPrestamo = rs.getDate("fecha_prestamo").toLocalDate();
                Date devDate = rs.getDate("fecha_devolucion");
                LocalDate fechaDevolucion = devDate != null ? devDate.toLocalDate() : null;

                Usuario u = usuarioDAO.buscarUsuarioPorId(idUsuario);
                Libro l = libroDAO.buscarLibroPorId(idLibro);

                Prestamo p = new Prestamo(id, u, l);
                if (fechaDevolucion != null) {
                    p.devolver();
                }
                return p;
            }

        } catch (SQLException e) {
            System.out.println("❌ Error al buscar préstamo:");
            e.printStackTrace();
        }
        return null;
    }
}

