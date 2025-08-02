package org.example.interfaz;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class MenuPrincipal extends JFrame {

    public MenuPrincipal() {
        setTitle("Biblioteca Digital");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Panel y botones
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 1, 10, 10));

        JButton btnLibros = new JButton("Gestión de Libros");
        JButton btnUsuarios = new JButton("Gestión de Usuarios");
        JButton btnPrestamos = new JButton("Préstamos y Devoluciones");
        JButton btnReportes = new JButton("Reportes");
        JButton btnSalir = new JButton("Salir");

        // Acciones
        btnLibros.addActionListener((ActionEvent e) -> new VentanaLibros().setVisible(true));
        btnUsuarios.addActionListener((ActionEvent e) -> new VentanaUsuarios().setVisible(true));
        btnPrestamos.addActionListener((ActionEvent e) -> new VentanaPrestamos().setVisible(true));
        btnReportes.addActionListener((ActionEvent e) -> JOptionPane.showMessageDialog(this, "Funcionalidad en desarrollo"));
        btnSalir.addActionListener((ActionEvent e) -> System.exit(0));

        // Agregamos botones
        panel.add(btnLibros);
        panel.add(btnUsuarios);
        panel.add(btnPrestamos);
        panel.add(btnReportes);
        panel.add(btnSalir);

        add(panel);
    }
}

