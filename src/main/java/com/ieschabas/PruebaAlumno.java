package com.ieschabas;

import java.util.ArrayList;
import java.util.Scanner;

public class PruebaAlumno {
    private static ArrayList<Alumno> alumnos = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        // CREACIÓN DE OBJETOS SEGÚN EL DIAGRAMA ===
        Alumno alumno1 = null;
        Alumno alumno4 = null;
        Alumno alumno5 = null;
        Alumno delegado = null;

        alumno1 = new Alumno();
        delegado = alumno1;
        alumno1.setNombre("Juan");

        alumno4 = new Alumno();
        alumno4.setNombre("Clara");

        alumno5 = new Alumno();
        alumno5.setNombre("Juan");

        //IMPRIMIR DATOS PARA VERIFICAR
        System.out.println("<<<<<<ESTADO DE LOS OBJETOS>>>>>>");
        System.out.println("alumno1.nombre = " + alumno1.getNombre());
        System.out.println("delegado.nombre = " + delegado.getNombre());
        System.out.println("alumno4.nombre = " + alumno4.getNombre());
        System.out.println("alumno5.nombre = " + alumno5.getNombre());

        //EVALUAR EXPRESIONES LÓGICAS
        System.out.println("<<<<<<<EVALUACIÓN DE EXPRESIONES>>>>>>>");

        // 1. (alumno1 == delegado)
        if (alumno1 == delegado) {
            System.out.println("1. (alumno1 IGUAL A delegado) -> VERDADERO (son el mismo objeto)");
        } else {
            System.out.println("1. (alumno1 IGUAL A delegado) -> FALSO");
        }

        // 2. (alumno1 == alumno5)
        if (alumno1 == alumno5) {
            System.out.println("2. (alumno1 IGUAL A alumno5) -> VERDADERO");
        } else {
            System.out.println("2. (alumno1 IGUAL A alumno5) -> FALSO (objetos distintos aunque nombre igual)");
        }

        // 3. (alumno5 == alumno4)
        if (alumno5 == alumno4) {
            System.out.println("3. (alumno5 IGUAL A alumno4) -> VERDADERO");
        } else {
            System.out.println("3. (alumno5 IGUAL A alumno4) -> FALSO (objetos distintos)");
        }

        // 4. (alumno5 == alumno1)
        if (alumno5 == alumno1) {
            System.out.println("4. (alumno5 IGUAL A alumno1) -> VERDADERO");
        } else {
            System.out.println("4. (alumno5 IGUAL A alumno1) -> FALSO (mismo nombre, pero objetos diferentes)");
        }

        //  Comparación con .equals() ===
        System.out.println("<<<<<<<COMPARACIÓN CON .equals() (por NIA o nombre)>>>>>>>");
        if (alumno1.getNombre().equals(alumno5.getNombre())) {
            System.out.println("alumno1 y alumno5 tienen el mismo nombre: Juan");
        }

        // Si quisiéramos comparar por contenido completo, usaríamos .equals sobrescrito
    }


}