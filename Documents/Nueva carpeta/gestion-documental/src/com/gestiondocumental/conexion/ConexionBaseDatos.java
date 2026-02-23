package com.gestiondocumental.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase encargada de gestionar la conexión a la base de datos MySQL
 * mediante JDBC para el sistema de gestión documental.
 *
 * @author Aprendiz SENA
 * @version 1.0
 */
public class ConexionBaseDatos {

    private static final String URL      = "jdbc:mysql://localhost:3306/gestion_documental";
    private static final String USUARIO  = "root";
    private static final String PASSWORD = "";

    /**
     * Establece y retorna una conexión con la base de datos.
     *
     * @return Connection objeto de conexión activa
     * @throws SQLException si ocurre un error al conectar
     */
    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, PASSWORD);
    }

    /**
     * Cierra la conexión con la base de datos si está abierta.
     *
     * @param conexion la conexión a cerrar
     */
    public static void cerrarConexion(Connection conexion) {
        if (conexion != null) {
            try {
                conexion.close();
                System.out.println("Conexión cerrada correctamente.");
            } catch (SQLException e) {
                System.err.println("Error al cerrar la conexión: " + e.getMessage());
            }
        }
    }
}
