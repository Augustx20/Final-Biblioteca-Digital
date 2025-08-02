package org.example.interfaz;

import org.example.dao.ReporteDAO;

import javax.swing.*;
import java.awt.*;
import java.util.Map;

public class VentanaReportes extends JFrame {
    private JTextArea areaReportes;
    private ReporteDAO reporteDAO;

    public VentanaReportes() {
        setTitle("Reportes de Biblioteca");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        reporteDAO = new ReporteDAO();

        areaReportes = new JTextArea();
        areaReportes.setEditable(false);
        add(new JScrollPane(areaReportes), BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new GridLayout(1, 2));
        JButton btnLibros = new JButton("📚 Libros más prestados");
        JButton btnUsuarios = new JButton("👥 Usuarios con más préstamos");

        panelBotones.add(btnLibros);
        panelBotones.add(btnUsuarios);
        add(panelBotones, BorderLayout.SOUTH);

        btnLibros.addActionListener(e -> mostrarReporte(reporteDAO.librosMasPrestados(), "Libros más prestados"));
        btnUsuarios.addActionListener(e -> mostrarReporte(reporteDAO.usuariosConMasPrestamos(), "Usuarios con más préstamos"));
    }

    private void mostrarReporte(Map<String, Integer> datos, String titulo) {
        areaReportes.setText(titulo + ":\n\n");
        for (Map.Entry<String, Integer> entry : datos.entrySet()) {
            areaReportes.append(entry.getKey() + ": " + entry.getValue() + " préstamos\n");
        }
    }
}