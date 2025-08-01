package org.example.sistema;

import org.example.modelo.Usuario;
import java.util.ArrayList;
import java.util.List;

public class GestorUsuarios {
    private List<Usuario> usuarios;

    public GestorUsuarios() {
        usuarios = new ArrayList<>();
    }

    public void agregarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    public void eliminarUsuario(int id) {
        usuarios.removeIf(u -> u.getId() == id);
    }

    public Usuario buscarUsuarioPorId(int id) {
        for (Usuario u : usuarios) {
            if (u.getId() == id) return u;
        }
        return null;
    }

    public List<Usuario> buscarPorNombre(String nombre) {
        List<Usuario> resultados = new ArrayList<>();
        for (Usuario u : usuarios) {
            if (u.getNombre().toLowerCase().contains(nombre.toLowerCase())) {
                resultados.add(u);
            }
        }
        return resultados;
    }

    public List<Usuario> getTodosLosUsuarios() {
        return usuarios;
    }
}
