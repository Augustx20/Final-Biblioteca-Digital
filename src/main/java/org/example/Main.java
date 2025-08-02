package org.example;


import org.example.interfaz.MenuPrincipal;


import javax.swing.*;


public class Main {
    public static void main(String[] args) {
        // Estilo visual del sistema (opcional pero lindo)
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Lanzar el menú principal
        SwingUtilities.invokeLater(() -> {
            new MenuPrincipal().setVisible(true);
        });
    }
}