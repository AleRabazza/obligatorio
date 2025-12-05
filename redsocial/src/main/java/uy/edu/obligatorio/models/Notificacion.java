package uy.edu.obligatorio.models;

public class Notificacion {

    private String mensaje;
   

    public Notificacion(String mensaje) {
        this.mensaje = mensaje;
    }

    public String ObtenerMensaje() {
        return mensaje;
    }

   
}
