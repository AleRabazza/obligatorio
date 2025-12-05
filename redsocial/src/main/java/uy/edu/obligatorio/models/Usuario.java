package uy.edu.obligatorio.models;

import java.time.LocalDate;


import uy.edu.obligatorio.structures.ColaNotificaciones;

public class Usuario {

    private int id;

    private String nombre;
    private String correo;
    private String genero;
    private String nacionalidad;
    private LocalDate fechaRegistro;
    private ColaNotificaciones notificaciones = new ColaNotificaciones();


    public Usuario(int id, String nombre, String correo, String genero, String nacionalidad) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.genero = genero;
        this.nacionalidad = nacionalidad;
        this.fechaRegistro = LocalDate.now();
    }

    public int ObtenerId() {
        return id;
    }

    public String ObtenerNombre() {
        return nombre;
    }

    public String ObtenerCorreo() {
        return correo;
    }

    public String ObtenerGenero() {
        return genero;
    }

    public String ObtenerNacionalidad() {
        return nacionalidad;
    }
    
    public LocalDate ObtenerFechaRegistro() {
        return fechaRegistro;
    }

    public void actualizarNombre(String nombre) {
        this.nombre = nombre;
    }

    public void actualizarCorreo(String correo) {
        this.correo = correo;
    }

    public void actualizarGenero(String genero) {
        this.genero = genero;
    }

    public void actualizarNacionalidad(String nacionalidad) {
        this.nacionalidad = nacionalidad;
    }

    public void recibirNotificacion(String mensaje) {
    notificaciones.encolar(new Notificacion(mensaje));
    }

    public ColaNotificaciones ObtenerNotificaciones() {
        return notificaciones;
    }

}
