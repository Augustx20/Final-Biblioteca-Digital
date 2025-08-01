package org.example.modelo;


public class Estudiante extends Usuario {
    private String carrera;

    public Estudiante(int id, String nombre, String email, String carrera) {
        super(id, nombre, email);
        this.carrera = carrera;
    }

    public String getCarrera() { return carrera; }

    @Override
    public String getTipo() {
        return "Estudiante";
    }
}
