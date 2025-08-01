package org.example.sistema;


import org.example.modelo.Libro;
import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private List<Libro> libros;

    public Biblioteca() {
        libros = new ArrayList<>();
    }

    public void agregarLibro(Libro libro) {
        libros.add(libro);
    }

    public void eliminarLibro(int id) {
        libros.removeIf(l -> l.getId() == id);
    }

    public Libro buscarLibroPorId(int id) {
        for (Libro l : libros) {
            if (l.getId() == id) return l;
        }
        return null;
    }

    public List<Libro> buscarLibrosPorTitulo(String titulo) {
        List<Libro> resultados = new ArrayList<>();
        for (Libro l : libros) {
            if (l.getTitulo().toLowerCase().contains(titulo.toLowerCase())) {
                resultados.add(l);
            }
        }
        return resultados;
    }

    public List<Libro> getTodosLosLibros() {
        return libros;
    }
}
