
package uy.edu.obligatorio.models;


import java.time.LocalDate;

import uy.edu.obligatorio.structures.ListaComentario;

public class Publicacion {
    private int id;
    private LocalDate fechaPublicacion;
    private String contenido;
    private int idUsuario;
    private ListaComentario comentarios;

    public Publicacion(int id, int idUsuario, String contenido) {
        this.id = id;
        this.idUsuario = idUsuario;
        this.contenido = contenido;
        this.fechaPublicacion = LocalDate.now();
        this.comentarios = new ListaComentario();
    }

    public int ObtenerId() {
        return id;
    }


    public LocalDate ObtenerFechaPublicacion() {
        return fechaPublicacion;
    }

    public String ObtenerContenido() {
        return contenido;
    }

    public int ObtenerIdUsuario() {
        return idUsuario;
    }

    public ListaComentario ObtenerComentarios() {
        return comentarios;
    }

    public void agregarComentartio(int idComentario) {
        comentarios.agregar(idComentario);
    }

    
}