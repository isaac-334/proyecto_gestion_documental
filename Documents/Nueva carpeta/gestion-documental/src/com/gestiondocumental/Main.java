package com.gestiondocumental;

import com.gestiondocumental.dao.DocumentoDao;
import com.gestiondocumental.modelo.Documento;
import com.gestiondocumental.util.DocumentoUtil;

import java.util.List;

/**
 * Clase principal del sistema de Gestión Documental.
 * Ejecuta las operaciones CRUD: inserción, consulta, actualización y eliminación
 * de documentos utilizando JDBC con MySQL.
 *
 * Evidencia: GA7-220501096-AA2-EV01
 *
 * @author Aprendiz SENA
 * @version 1.0
 */
public class Main {

    public static void main(String[] args) {

        DocumentoDao documentoDao = new DocumentoDao();

        // ─────────────────────────────────────────────────
        // 1. INSERCIÓN DE DOCUMENTOS
        // ─────────────────────────────────────────────────
        DocumentoUtil.imprimirSeccion("1. INSERCIÓN DE DOCUMENTOS");

        Documento doc1 = new Documento("Acta de Reunión N°1", "Acta", "Carlos Pérez", "2024-03-01", "Activo");
        Documento doc2 = new Documento("Contrato de Servicios", "Contrato", "Ana Gómez", "2024-03-05", "Activo");
        Documento doc3 = new Documento("Informe Anual 2024", "Informe", "Luis Torres", "2024-03-10", "Revisión");

        documentoDao.insertarDocumento(doc1);
        documentoDao.insertarDocumento(doc2);
        documentoDao.insertarDocumento(doc3);

        // ─────────────────────────────────────────────────
        // 2. CONSULTA DE TODOS LOS DOCUMENTOS
        // ─────────────────────────────────────────────────
        DocumentoUtil.imprimirSeccion("2. CONSULTA DE TODOS LOS DOCUMENTOS");

        List<Documento> listaInicial = documentoDao.consultarTodosLosDocumentos();
        DocumentoUtil.mostrarDocumentos(listaInicial);

        // ─────────────────────────────────────────────────
        // 3. CONSULTA POR ID
        // ─────────────────────────────────────────────────
        DocumentoUtil.imprimirSeccion("3. CONSULTA DE DOCUMENTO POR ID (ID=1)");

        Documento docConsultado = documentoDao.consultarDocumentoPorId(1);
        if (docConsultado != null) {
            System.out.println("Documento encontrado: " + docConsultado);
        } else {
            System.out.println("No se encontró el documento con ese ID.");
        }

        // ─────────────────────────────────────────────────
        // 4. ACTUALIZACIÓN DE UN DOCUMENTO
        // ─────────────────────────────────────────────────
        DocumentoUtil.imprimirSeccion("4. ACTUALIZACIÓN DE DOCUMENTO (ID=1)");

        Documento docActualizado = new Documento(1, "Acta de Reunión N°1 - Revisada", "Acta", "Carlos Pérez", "2024-03-01", "Archivado");
        documentoDao.actualizarDocumento(docActualizado);

        List<Documento> listaDespuesActualizacion = documentoDao.consultarTodosLosDocumentos();
        DocumentoUtil.mostrarDocumentos(listaDespuesActualizacion);

        // ─────────────────────────────────────────────────
        // 5. ELIMINACIÓN DE UN DOCUMENTO
        // ─────────────────────────────────────────────────
        DocumentoUtil.imprimirSeccion("5. ELIMINACIÓN DE DOCUMENTO (ID=2)");

        documentoDao.eliminarDocumento(2);

        List<Documento> listaFinal = documentoDao.consultarTodosLosDocumentos();
        DocumentoUtil.mostrarDocumentos(listaFinal);

        System.out.println("\n✔ Pruebas CRUD finalizadas correctamente.");
    }
}
