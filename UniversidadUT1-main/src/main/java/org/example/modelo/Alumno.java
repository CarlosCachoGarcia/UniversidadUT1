package org.example.modelo;

public class Alumno extends PersonaUT implements Ensenable, Evaluable {
    private int numExpediente;
    private String grupo;
    private double promedio;


    public Alumno() {
        super();
    }


    public Alumno(int numExpediente, String nombre, String curp, String grupo, double promedio) {
        super(nombre, curp);
        this.numExpediente = numExpediente;
        this.grupo = grupo;
        this.promedio = promedio;
    }


    public int getNumExpediente() { return numExpediente; }
    public void setNumExpediente(int numExpediente) { this.numExpediente = numExpediente; }

    public String getGrupo() { return grupo; }
    public void setGrupo(String grupo) { this.grupo = grupo; }

    public double getPromedio() { return promedio; }
    public void setPromedio(double promedio) { this.promedio = promedio; }

  
    @Override
    public String mostrarTipoPersona() {
        return "Alumno";
    }

    @Override
    public String aprender() {
        return "Acción: Estoy adquiriendo nuevos conocimientos académicos.";
    }

    @Override
    public String recibirEvaluacion() {
        return "Acción: He respondido y entregado mi evaluación estudiantil.";
    }

    @Override
    public String toString() {
        return super.toString() + " | Exp: " + numExpediente + " | Grupo: " + grupo + " | Promedio: " + promedio;
    }
}