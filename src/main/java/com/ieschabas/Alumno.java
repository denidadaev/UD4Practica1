package com.ieschabas;

import java.util.Objects;

public class Alumno {
    private String nombre;
    private String apellidos;
    private String fechaNacimiento;
    private String nia;
    private String grupo;
    private char horario;
    private float notaSelectividad; // NUEVO CAMPO

    // Constructor vacío
    public Alumno() {
        this.notaSelectividad = 0.0f;
    }

    // Constructor con parámetros
    public Alumno(String nombre, String apellidos, String fechaNacimiento,
                  String nia, String grupo, char horario, float notaSelectividad) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.fechaNacimiento = fechaNacimiento;
        this.nia = nia;
        this.grupo = grupo;
        this.horario = Character.toUpperCase(horario);
        this.notaSelectividad = notaSelectividad;
    }

    // Getters y Setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }

    public String getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(String fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }

    public String getNia() { return nia; }
    public void setNia(String nia) { this.nia = nia; }

    public String getGrupo() { return grupo; }
    public void setGrupo(String grupo) { this.grupo = grupo; }

    public char getHorario() { return horario; }
    public void setHorario(char horario) { this.horario = Character.toUpperCase(horario); }

    public float getNotaSelectividad() { return notaSelectividad; }
    public void setNotaSelectividad(float notaSelectividad) {
        this.notaSelectividad = notaSelectividad;
    }

    // Método imprimir actualizado
    public void imprimir() {
        System.out.println("______________DATOS DEL ALUMNO______________");
        System.out.println("Nombre: " + nombre);
        System.out.println("Apellidos: " + apellidos);
        System.out.println("Fecha de nacimiento: " + fechaNacimiento);
        System.out.println("NIA: " + nia);
        System.out.println("Grupo: " + grupo);
        System.out.println("Horario: " + horario);
        System.out.printf("Nota Selectividad: %.2f", notaSelectividad);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Alumno alumno = (Alumno) o;
        return Objects.equals(nia, alumno.nia);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nia);
    }
}