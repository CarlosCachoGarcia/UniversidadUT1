package org.example.dao;

import org.example.config.Conexion;
import org.example.modelo.Alumno;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class AlumnoDAO {

    // --- 1. INSCRIBIR ALUMNO (CREATE) ---
    public boolean inscribirAlumno(Alumno alumno) {
        boolean inscrito = false;
        // Recuerda: usamos "id" porque así se llama tu columna en MySQL Workbench
        String sql = "INSERT INTO alumnos (id, nombre, curp, grupo, promedio) VALUES (?,?,?,?,?)";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement stm = conexion.prepareStatement(sql)) {

            stm.setInt(1, alumno.getNumExpediente());
            stm.setString(2, alumno.getNombre());
            stm.setString(3, alumno.getCurp());
            stm.setString(4, alumno.getGrupo());
            stm.setDouble(5, alumno.getPromedio());

            int filasAfectadas = stm.executeUpdate();
            if (filasAfectadas > 0) {
                System.out.println("✅ Registro de alumno realizado correctamente.");
                inscrito = true;
            }

        } catch (SQLException err) {
            System.out.println("Error al registrar alumno: " + err.getMessage());
        }
        return inscrito;
    }

    // --- 2. MOSTRAR ALUMNOS (READ) ---
    public ArrayList<Alumno> extraerAlumno() {
        ArrayList<Alumno> alumnos = new ArrayList<>();
        String sql = "SELECT * FROM alumnos";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement stm = conexion.prepareStatement(sql);
             ResultSet rs = stm.executeQuery()) {

            while (rs.next()) {
                Alumno alumno = new Alumno();
                // Usamos "id" para extraer el número de expediente de la base de datos
                alumno.setNumExpediente(rs.getInt("id"));
                alumno.setNombre(rs.getString("nombre"));
                alumno.setCurp(rs.getString("curp"));
                alumno.setGrupo(rs.getString("grupo"));
                alumno.setPromedio(rs.getDouble("promedio"));
                alumnos.add(alumno);
            }

        } catch (SQLException err) {
            System.out.println("Error al extraer alumnos: " + err.getMessage());
        }
        return alumnos;
    }

    // --- 3. ACTUALIZAR ALUMNO (UPDATE) ---
    public boolean actualizar(Alumno alumno) {
        boolean actualizado = false;
        // Actualizamos basándonos en el "id"
        String sql = "UPDATE alumnos SET nombre = ?, curp = ?, grupo = ?, promedio = ? WHERE id = ?";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement stm = conexion.prepareStatement(sql)) {

            stm.setString(1, alumno.getNombre());
            stm.setString(2, alumno.getCurp());
            stm.setString(3, alumno.getGrupo());
            stm.setDouble(4, alumno.getPromedio());
            stm.setInt(5, alumno.getNumExpediente()); // Condición WHERE

            int registrosAfectados = stm.executeUpdate();
            if (registrosAfectados > 0) {
                System.out.println("✅ Alumno actualizado correctamente.");
                actualizado = true;
            } else {
                System.out.println("⚠️ El número de expediente no existe en la base de datos.");
            }
        } catch (SQLException err) {
            System.out.println("Error al actualizar alumno: " + err.getMessage());
        }
        return actualizado;
    }

    // --- 4. BORRAR ALUMNO (DELETE) ---
    public boolean eliminarAlumno(int numExpediente) {
        boolean eliminado = false;
        String sql = "DELETE FROM alumnos WHERE id = ?";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement stm = conexion.prepareStatement(sql)) {

            stm.setInt(1, numExpediente);

            if (stm.executeUpdate() > 0) {
                System.out.println("🗑️ Alumno eliminado correctamente.");
                eliminado = true;
            } else {
                System.out.println("⚠️ No se encontró ningún alumno con ese Número de Expediente.");
            }
        } catch (SQLException err) {
            System.out.println("Error al eliminar alumno: " + err.getMessage());
        }
        return eliminado;
    }
    // --- 5. BUSCAR ALUMNO POR ID (READ SINGLE) ---
    public Alumno buscarAlumno(int numExpediente) {
        Alumno alumno = null;
        String sql = "SELECT * FROM alumnos WHERE id = ?";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement stm = conexion.prepareStatement(sql)) {

            stm.setInt(1, numExpediente);

            try (ResultSet rs = stm.executeQuery()) {
                if (rs.next()) {
                    alumno = new Alumno();
                    alumno.setNumExpediente(rs.getInt("id"));
                    alumno.setNombre(rs.getString("nombre"));
                    alumno.setCurp(rs.getString("curp"));
                    alumno.setGrupo(rs.getString("grupo"));
                    alumno.setPromedio(rs.getDouble("promedio"));
                }
            }
        } catch (SQLException err) {
            System.out.println("Error al buscar alumno: " + err.getMessage());
        }
        return alumno;
    }
}