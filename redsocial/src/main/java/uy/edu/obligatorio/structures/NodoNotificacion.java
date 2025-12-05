package uy.edu.obligatorio.structures;

import uy.edu.obligatorio.models.Notificacion;

public class NodoNotificacion {

    public Notificacion notificacion;
    public NodoNotificacion siguiente;

    public NodoNotificacion(Notificacion notificacion) {
        this.notificacion = notificacion;
        this.siguiente = null;
    }
}
