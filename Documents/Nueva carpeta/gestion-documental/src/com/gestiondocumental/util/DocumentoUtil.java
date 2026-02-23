package com.gestiondocumental.util;

import com.gestiondocumental.modelo.Documento;

import java.util.List;

/**
 * Clase utilitaria con métodos auxiliares para mostrar información
 * de los documentos en consola.
 *
 * @author Aprendiz SENA
 * @version 1.0
 */
public class DocumentoUtil {

    /**
     * Imprime en consola la lista completa de documentos.
     *
     * @param listaDocumentos lista de documentos a mostrar
     */
    public static void mostrarDocumentos(List<Documento> listaDocumentos) {
        if (listaDocumentos.isEmpty()) {
            System.out.println("  (No hay documentos registrados)");
            return;
        }

        System.out.println("──────────────────────────────────────────────────────────────");
        System.out.printf("%-5s %-25s %-15s %-20s %-12s %-10s%n",
                "ID", "Título", "Tipo", "Autor", "Fecha", "Estado");
        System.out.println("──────────────────────────────────────────────────────────────");

        for (Documento doc : listaDocumentos) {
            System.out.printf("%-5d %-25s %-15s %-20s %-12s %-10s%n",
                    doc.getId(),
                    doc.getTitulo(),
                    doc.getTipo(),
                    doc.getAutor(),
                    doc.getFechaCreacion(),
                    doc.getEstado());
        }

        System.out.println("──────────────────────────────────────────────────────────────");
    }

    /**
     * Imprime el encabezado de una sección de prueba.
     *
     * @param titulo el título de la sección
     */
    public static void imprimirSeccion(String titulo) {
        System.out.println("\n══════════════════════════════════════════");
        System.out.println("  " + titulo);
        System.out.println("══════════════════════════════════════════");
    }
}
