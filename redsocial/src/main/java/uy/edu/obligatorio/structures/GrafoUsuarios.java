package uy.edu.obligatorio.structures;

import uy.edu.obligatorio.models.Usuario;
import uy.edu.obligatorio.services.UsuarioService;

public class GrafoUsuarios {

    private static int[] usuarios = new int[100];
    private static Lista[] seguidos = new Lista[100];
    private static int cantidad = 0;

    public static void agregarUsuario(int idUsuario) {
        usuarios[cantidad] = idUsuario;
        seguidos[cantidad] = new Lista();
        cantidad++;
    }

    private static int buscarUsuario(int id) {
        for (int i = 0; i < cantidad; i++) {
            if (usuarios[i] == id) return i;
        }
        return -1;
    }

    public static void seguirUsuario(int idSeguidor, int idSeguido) {
        int pos = buscarUsuario(idSeguidor);
        if (pos == -1) return;

        seguidos[pos].agregar(idSeguido);

        Usuario seguido = UsuarioService.obtenerUsuario(idSeguido);
        Usuario seguidor = UsuarioService.obtenerUsuario(idSeguidor);

        if (seguido != null && seguidor != null) {
            seguido.recibirNotificacion("El usuario " + seguidor.ObtenerNombre() + " te empezó a seguir.");
        }

    }

    public static void dejarDeSeguir(int idSeguidor, int idSeguido) {
        int pos = buscarUsuario(idSeguidor);
        if (pos == -1) return;

        seguidos[pos].eliminar(idSeguido);
    }

    public static boolean yaSigue(int idSeguidor, int idSeguido) {
        int pos = buscarUsuario(idSeguidor);
        if (pos == -1) return false;

        return seguidos[pos].existe(idSeguido);
    }

    public static Lista obtenerSeguidos(int idUsuario) {
        int pos = buscarUsuario(idUsuario);
        if (pos == -1) return new Lista();

        return seguidos[pos];
    }

    public static Lista obtenerSeguidores(int idUsuario) {

        Lista listaSeguidores = new Lista();

        for (int i = 0; i < cantidad; i++) {
            if (seguidos[i].existe(idUsuario)) {
                listaSeguidores.agregar(usuarios[i]);
            }
        }

        return listaSeguidores;
    }

   public static Lista sugerirUsuarios(int idUsuario) {

        Lista visitados = new Lista();
        Lista recomendados = new Lista();

        int[] cola = new int[200];
        int inicio = 0;
        int fin = 0;

        cola[fin++] = idUsuario;
        visitados.agregar(idUsuario);

        int nivel = 0;

        while (inicio < fin && nivel < 2) {

            int cantidadNivel = fin - inicio;
            nivel++;

            for (int i = 0; i < cantidadNivel; i++) {

                int actual = cola[inicio++];
                Lista lista = obtenerSeguidos(actual);
                NodoId nodo = lista.obtenerCabeza();

                while (nodo != null) {

                    int relacionado = nodo.id;

                    if (!visitados.existe(relacionado)) {

                        visitados.agregar(relacionado);
                        cola[fin++] = relacionado;

                        if (nivel == 2 && !yaSigue(idUsuario, relacionado)) {
                            recomendados.agregar(relacionado);
                        }
                    }

                    nodo = nodo.siguiente;
                }
            }
        }

        return recomendados;
    }


   public static Lista amigosEnComun(int idUsuario1, int idUsuario2) {

       Lista lista1 = obtenerSeguidos(idUsuario1);
       Lista lista2 = obtenerSeguidos(idUsuario2);

       Lista comunes = new Lista();

       NodoId a = lista1.obtenerCabeza();

       while (a != null) {

           if (lista2.existe(a.id)) {
               comunes.agregar(a.id);
           }

           a = a.siguiente;
       }

       return comunes;
   }
    public static void cargarRelacionesIniciales() {

        seguirUsuario(1, 2);
        seguirUsuario(1, 3);
        seguirUsuario(1, 4);
        seguirUsuario(2, 3);
        seguirUsuario(2, 5);
        seguirUsuario(3, 1);
        seguirUsuario(3, 6);
        seguirUsuario(4, 1);
        seguirUsuario(4, 2);
        seguirUsuario(5, 1);
        seguirUsuario(6, 2);
        seguirUsuario(6, 3);
        seguirUsuario(7, 1);
        seguirUsuario(7, 4);
        seguirUsuario(8, 3);
        seguirUsuario(8, 6);
        seguirUsuario(9, 2);
        seguirUsuario(10, 1);

    }


}
