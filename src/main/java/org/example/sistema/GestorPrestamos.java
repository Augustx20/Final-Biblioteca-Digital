package org.example.sistema;

import org.example.modelo.Prestamo;

import java.util.ArrayList;
import java.util.List;

public class GestorPrestamos {
    private static GestorPrestamos instancia;
    private List<Prestamo> prestamos;

    private GestorPrestamos() {
        prestamos = new ArrayList<>();
    }

    public static GestorPrestamos getInstancia() {
        if (instancia == null) {
            instancia = new GestorPrestamos();
        }
        return instancia;
    }

    public void registrarPrestamo(Prestamo p) {
        prestamos.add(p);
        p.getLibro().setDisponible(false);
    }

    public Prestamo buscarPrestamoPorId(int id) {
        for (Prestamo p : prestamos) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    public void devolverPrestamo(int id) {
        Prestamo p = buscarPrestamoPorId(id);
        if (p != null && !p.estaDevuelto()) {
            p.devolver();
        }
    }

    public List<Prestamo> getTodosLosPrestamos() {
        return prestamos;
    }
}