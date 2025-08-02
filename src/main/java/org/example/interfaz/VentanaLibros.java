package org.example.interfaz;

import org.example.modelo.Libro;
import org.example.sistema.Biblioteca;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class VentanaLibros extends JFrame {
    private JTextArea areaLibros;
    private Biblioteca biblioteca;

    public VentanaLibros() {
        setTitle("Gestión de Libros");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        biblioteca = Biblioteca.getInstancia();

        // Área de texto para mostrar libros
        areaLibros = new JTextArea();
        areaLibros.setEditable(false);
        JScrollPane scroll = new JScrollPane(areaLibros);
        add(scroll, BorderLayout.CENTER);

        // Botones
        JPanel panelBotones = new JPanel(new GridLayout(1, 3));
        JButton btnAgregar = new JButton("Agregar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnActualizar = new JButton("Actualizar");

        panelBotones.add(btnAgregar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnActualizar);

        add(panelBotones, BorderLayout.SOUTH);

        // Eventos
        btnAgregar.addActionListener(this::agregarLibro);
        btnEliminar.addActionListener(this::eliminarLibro);
        btnActualizar.addActionListener(e -> mostrarLibros());

        // Mostrar al inicio
        mostrarLibros();
    }

    private void mostrarLibros() {
        areaLibros.setText("");
        for (Libro l : biblioteca.getTodosLosLibros()) {
            areaLibros.append(l.toString() + "\n");
        }
    }

    private void agregarLibro(ActionEvent e) {
        String idStr = JOptionPane.showInputDialog("ID del libro:");
        String titulo = JOptionPane.showInputDialog("Título:");
        String autor = JOptionPane.showInputDialog("Autor:");

        try {
            int id = Integer.parseInt(idStr);
            Libro libro = new Libro(id, titulo, autor, true);
            biblioteca.agregarLibro(libro);
            mostrarLibros();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ID inválido");
        }
    }

    private void eliminarLibro(ActionEvent e) {
        String idStr = JOptionPane.showInputDialog("ID del libro a eliminar:");
        try {
            int id = Integer.parseInt(idStr);
            biblioteca.eliminarLibro(id);
            mostrarLibros();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ID inválido");
        }
    }
}

