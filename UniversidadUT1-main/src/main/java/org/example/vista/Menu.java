package org.example.vista;

import org.example.dao.AlumnoDAO;
import org.example.modelo.Alumno;
import org.example.dao.ProfesorDAO;
import org.example.modelo.Profesor;

import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Menu {
    static AlumnoDAO alumnoDAO = new AlumnoDAO();
    static Alumno alumno = new Alumno();
    static ProfesorDAO profesorDAO = new ProfesorDAO();
    static BufferedReader leer = new BufferedReader(new InputStreamReader(System.in));

    // ================= MÉTODOS DE ALUMNO =================
    private static void inscribir() throws IOException {
        System.out.print("Nombre: ");
        alumno.setNombre(leer.readLine());
        System.out.print("Curp: ");
        alumno.setCurp(leer.readLine());
        System.out.print("Número de Expediente: ");
        alumno.setNumExpediente(Integer.parseInt(leer.readLine()));
        System.out.print("Grupo: ");
        alumno.setGrupo(leer.readLine());
        System.out.print("Promedio: ");
        alumno.setPromedio(Double.parseDouble(leer.readLine()));

        alumnoDAO.inscribirAlumno(alumno);
    }

    private static void mostrarAlumnos() {
        ArrayList<Alumno> alumnos = alumnoDAO.extraerAlumno();
        System.out.println("========== LISTA DE ALUMNOS ==========");
        for (Alumno alumno : alumnos) {
            System.out.println(alumno);
            System.out.println("--------------------------------------");
        }
    }

    private static void actualizarALumno() throws IOException {
        System.out.print("NUMERO DE EXPEDIENTE A MODIFICAR: ");
        alumno.setNumExpediente(Integer.parseInt(leer.readLine()));
        System.out.print("NUEVO NOMBRE: ");
        alumno.setNombre(leer.readLine());
        System.out.print("NUEVA CURP: ");
        alumno.setCurp(leer.readLine());
        System.out.print("NUEVO GRUPO: ");
        alumno.setGrupo(leer.readLine());
        System.out.print("NUEVO PROMEDIO: ");
        alumno.setPromedio(Double.parseDouble(leer.readLine()));

        alumnoDAO.actualizar(alumno);
    }

    private static void bajaAlumno() throws IOException {
        System.out.print("Ingrese el Número de Expediente del alumno a dar de baja: ");
        int numExpediente = Integer.parseInt(leer.readLine());
        alumnoDAO.eliminarAlumno(numExpediente);
    }

    private static void buscarAlumno() throws IOException {
        System.out.print("Ingrese el Número de Expediente del alumno a buscar: ");
        int numExpediente = Integer.parseInt(leer.readLine());
        Alumno al = alumnoDAO.buscarAlumno(numExpediente);

        if (al != null) {
            System.out.println("\n🔍 ========== ALUMNO ENCONTRADO ==========");
            System.out.println(al);
        } else {
            System.out.println("⚠️ No se encontró ningún alumno con ese Número de Expediente.");
        }
    }


    // ================= MÉTODOS DE PROFESOR =================
    private static void registrarProfesor() throws IOException {
        Profesor profesor = new Profesor();
        System.out.print("Número de empleado: ");
        profesor.setNumEmpleado(Integer.parseInt(leer.readLine()));
        System.out.print("Nombre: ");
        profesor.setNombre(leer.readLine());
        System.out.print("CURP (18 caracteres): ");
        profesor.setCurp(leer.readLine());
        System.out.print("Nombre del empleado (Completo): ");
        profesor.setNombreEmpleado(leer.readLine());
        System.out.print("Puesto: ");
        profesor.setPuesto(leer.readLine());
        System.out.print("Sueldo: ");
        profesor.setSueldo(Double.parseDouble(leer.readLine()));

        profesorDAO.registrarProfesor(profesor);
    }

    private static void mostrarProfesores() {
        ArrayList<Profesor> profesores = profesorDAO.extraerProfesores();
        System.out.println("========== LISTA DE PROFESORES ==========");
        for (Profesor profe : profesores) {
            System.out.println(profe);
            System.out.println("-----------------------------------------");
        }
    }

    private static void actualizarProfesor() throws IOException {
        Profesor profesor = new Profesor();
        System.out.print("NÚMERO DE EMPLEADO A MODIFICAR: ");
        profesor.setNumEmpleado(Integer.parseInt(leer.readLine()));
        System.out.print("NUEVO NOMBRE: ");
        profesor.setNombre(leer.readLine());
        System.out.print("NUEVA CURP: ");
        profesor.setCurp(leer.readLine());
        System.out.print("NUEVO NOMBRE COMPLETO: ");
        profesor.setNombreEmpleado(leer.readLine());
        System.out.print("NUEVO PUESTO: ");
        profesor.setPuesto(leer.readLine());
        System.out.print("NUEVO SUELDO: ");
        profesor.setSueldo(Double.parseDouble(leer.readLine()));

        profesorDAO.actualizarProfesor(profesor);
    }

    private static void bajaProfesor() throws IOException {
        System.out.print("Ingrese el Número de Empleado del profesor a dar de baja: ");
        int numEmpleado = Integer.parseInt(leer.readLine());
        profesorDAO.eliminarProfesor(numEmpleado);
    }

    private static void buscarProfesor() throws IOException {
        System.out.print("Ingrese el Número de Empleado del profesor a buscar: ");
        int numEmpleado = Integer.parseInt(leer.readLine());
        Profesor prof = profesorDAO.buscarProfesor(numEmpleado);

        if (prof != null) {
            System.out.println("\n🔍 ========== PROFESOR ENCONTRADO ==========");
            System.out.println(prof);
            System.out.println("============================================");
        } else {
            System.out.println("⚠️ No se encontró ningún profesor con ese Número de Empleado.");
        }
    }


    // ================= MENÚ PRINCIPAL ACTUALIZADO =================
    public static void menu() throws IOException {
        int salir = 0;
        do {
            System.out.println("\n========== MENÚ PRINCIPAL ==========");
            System.out.println("1.- Inscribir Alumno");
            System.out.println("2.- Mostrar Alumnos");
            System.out.println("3.- Actualizar Alumno");
            System.out.println("4.- Dar de baja Alumno");
            System.out.println("5.- Buscar Alumno");
            System.out.println("6.- Registrar Profesor");
            System.out.println("7.- Mostrar Profesores");
            System.out.println("8.- Actualizar Profesor");
            System.out.println("9.- Dar de baja Profesor");
            System.out.println("10.- Buscar Profesor");
            System.out.println("11.- Mostrar Comunidad Universitaria"); // <- Nueva opción física
            System.out.println("12.- Salir");                                            // <- Recorrido al 12
            System.out.println("====================================");
            System.out.print("Elige tu Opción: ");

            try {
                salir = Integer.parseInt(leer.readLine());

                switch (salir) {
                    case 1: inscribir(); break;
                    case 2: mostrarAlumnos(); break;
                    case 3: actualizarALumno(); break;
                    case 4: bajaAlumno(); break;
                    case 5: buscarAlumno(); break;
                    case 6: registrarProfesor(); break;
                    case 7: mostrarProfesores(); break;
                    case 8: actualizarProfesor(); break;
                    case 9: bajaProfesor(); break;
                    case 10: buscarProfesor(); break;
                    case 11: mostrarComunidadUniversitaria(); break; // <- Enlazado a tu función
                    case 12: System.out.println("Saliendo del programa..."); break;
                    default: System.out.println("Opción Inválida. Por favor, elige un número del 1 al 12."); break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Debes ingresar un número entero.");
            }

        } while (salir != 12); // <- Cambiado a 12 para que no se cierre en el 11
    }

    // ================= FUNCIÓN DE POLIMORFISMO =================
    public static void mostrarComunidadUniversitaria() {
        System.out.println("\n========================================================");
        System.out.println("        MOSTRANDO COMUNIDAD UNIVERSITARIA ");
        System.out.println("========================================================");

        // Lista unificada
        java.util.ArrayList<org.example.modelo.PersonaUT> comunidad = new java.util.ArrayList<>();

        // Llamadas usando 'new' porque los métodos no son estáticos en los DAOs
        java.util.ArrayList<org.example.modelo.Alumno> listaAlumnos = new org.example.dao.AlumnoDAO().extraerAlumno();
        java.util.ArrayList<org.example.modelo.Profesor> listaProfesores = new org.example.dao.ProfesorDAO().extraerProfesores();

        if (listaAlumnos != null) comunidad.addAll(listaAlumnos);
        if (listaProfesores != null) comunidad.addAll(listaProfesores);

        if (comunidad.isEmpty()) {
            System.out.println("No hay registros en la base de datos actualmente.");
        } else {
            for (org.example.modelo.PersonaUT persona : comunidad) {
                System.out.println(persona.toString());

                if (persona instanceof org.example.modelo.Alumno) {
                    org.example.modelo.Alumno al = (org.example.modelo.Alumno) persona;
                    System.out.println("   " + al.aprender());
                    System.out.println("   " + al.recibirEvaluacion());
                } else if (persona instanceof org.example.modelo.Profesor) {
                    org.example.modelo.Profesor prof = (org.example.modelo.Profesor) persona;
                    System.out.println("   " + prof.ensenar());
                    System.out.println("   " + prof.evaluar());
                }
                System.out.println("--------------------------------------------------------");
            }
        }
    }
}