package uy.edu.obligatorio.structures;

public class ListaComentario {

    private NodoComentario cabeza;

    public void agregar(int idComentario) {
        if (existe(idComentario)) return;

        NodoComentario nuevo = new NodoComentario(idComentario);
        if (cabeza == null) {
            cabeza = nuevo;
            return;
        }

        NodoComentario aux = cabeza;
        while (aux.siguiente != null) {
            aux = aux.siguiente;
        }
        aux.siguiente = nuevo;
    }

    public boolean existe(int idComentario) {
        NodoComentario aux = cabeza;
        while (aux != null) {
            if (aux.idComentario == idComentario) return true;
            aux = aux.siguiente;
        }
        return false;
    }


    public NodoComentario obtenerCabeza() {
        return cabeza;
    }

    public boolean estaVacia() {
        return cabeza == null;
    }

    public int cantidad() {
        int contador = 0;
        NodoComentario aux = cabeza;
        while (aux != null) {
            contador++;
            aux = aux.siguiente;
        }
        return contador;
    }

  
   
    
}
