package org.example.sistema;

import org.example.modelo.Usuario;
import java.util.ArrayList;
import java.util.List;

public class GestorUsuarios {
    private static GestorUsuarios instancia;
    private List<Usuario> usuarios;

    private GestorUsuarios() {
        usuarios = new ArrayList<>();
    }

    public static GestorUsuarios getInstancia() {
        if (instancia == null) {
            instancia = new GestorUsuarios();
        }
        return instancia;
    }

    public void agregarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    public void eliminarUsuario(int id) {
        usuarios.removeIf(u -> u.getId() == id);
    }

    public List<Usuario> getTodosLosUsuarios() {
        return usuarios;
    }
    public Usuario buscarUsuarioPorId(int id) {
        for (Usuario u : usuarios) {
            if (u.getId() == id) return u;
        }
        return null;
    }

}