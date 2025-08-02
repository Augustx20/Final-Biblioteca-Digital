package org.example.interfaz;



import org.example.modelo.Estudiante;
import org.example.modelo.Profesor;
import org.example.modelo.Usuario;
import org.example.sistema.GestorUsuarios;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class VentanaUsuarios extends JFrame {
    private JTextArea areaUsuarios;
    private GestorUsuarios gestor;

    public VentanaUsuarios() {
        setTitle("Gestión de Usuarios");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        gestor = GestorUsuarios.getInstancia();

        // Área de texto para mostrar usuarios
        areaUsuarios = new JTextArea();
        areaUsuarios.setEditable(false);
        JScrollPane scroll = new JScrollPane(areaUsuarios);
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
        btnAgregar.addActionListener(this::agregarUsuario);
        btnEliminar.addActionListener(this::eliminarUsuario);
        btnActualizar.addActionListener(e -> mostrarUsuarios());

        // Mostrar al inicio
        mostrarUsuarios();
    }

    private void mostrarUsuarios() {
        areaUsuarios.setText("");
        for (Usuario u : gestor.getTodosLosUsuarios()) {
            areaUsuarios.append(u.toString() + "\n");
        }
    }

    private void agregarUsuario(ActionEvent e) {
        String[] opciones = {"Estudiante", "Profesor"};
        String tipo = (String) JOptionPane.showInputDialog(this, "Tipo de usuario:", "Nuevo Usuario",
                JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]);

        String idStr = JOptionPane.showInputDialog("ID:");
        String nombre = JOptionPane.showInputDialog("Nombre:");
        String email = JOptionPane.showInputDialog("Email:");

        try {
            int id = Integer.parseInt(idStr);
            Usuario nuevo = null;

            if ("Estudiante".equals(tipo)) {
                String carrera = JOptionPane.showInputDialog("Carrera:");
                nuevo = new Estudiante(id, nombre, email, carrera);
            } else if ("Profesor".equals(tipo)) {
                String depto = JOptionPane.showInputDialog("Departamento:");
                nuevo = new Profesor(id, nombre, email, depto);
            }

            gestor.agregarUsuario(nuevo);
            mostrarUsuarios();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ID inválido");
        }
    }

    private void eliminarUsuario(ActionEvent e) {
        String idStr = JOptionPane.showInputDialog("ID del usuario a eliminar:");
        try {
            int id = Integer.parseInt(idStr);
            gestor.eliminarUsuario(id);
            mostrarUsuarios();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ID inválido");
        }
    }
}

