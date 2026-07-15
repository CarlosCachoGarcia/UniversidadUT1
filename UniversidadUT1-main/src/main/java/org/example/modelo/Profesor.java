package org.example.modelo;

public class Profesor extends PersonaUT implements Ensenador, Evaluador {
    private int numEmpleado;
    private String nombreEmpleado;
    private String puesto;
    private double sueldo;


    public Profesor() {
        super();
    }


    public Profesor(String nombre, String curp, int numEmpleado, String nombreEmpleado, String puesto, double sueldo) {
        super(nombre, curp);
        this.numEmpleado = numEmpleado;
        this.nombreEmpleado = nombreEmpleado;
        this.puesto = puesto;
        this.sueldo = sueldo;
    }

    // 3️⃣ CONSTRUCTOR PARA EL MENÚ TRADICIONAL A (5 parámetros: ID primero)
    public Profesor(int numEmpleado, String nombre, String curp, String puesto, double sueldo) {
        super(nombre, curp);
        this.numEmpleado = numEmpleado;
        this.nombreEmpleado = nombre;
        this.puesto = puesto;
        this.sueldo = sueldo;
    }


    public Profesor(String nombre, String curp, int numEmpleado, String puesto, double sueldo) {
        super(nombre, curp);
        this.numEmpleado = numEmpleado;
        this.nombreEmpleado = nombre;
        this.puesto = puesto;
        this.sueldo = sueldo;
    }


    public int getNumEmpleado() { return numEmpleado; }
    public void setNumEmpleado(int numEmpleado) { this.numEmpleado = numEmpleado; }

    public String getNombreEmpleado() { return nombreEmpleado; }
    public void setNombreEmpleado(String nombreEmpleado) { this.nombreEmpleado = nombreEmpleado; }

    public String getPuesto() { return puesto; }
    public void setPuesto(String puesto) { this.puesto = puesto; }

    public double getSueldo() { return sueldo; }
    public void setSueldo(double sueldo) { this.sueldo = sueldo; }

    @Override
    public String mostrarTipoPersona() {
        return "Profesor";
    }

    @Override
    public String ensenar() {
        return "Acción: Impartiendo cátedra y resolviendo dudas a la comunidad.";
    }

    @Override
    public String evaluar() {
        return "Acción: Calificando exámenes y proyectos estudiantiles.";
    }

    @Override
    public String toString() {
        return super.toString() + " | Num Empleado: " + numEmpleado + " | Puesto: " + puesto + " | Sueldo: $" + sueldo;
    }
}