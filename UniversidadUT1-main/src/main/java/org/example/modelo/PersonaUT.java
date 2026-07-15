package org.example.modelo;

public abstract class PersonaUT {
    private String nombre;
    private String curp;


    public PersonaUT() {
    }


    public PersonaUT(String nombre, String curp) {
        this.nombre = nombre;
        this.curp = curp;
    }


    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCurp() { return curp; }
    public void setCurp(String curp) { this.curp = curp; }


    public abstract String mostrarTipoPersona();

    @Override
    public String toString() {
        return "Tipo: " + mostrarTipoPersona() + " | Nombre: " + nombre + " | CURP: " + curp;
    }
}