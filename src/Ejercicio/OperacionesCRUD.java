package Ejercicio;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class OperacionesCRUD {
	
	// Clase obtenerTodos que devuelve una lista con todos los automóviles de la base de datos (Read)
	 public List<Automovil> obtenerTodos() {
        List<Automovil> lista = new ArrayList<>();
        String sql = "SELECT * FROM automoviles";
        
        try (Connection con = ConexionDB.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(new Automovil(
                        rs.getString("matricula"),
                        rs.getDate("fechaPermCirc"),
                        rs.getString("marca"),
                        rs.getString("modelo")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
	   }
	
	 // Clase obtenerPorMatricula que busca un automóvil por su matrícula ()
	 public Automovil obtenerPorMatricula(String matricula) {
        Automovil auto = null;
        String sql = "SELECT * FROM automoviles WHERE matricula = ?";
        try (Connection con = ConexionDB.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, matricula);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                auto = new Automovil(
                        rs.getString("matricula"),
                        rs.getDate("fechaPermCirc"),
                        rs.getString("marca"),
                        rs.getString("modelo")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return auto;
    } 
	
	// Clase insertar para insertar un nuevo automóvil (Create)
	public boolean insertar(Automovil auto) {
        String sql = "INSERT INTO automoviles (matricula, fechaPermCirc, marca, modelo) VALUES (?, ?, ?, ?)";
        
        try (Connection con = ConexionDB.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, auto.getMatricula());
            ps.setDate(2, auto.getFechaPermCirc());
            ps.setString(3, auto.getMarca());
            ps.setString(4, auto.getModelo());
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

	// Clase actualizar para actualizar un automóvil dada unaatrícula (Update)
    public boolean actualizar(Automovil auto) {
        // Actualización usando cursor actualizable
        String sql = "SELECT * FROM automoviles WHERE matricula = ?";
        try (Connection con = ConexionDB.getConexion();
             PreparedStatement ps = con.prepareStatement(sql,
            		 /*Probar, en las actualizaciones que necesiten un select previo, en vez de ejecutar 
            		  * otra query con UPDATE hacer la modificación sobre el cursor obtenido:*/
                     ResultSet.FETCH_FORWARD, ResultSet.CONCUR_UPDATABLE)) {

            ps.setString(1, auto.getMatricula());
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                rs.updateDate("fechaPermCirc", auto.getFechaPermCirc());
                rs.updateString("marca", auto.getMarca());
                rs.updateString("modelo", auto.getModelo());
                rs.updateRow();
                return true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Clase para eliminar un vehículo dada una matrículo (Delete)
    public boolean eliminar(String matricula) {
        String sql = "DELETE FROM automoviles WHERE matricula = ?";
        try (Connection con = ConexionDB.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, matricula);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
