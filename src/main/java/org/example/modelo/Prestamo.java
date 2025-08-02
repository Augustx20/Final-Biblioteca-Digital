package org.example.modelo;

import java.time.LocalDate;

public class Prestamo {
    private int id;
    private Usuario usuario;
    private Libro libro;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion;

    public Prestamo(int id, Usuario usuario, Libro libro) {
        this.id = id;
        this.usuario = usuario;
        this.libro = libro;
        this.fechaPrestamo = LocalDate.now();
        this.fechaDevolucion = null;
    }

    public int getId() { return id; }
    public Usuario getUsuario() { return usuario; }
    public Libro getLibro() { return libro; }
    public LocalDate getFechaPrestamo() { return fechaPrestamo; }
    public LocalDate getFechaDevolucion() { return fechaDevolucion; }

    public void devolver() {
        this.fechaDevolucion = LocalDate.now();
        this.libro.setDisponible(true);
    }

    public boolean estaDevuelto() {
        return fechaDevolucion != null;
    }

    @Override
    public String toString() {
        return "[" + id + "] " + libro.getTitulo() + " -> " + usuario.getNombre() +
                " | Prestado: " + fechaPrestamo +
                (estaDevuelto() ? " | Devuelto: " + fechaDevolucion : " | En préstamo");
    }
}