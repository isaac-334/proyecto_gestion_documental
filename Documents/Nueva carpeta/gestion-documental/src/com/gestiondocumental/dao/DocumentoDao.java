package com.gestiondocumental.dao;

import com.gestiondocumental.conexion.ConexionBaseDatos;
import com.gestiondocumental.modelo.Documento;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase DAO (Data Access Object) para la entidad Documento.
 * Contiene los métodos de inserción, consulta, actualización y eliminación
 * utilizando JDBC para el sistema de gestión documental.
 *
 * @author Aprendiz SENA
 * @version 1.0
 */
public class DocumentoDao {

    // ─────────────────────────────────────────────────────────
    // INSERCIÓN
    // ─────────────────────────────────────────────────────────

    /**
     * Inserta un nuevo documento en la base de datos.
     *
     * @param documento el documento a insertar
     * @return true si la inserción fue exitosa, false en caso contrario
     */
    public boolean insertarDocumento(Documento documento) {
        String sql = "INSERT INTO documentos (titulo, tipo, autor, fecha_creacion, estado) VALUES (?, ?, ?, ?, ?)";
        Connection conexion = null;

        try {
            conexion = ConexionBaseDatos.obtenerConexion();
            PreparedStatement pstmt = conexion.prepareStatement(sql);

            pstmt.setString(1, documento.getTitulo());
            pstmt.setString(2, documento.getTipo());
            pstmt.setString(3, documento.getAutor());
            pstmt.setString(4, documento.getFechaCreacion());
            pstmt.setString(5, documento.getEstado());

            int filasAfectadas = pstmt.executeUpdate();
            System.out.println("✔ Documento insertado correctamente.");
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("Error al insertar documento: " + e.getMessage());
            return false;
        } finally {
            ConexionBaseDatos.cerrarConexion(conexion);
        }
    }

    // ─────────────────────────────────────────────────────────
    // CONSULTA
    // ─────────────────────────────────────────────────────────

    /**
     * Consulta todos los documentos registrados en la base de datos.
     *
     * @return Lista de documentos encontrados
     */
    public List<Documento> consultarTodosLosDocumentos() {
        String sql = "SELECT * FROM documentos";
        List<Documento> listaDocumentos = new ArrayList<>();
        Connection conexion = null;

        try {
            conexion = ConexionBaseDatos.obtenerConexion();
            Statement stmt = conexion.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                Documento documento = new Documento(
                        rs.getInt("id"),
                        rs.getString("titulo"),
                        rs.getString("tipo"),
                        rs.getString("autor"),
                        rs.getString("fecha_creacion"),
                        rs.getString("estado")
                );
                listaDocumentos.add(documento);
            }

        } catch (SQLException e) {
            System.err.println("Error al consultar documentos: " + e.getMessage());
        } finally {
            ConexionBaseDatos.cerrarConexion(conexion);
        }

        return listaDocumentos;
    }

    /**
     * Consulta un documento por su ID.
     *
     * @param id el identificador del documento
     * @return el Documento encontrado o null si no existe
     */
    public Documento consultarDocumentoPorId(int id) {
        String sql = "SELECT * FROM documentos WHERE id = ?";
        Connection conexion = null;
        Documento documento = null;

        try {
            conexion = ConexionBaseDatos.obtenerConexion();
            PreparedStatement pstmt = conexion.prepareStatement(sql);
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                documento = new Documento(
                        rs.getInt("id"),
                        rs.getString("titulo"),
                        rs.getString("tipo"),
                        rs.getString("autor"),
                        rs.getString("fecha_creacion"),
                        rs.getString("estado")
                );
            }

        } catch (SQLException e) {
            System.err.println("Error al consultar documento por ID: " + e.getMessage());
        } finally {
            ConexionBaseDatos.cerrarConexion(conexion);
        }

        return documento;
    }

    // ─────────────────────────────────────────────────────────
    // ACTUALIZACIÓN
    // ─────────────────────────────────────────────────────────

    /**
     * Actualiza los datos de un documento existente en la base de datos.
     *
     * @param documento el documento con los datos actualizados
     * @return true si la actualización fue exitosa, false en caso contrario
     */
    public boolean actualizarDocumento(Documento documento) {
        String sql = "UPDATE documentos SET titulo = ?, tipo = ?, autor = ?, fecha_creacion = ?, estado = ? WHERE id = ?";
        Connection conexion = null;

        try {
            conexion = ConexionBaseDatos.obtenerConexion();
            PreparedStatement pstmt = conexion.prepareStatement(sql);

            pstmt.setString(1, documento.getTitulo());
            pstmt.setString(2, documento.getTipo());
            pstmt.setString(3, documento.getAutor());
            pstmt.setString(4, documento.getFechaCreacion());
            pstmt.setString(5, documento.getEstado());
            pstmt.setInt(6, documento.getId());

            int filasAfectadas = pstmt.executeUpdate();
            System.out.println("✔ Documento actualizado correctamente.");
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("Error al actualizar documento: " + e.getMessage());
            return false;
        } finally {
            ConexionBaseDatos.cerrarConexion(conexion);
        }
    }

    // ─────────────────────────────────────────────────────────
    // ELIMINACIÓN
    // ─────────────────────────────────────────────────────────

    /**
     * Elimina un documento de la base de datos por su ID.
     *
     * @param id el identificador del documento a eliminar
     * @return true si la eliminación fue exitosa, false en caso contrario
     */
    public boolean eliminarDocumento(int id) {
        String sql = "DELETE FROM documentos WHERE id = ?";
        Connection conexion = null;

        try {
            conexion = ConexionBaseDatos.obtenerConexion();
            PreparedStatement pstmt = conexion.prepareStatement(sql);
            pstmt.setInt(1, id);

            int filasAfectadas = pstmt.executeUpdate();
            System.out.println("✔ Documento eliminado correctamente.");
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("Error al eliminar documento: " + e.getMessage());
            return false;
        } finally {
            ConexionBaseDatos.cerrarConexion(conexion);
        }
    }
}
