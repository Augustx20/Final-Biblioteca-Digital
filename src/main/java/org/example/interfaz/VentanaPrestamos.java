package org.example.interfaz;

import org.example.dao.*;


import org.example.modelo.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class VentanaPrestamos extends JFrame {

    private JTextArea areaPrestamos;
    private PrestamoDAO prestamoDAO;
    private UsuarioDAO usuarioDAO;
    private LibroDAO libroDAO;

    public VentanaPrestamos() {
        setTitle("Gestión de Préstamos");
        setSize(550, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        prestamoDAO = new PrestamoDAO();
        usuarioDAO = new UsuarioDAO();
        libroDAO = new LibroDAO();

        areaPrestamos = new JTextArea();
        areaPrestamos.setEditable(false);
        add(new JScrollPane(areaPrestamos), BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new GridLayout(1, 3));
        JButton btnNuevo = new JButton("Nuevo Préstamo");
        JButton btnDevolver = new JButton("Devolver");
        JButton btnActualizar = new JButton("Actualizar");

        panelBotones.add(btnNuevo);
        panelBotones.add(btnDevolver);
        panelBotones.add(btnActualizar);
        add(panelBotones, BorderLayout.SOUTH);

        btnNuevo.addActionListener(this::registrarPrestamo);
        btnDevolver.addActionListener(this::devolverPrestamo);
        btnActualizar.addActionListener(e -> mostrarPrestamos());

        mostrarPrestamos();
    }

    private void mostrarPrestamos() {
        areaPrestamos.setText("");
        List<Prestamo> prestamos = prestamoDAO.obtenerTodosLosPrestamos();
        for (Prestamo p : prestamos) {
            areaPrestamos.append(p.toString() + "\n");
        }
    }

    private void registrarPrestamo(ActionEvent e) {
        try {
            int id = Integer.parseInt(JOptionPane.showInputDialog("ID del préstamo:"));
            int idUsuario = Integer.parseInt(JOptionPane.showInputDialog("ID del usuario:"));
            int idLibro = Integer.parseInt(JOptionPane.showInputDialog("ID del libro:"));

            Usuario usuario = usuarioDAO.buscarUsuarioPorId(idUsuario);
            Libro libro = libroDAO.buscarLibroPorId(idLibro);

            if (usuario == null || libro == null) {
                JOptionPane.showMessageDialog(this, "Usuario o libro no encontrado.");
                return;
            }

            if (!libro.isDisponible()) {
                JOptionPane.showMessageDialog(this, "El libro no está disponible.");
                return;
            }

            Prestamo prestamo = new Prestamo(id, usuario, libro);
            prestamoDAO.registrarPrestamo(prestamo);
            libro.setDisponible(false); // opcional, solo si querés mantenerlo actualizado en objetos

            mostrarPrestamos();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private void devolverPrestamo(ActionEvent e) {
        try {
            int id = Integer.parseInt(JOptionPane.showInputDialog("ID del préstamo a devolver:"));
            prestamoDAO.marcarComoDevuelto(id);
            mostrarPrestamos();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
}