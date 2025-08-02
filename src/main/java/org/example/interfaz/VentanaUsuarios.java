package org.example.interfaz;



import org.example.dao.UsuarioDAO;
import org.example.modelo.Estudiante;
import org.example.modelo.Profesor;
import org.example.modelo.Usuario;
import org.example.sistema.GestorUsuarios;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class VentanaUsuarios extends JFrame {
    private JTextArea areaUsuarios;
    private UsuarioDAO usuarioDAO;

    public VentanaUsuarios() {
        setTitle("Gestión de Usuarios");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        usuarioDAO = new UsuarioDAO();

        areaUsuarios = new JTextArea();
        areaUsuarios.setEditable(false);
        JScrollPane scroll = new JScrollPane(areaUsuarios);
        add(scroll, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new GridLayout(1, 3));
        JButton btnAgregar = new JButton("Agregar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnActualizar = new JButton("Actualizar");

        panelBotones.add(btnAgregar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnActualizar);

        add(panelBotones, BorderLayout.SOUTH);

        btnAgregar.addActionListener(this::agregarUsuario);
        btnEliminar.addActionListener(this::eliminarUsuario);
        btnActualizar.addActionListener(e -> mostrarUsuarios());

        mostrarUsuarios();
    }

    private void mostrarUsuarios() {
        areaUsuarios.setText("");
        List<Usuario> usuarios = usuarioDAO.obtenerTodosLosUsuarios();
        for (Usuario u : usuarios) {
            areaUsuarios.append(u.toString() + "\n");
        }
    }

    private void agregarUsuario(ActionEvent e) {
        try {
            String[] opciones = {"Estudiante", "Profesor"};
            String tipo = (String) JOptionPane.showInputDialog(this, "Tipo de usuario:",
                    "Nuevo Usuario", JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]);

            String nombre = JOptionPane.showInputDialog("Nombre:");
            String email = JOptionPane.showInputDialog("Email:");
            String extra = tipo.equals("Estudiante")
                    ? JOptionPane.showInputDialog("Carrera:")
                    : JOptionPane.showInputDialog("Departamento:");

            Usuario nuevo;
            if ("Estudiante".equals(tipo)) {
                nuevo = new Estudiante(0, nombre, email, extra);
            } else {
                nuevo = new Profesor(0, nombre, email, extra);
            }

            usuarioDAO.insertarUsuario(nuevo);
            mostrarUsuarios();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al agregar usuario: " + ex.getMessage());
        }
    }

    private void eliminarUsuario(ActionEvent e) {
        try {
            int id = Integer.parseInt(JOptionPane.showInputDialog("ID del usuario a eliminar:"));
            usuarioDAO.eliminarUsuario(id);
            mostrarUsuarios();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al eliminar usuario: " + ex.getMessage());
        }
    }
}
