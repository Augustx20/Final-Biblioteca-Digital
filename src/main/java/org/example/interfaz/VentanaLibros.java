package org.example.interfaz;

import javax.swing.*;
import java.awt.*;

public class VentanaLibros extends JFrame {

    public VentanaLibros() {
        setTitle("Gestión de Libros");
        setSize(300, 200);
        setLocationRelativeTo(null);

        JLabel label = new JLabel("Aquí se gestionarán los libros");
        label.setHorizontalAlignment(SwingConstants.CENTER);
        add(label, BorderLayout.CENTER);
    }
}
