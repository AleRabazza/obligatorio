package uy.edu.obligatorio.structures;

public class Lista {

    private NodoId cabeza;

    public void agregar(int id) {
        if (existe(id)) return;

        NodoId nuevo = new NodoId(id);
        if (cabeza == null) {
            cabeza = nuevo;
            return;
        }

        NodoId aux = cabeza;
        while (aux.siguiente != null) {
            aux = aux.siguiente;
        }
        aux.siguiente = nuevo;
    }

    public boolean existe(int id) {
        NodoId aux = cabeza;
        while (aux != null) {
            if (aux.id == id) return true;
            aux = aux.siguiente;
        }
        return false;
    }

    public void eliminar(int id) {
        if (cabeza == null) return;

        if (cabeza.id == id) {
            cabeza = cabeza.siguiente;
            return;
        }

        NodoId aux = cabeza;
        while (aux.siguiente != null && aux.siguiente.id != id) {
            aux = aux.siguiente;
        }

        if (aux.siguiente != null) {
            aux.siguiente = aux.siguiente.siguiente;
        }
    }

    public NodoId obtenerCabeza() {
        return cabeza;
    }

    public boolean estaVacia() {
        return cabeza == null;
    }
}
