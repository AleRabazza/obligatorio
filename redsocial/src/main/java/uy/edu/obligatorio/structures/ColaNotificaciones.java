package uy.edu.obligatorio.structures;

import uy.edu.obligatorio.models.Notificacion;

public class ColaNotificaciones {

    private NodoNotificacion primero;
    private NodoNotificacion ultimo;

    public void encolar(Notificacion notificacion) {
        NodoNotificacion nuevo = new NodoNotificacion(notificacion);

        if (ultimo == null) {
            primero = nuevo;
            ultimo = nuevo;
            return;
        }

        ultimo.siguiente = nuevo;
        ultimo = nuevo;
    }

    public boolean estaVacia() {
        return primero == null;
    }

    public NodoNotificacion obtenerPrimero() {
        return primero;
    }
}
