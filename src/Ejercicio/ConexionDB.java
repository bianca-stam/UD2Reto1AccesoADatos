package Ejercicio;

/* Clase para tener la conexión a la base de datos aparte*/

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {
	private static final String URL = "jdbc:mysql://localhost:3306/vehiculos";
    private static final String USER = "root"; // Editar esto
    private static final String PASSWORD = "root"; // Editar esto

    private static Connection conexion;

    public static Connection getConexion() throws SQLException {
    	// Si no existe una conexión activa, crea una nueva, Si ya hay una conexión abierta (conexion 
    	// no es null y no está cerrada), reutiliza la misma para no crear otra innecesariamente
        if (conexion == null || conexion.isClosed()) {
            conexion = DriverManager.getConnection(URL, USER, PASSWORD);
        }
        return conexion;
    }

    public static void cerrarConexion() {
        try {
        	// Si la conexión existe y si está abierta cierra la conexión con la base de datos
            if (conexion != null && !conexion.isClosed()) {
                conexion.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
