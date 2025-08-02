package org.example;

import org.example.conexion.ConexionBD;
import org.example.dao.LibroDAO;
import org.example.dao.PrestamoDAO;
import org.example.dao.UsuarioDAO;
import org.example.modelo.*;
import org.example.sistema.GestorUsuarios;

import java.sql.Connection;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        UsuarioDAO udao = new UsuarioDAO();
        LibroDAO ldao = new LibroDAO();
        PrestamoDAO pdao = new PrestamoDAO();

        Usuario u = udao.buscarUsuarioPorId(2);
        Libro l = ldao.buscarLibroPorId(102);

        Prestamo p = new Prestamo(1, u, l);
        pdao.registrarPrestamo(p);

        List<Prestamo> todos = pdao.obtenerTodosLosPrestamos();
        for (Prestamo prestamo : todos) {
            System.out.println(prestamo);
        }

        // Devolver
        pdao.marcarComoDevuelto(1);
    }
}