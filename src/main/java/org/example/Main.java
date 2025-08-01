package org.example;


import org.example.modelo.Libro;
import org.example.sistema.Biblioteca;

public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();

        biblioteca.agregarLibro(new Libro(1, "El Principito", "Antoine de Saint-Exupéry", true));
        biblioteca.agregarLibro(new Libro(2, "1984", "George Orwell", true));
        biblioteca.agregarLibro(new Libro(3, "Cien años de soledad", "Gabriel García Márquez", true));

        System.out.println("📚 Lista de libros:");
        for (Libro l : biblioteca.getTodosLosLibros()) {
            System.out.println(l);
        }

        System.out.println("\n🔍 Buscando libro con ID 2:");
        System.out.println(biblioteca.buscarLibroPorId(2));

        System.out.println("\n🔍 Buscando libros que contengan 'cien':");
        for (Libro l : biblioteca.buscarLibrosPorTitulo("cien")) {
            System.out.println(l);
        }

        System.out.println("\n🗑 Eliminando libro con ID 1...");
        biblioteca.eliminarLibro(1);

        System.out.println("\n📚 Libros después de eliminar:");
        for (Libro l : biblioteca.getTodosLosLibros()) {
            System.out.println(l);
        }
    }
}