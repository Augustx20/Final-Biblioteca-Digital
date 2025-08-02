package org.example.dao;



import org.example.conexion.ConexionBD;
import org.example.modelo.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    private final Connection conn;

    public UsuarioDAO() {
        this.conn = ConexionBD.getInstancia().getConexion();
    }

    public void insertarUsuario(Usuario usuario) {
        String sql = "INSERT INTO usuarios (id, nombre, email, tipo, extra) VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, usuario.getId());
            stmt.setString(2, usuario.getNombre());
            stmt.setString(3, usuario.getEmail());
            stmt.setString(4, usuario.getTipo());

            if (usuario instanceof Estudiante) {
                stmt.setString(5, ((Estudiante) usuario).getCarrera());
            } else if (usuario instanceof Profesor) {
                stmt.setString(5, ((Profesor) usuario).getDepartamento());
            }

            stmt.executeUpdate();
            System.out.println("✅ Usuario insertado correctamente.");
        } catch (SQLException e) {
            System.out.println("❌ Error al insertar usuario:");
            e.printStackTrace();
        }
    }

    public List<Usuario> obtenerTodosLosUsuarios() {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT * FROM usuarios";

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                String email = rs.getString("email");
                String tipo = rs.getString("tipo");
                String extra = rs.getString("extra");

                Usuario u;
                if ("Estudiante".equalsIgnoreCase(tipo)) {
                    u = new Estudiante(id, nombre, email, extra);
                } else if ("Profesor".equalsIgnoreCase(tipo)) {
                    u = new Profesor(id, nombre, email, extra);
                } else {
                    continue;
                }
                lista.add(u);
            }

        } catch (SQLException e) {
            System.out.println("❌ Error al obtener usuarios:");
            e.printStackTrace();
        }

        return lista;
    }

    public Usuario buscarUsuarioPorId(int id) {
        String sql = "SELECT * FROM usuarios WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                String nombre = rs.getString("nombre");
                String email = rs.getString("email");
                String tipo = rs.getString("tipo");
                String extra = rs.getString("extra");

                if ("Estudiante".equalsIgnoreCase(tipo)) {
                    return new Estudiante(id, nombre, email, extra);
                } else if ("Profesor".equalsIgnoreCase(tipo)) {
                    return new Profesor(id, nombre, email, extra);
                }
            }
        } catch (SQLException e) {
            System.out.println("❌ Error al buscar usuario:");
            e.printStackTrace();
        }
        return null;
    }

    public void eliminarUsuario(int id) {
        String sql = "DELETE FROM usuarios WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
            System.out.println("🗑 Usuario eliminado correctamente.");
        } catch (SQLException e) {
            System.out.println("❌ Error al eliminar usuario:");
            e.printStackTrace();
        }
    }
}
