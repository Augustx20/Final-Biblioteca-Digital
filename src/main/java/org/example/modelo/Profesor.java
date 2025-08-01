package org.example.modelo;

public class Profesor extends Usuario {
    private String departamento;

    public Profesor(int id, String nombre, String email, String departamento) {
        super(id, nombre, email);
        this.departamento = departamento;
    }

    public String getDepartamento() {
        return departamento;
    }

    @Override
    public String getTipo() {
        return "Profesor";
    }
}