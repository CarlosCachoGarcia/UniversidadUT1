package org.example.dao;

import org.example.config.Conexion;
import org.example.modelo.Profesor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ProfesorDAO {

    // --- 1. AGREGAR NUEVOS PROFESORES (CREATE) ---
    public boolean registrarProfesor(Profesor profesor) {
        boolean inscrito = false;
        // Cambiamos numEmpleado por id en el INSERT
        String sql = "INSERT INTO profesores (id, nombre, curp, nombreEmpleado, puesto, sueldo) VALUES (?,?,?,?,?,?)";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement stm = conexion.prepareStatement(sql)) {

            stm.setInt(1, profesor.getNumEmpleado());
            stm.setString(2, profesor.getNombre());
            stm.setString(3, profesor.getCurp());
            stm.setString(4, profesor.getNombreEmpleado());
            stm.setString(5, profesor.getPuesto());
            stm.setDouble(6, profesor.getSueldo());

            if (stm.executeUpdate() > 0) {
                System.out.println("✅ Profesor registrado correctamente.");
                inscrito = true;
            }
        } catch (SQLException err) {
            System.out.println("Error al registrar profesor: " + err.getMessage());
        }
        return inscrito;
    }

    // --- 2. MOSTRAR PROFESORES (READ) ---
    public ArrayList<Profesor> extraerProfesores() {
        ArrayList<Profesor> profesores = new ArrayList<>();
        String sql = "SELECT * FROM profesores";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement stm = conexion.prepareStatement(sql);
             ResultSet rs = stm.executeQuery()) {

            while (rs.next()) {
                Profesor profe = new Profesor(
                        rs.getString("nombre"),
                        rs.getString("curp"),
                        rs.getInt("id"), // Cambiamos numEmpleado por id al leer la base de datos
                        rs.getString("nombreEmpleado"),
                        rs.getString("puesto"),
                        rs.getDouble("sueldo")
                );
                profesores.add(profe);
            }
        } catch (SQLException err) {
            System.out.println("Error al extraer profesores: " + err.getMessage());
        }
        return profesores;
    }

    // --- 3. MODIFICAR PROFESORES (UPDATE) ---
    public boolean actualizarProfesor(Profesor profesor) {
        boolean actualizado = false;
        // Cambiamos numEmpleado por id en el WHERE
        String sql = "UPDATE profesores SET nombre = ?, curp = ?, nombreEmpleado = ?, puesto = ?, sueldo = ? WHERE id = ?";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement stm = conexion.prepareStatement(sql)) {

            stm.setString(1, profesor.getNombre());
            stm.setString(2, profesor.getCurp());
            stm.setString(3, profesor.getNombreEmpleado());
            stm.setString(4, profesor.getPuesto());
            stm.setDouble(5, profesor.getSueldo());
            stm.setInt(6, profesor.getNumEmpleado());

            if (stm.executeUpdate() > 0) {
                System.out.println("✅ Profesor actualizado correctamente.");
                actualizado = true;
            } else {
                System.out.println("⚠️ El ID/Número de empleado no existe en la base de datos.");
            }
        } catch (SQLException err) {
            System.out.println("Error al actualizar profesor: " + err.getMessage());
        }
        return actualizado;
    }

    // --- 4. BORRAR PROFESORES (DELETE) ---
    public boolean eliminarProfesor(int numEmpleado) {
        boolean eliminado = false;
        // Cambiamos numEmpleado por id en el WHERE
        String sql = "DELETE FROM profesores WHERE id = ?";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement stm = conexion.prepareStatement(sql)) {

            stm.setInt(1, numEmpleado);

            if (stm.executeUpdate() > 0) {
                System.out.println("🗑️ Profesor eliminado correctamente de la base de datos.");
                eliminado = true;
            } else {
                System.out.println("⚠️ No se encontró ningún profesor con ese ID.");
            }
        } catch (SQLException err) {
            System.out.println("Error al eliminar profesor: " + err.getMessage());
        }
        return eliminado;
    }
    // --- 5. BUSCAR PROFESOR POR ID (READ SINGLE) ---
    public Profesor buscarProfesor(int numEmpleado) {
        Profesor profesor = null;
        String sql = "SELECT * FROM profesores WHERE id = ?";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement stm = conexion.prepareStatement(sql)) {

            stm.setInt(1, numEmpleado);

            try (ResultSet rs = stm.executeQuery()) {
                if (rs.next()) {
                    profesor = new Profesor(
                            rs.getString("nombre"),
                            rs.getString("curp"),
                            rs.getInt("id"),
                            rs.getString("nombreEmpleado"),
                            rs.getString("puesto"),
                            rs.getDouble("sueldo")
                    );
                }
            }
        } catch (SQLException err) {
            System.out.println("Error al buscar profesor: " + err.getMessage());
        }
        return profesor;
    }
}