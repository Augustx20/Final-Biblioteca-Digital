package org.example.interfaz;

import org.example.dao.LibroDAO;
import org.example.modelo.Libro;
import org.example.sistema.Biblioteca;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class VentanaLibros extends JFrame {
    private JTextArea areaLibros;
    private LibroDAO libroDAO;

    public VentanaLibros() {
        setTitle("Gestión de Libros");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        libroDAO = new LibroDAO();

        areaLibros = new JTextArea();
        areaLibros.setEditable(false);
        JScrollPane scroll = new JScrollPane(areaLibros);
        add(scroll, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new GridLayout(1, 3));
        JButton btnAgregar = new JButton("Agregar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnActualizar = new JButton("Actualizar");

        panelBotones.add(btnAgregar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnActualizar);

        add(panelBotones, BorderLayout.SOUTH);

        btnAgregar.addActionListener(this::agregarLibro);
        btnEliminar.addActionListener(this::eliminarLibro);
        btnActualizar.addActionListener(e -> mostrarLibros());

        mostrarLibros();
    }

    private void mostrarLibros() {
        areaLibros.setText("");
        List<Libro> libros = libroDAO.obtenerTodosLosLibros();
        for (Libro l : libros) {
            areaLibros.append(l.toString() + "\n");
        }
    }

    private void agregarLibro(ActionEvent e) {
        try {
            String titulo = JOptionPane.showInputDialog("Título:");
            String autor = JOptionPane.showInputDialog("Autor:");
            Libro libro = new Libro(0, titulo, autor, true); // el ID no se usa

            libroDAO.insertarLibro(libro);
            mostrarLibros();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al agregar libro: " + ex.getMessage());
        }
    }

    private void eliminarLibro(ActionEvent e) {
        try {
            int id = Integer.parseInt(JOptionPane.showInputDialog("ID del libro a eliminar:"));
            libroDAO.eliminarLibro(id);
            mostrarLibros();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al eliminar libro: " + ex.getMessage());
        }
    }
}

