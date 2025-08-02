package org.example.interfaz;

import org.example.sistema.Biblioteca;
import org.example.sistema.GestorPrestamos;
import org.example.sistema.GestorUsuarios;

import org.example.modelo.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class VentanaPrestamos extends JFrame {
    private JTextArea areaPrestamos;
    private GestorPrestamos gestor;
    private GestorUsuarios usuarios;
    private Biblioteca biblioteca;

    public VentanaPrestamos() {
        setTitle("Gestión de Préstamos");
        setSize(550, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        gestor = GestorPrestamos.getInstancia();
        usuarios = GestorUsuarios.getInstancia();
        biblioteca = Biblioteca.getInstancia();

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
        for (Prestamo p : gestor.getTodosLosPrestamos()) {
            areaPrestamos.append(p.toString() + "\n");
        }
    }

    private void registrarPrestamo(ActionEvent e) {
        String idStr = JOptionPane.showInputDialog("ID del nuevo préstamo:");
        String idUsuarioStr = JOptionPane.showInputDialog("ID del usuario:");
        String idLibroStr = JOptionPane.showInputDialog("ID del libro:");

        try {
            int id = Integer.parseInt(idStr);
            int idUsuario = Integer.parseInt(idUsuarioStr);
            int idLibro = Integer.parseInt(idLibroStr);

            Usuario u = usuarios.buscarUsuarioPorId(idUsuario);
            Libro l = biblioteca.buscarLibroPorId(idLibro);

            if (u == null || l == null || !l.isDisponible()) {
                JOptionPane.showMessageDialog(this, "Datos inválidos o libro no disponible");
                return;
            }

            Prestamo p = new Prestamo(id, u, l);
            gestor.registrarPrestamo(p);
            mostrarPrestamos();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Datos inválidos");
        }
    }

    private void devolverPrestamo(ActionEvent e) {
        String idStr = JOptionPane.showInputDialog("ID del préstamo a devolver:");
        try {
            int id = Integer.parseInt(idStr);
            gestor.devolverPrestamo(id);
            mostrarPrestamos();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ID inválido");
        }
    }
}
