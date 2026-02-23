package com.gestiondocumental.modelo;

/**
 * Clase modelo que representa un Documento en el sistema de gestión documental.
 * Contiene los atributos principales de un documento.
 *
 * @author Aprendiz SENA
 * @version 1.0
 */
public class Documento {

    private int id;
    private String titulo;
    private String tipo;
    private String autor;
    private String fechaCreacion;
    private String estado;

    // Constructor vacío
    public Documento() {}

    // Constructor con parámetros
    public Documento(int id, String titulo, String tipo, String autor, String fechaCreacion, String estado) {
        this.id = id;
        this.titulo = titulo;
        this.tipo = tipo;
        this.autor = autor;
        this.fechaCreacion = fechaCreacion;
        this.estado = estado;
    }

    // Constructor sin id (para inserción)
    public Documento(String titulo, String tipo, String autor, String fechaCreacion, String estado) {
        this.titulo = titulo;
        this.tipo = tipo;
        this.autor = autor;
        this.fechaCreacion = fechaCreacion;
        this.estado = estado;
    }

    // Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(String fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Documento{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", tipo='" + tipo + '\'' +
                ", autor='" + autor + '\'' +
                ", fechaCreacion='" + fechaCreacion + '\'' +
                ", estado='" + estado + '\'' +
                '}';
    }
}
