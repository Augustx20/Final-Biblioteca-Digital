package org.example.sistema;


import org.example.modelo.Libro;
import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private static Biblioteca instancia;
    private List<Libro> libros;

    private Biblioteca() {
        libros = new ArrayList<>();
    }

    public static Biblioteca getInstancia() {
        if (instancia == null) {
            instancia = new Biblioteca();
        }
        return instancia;
    }

    public void agregarLibro(Libro libro) {
        libros.add(libro);
    }

    public void eliminarLibro(int id) {
        libros.removeIf(l -> l.getId() == id);
    }

    public List<Libro> getTodosLosLibros() {
        return libros;
    }

    public Libro buscarLibroPorId(int id) {
        for (Libro l : libros) {
            if (l.getId() == id) return l;
        }
        return null;
    }

}
