package uy.edu.obligatorio.services;

import uy.edu.obligatorio.models.Publicacion;
import uy.edu.obligatorio.models.Usuario;
import uy.edu.obligatorio.models.Comentario;

import java.util.HashMap;
import java.util.Map;

public class PublicacionesService {

   
    private static Map<Integer, Publicacion> publicaciones = new HashMap<>();
    private static Map<Integer, Comentario> comentarios = new HashMap<>();

    private static int contadorPublicaciones = 1;
    private static int contadorComentarios = 1;

 
    public static Publicacion crearPublicacion(int idUsuario, String contenido) {

        Publicacion nueva = new Publicacion(
                contadorPublicaciones,
                idUsuario,
                contenido
        );

        publicaciones.put(contadorPublicaciones, nueva);
        contadorPublicaciones++;

        return nueva;
    }

    
    public static Publicacion obtenerPublicacion(int id) {
        return publicaciones.get(id);
    }

  
    public static boolean agregarComentario(int idPublicacion, int idUsuario, String texto) {

        Publicacion publicacion = publicaciones.get(idPublicacion);
        if (publicacion == null) return false;

        Comentario nuevo = new Comentario(
                contadorComentarios,
                idUsuario,
                texto
        );

        comentarios.put(contadorComentarios, nuevo);
        publicacion.agregarComentartio(contadorComentarios);
        contadorComentarios++;
        
        Usuario autor = UsuarioService.obtenerUsuario(publicacion.ObtenerIdUsuario());
        Usuario comentarista = UsuarioService.obtenerUsuario(idUsuario);
            
        if(autor != null && comentarista != null){
            autor.recibirNotificacion("Nuevo comentario de " + comentarista.ObtenerNombre() + " en tu publicación.");
        }

        return true;
    }

    public static Comentario obtenerComentario(int idComentario) {
        return comentarios.get(idComentario);
    }

  
    public static Map<Integer, Publicacion> obtenerTodas() {
        return publicaciones;
    }

   
    public static int cantidad() {
        return publicaciones.size();
    }

   
    public static void cargarPublicacionesIniciales() {

        Publicacion p1 = crearPublicacion(1, "Hola, este es mi primer post");
        Publicacion p2 = crearPublicacion(2, "Hoy es un gran día");
        Publicacion p3 = crearPublicacion(3, "Programar está bueno");
        Publicacion p4 = crearPublicacion(4, "Estudiando para el parcial");
        crearPublicacion(5, "Saludos desde Brasil");
        Publicacion p6 = crearPublicacion(6, "Java me está gustando mucho");
        Publicacion p7 = crearPublicacion(7, "Arrancando el semestre");
        Publicacion p8 = crearPublicacion(8, "No entiendo nada de estructuras");
        crearPublicacion(9, "Buen día a todos");
        crearPublicacion(10, "Recién me registro");

        Publicacion p11 = crearPublicacion(1, "Segundo post de Ana");
        crearPublicacion(2, "Me costó este práctico");
        crearPublicacion(3, "Aguante Java");
        crearPublicacion(4, "Necesito café");
        crearPublicacion(5, "De vacaciones");
        crearPublicacion(6, "No compila");
        crearPublicacion(7, "Modo estudio");
        crearPublicacion(8, "Esto es difícil");
        crearPublicacion(9, "Buenas noches");
        crearPublicacion(10, "Primer día en la app");

        Publicacion p21 = crearPublicacion(1, "Java o Python?");
        Publicacion p22 = crearPublicacion(2, "Qué opinan del parcial?");
        Publicacion p23 = crearPublicacion(3, "Hay que meterle");
        crearPublicacion(4, "Cansado");
        crearPublicacion(5, "Último post del día");

            agregarComentario(p1.ObtenerId(), 2, "Buen post");
        agregarComentario(p1.ObtenerId(), 3, "Muy bueno");
        agregarComentario(p1.ObtenerId(), 4, "Me gusta");

        agregarComentario(p2.ObtenerId(), 1, "Coincido");
        agregarComentario(p2.ObtenerId(), 3, "Tal cual");

        agregarComentario(p3.ObtenerId(), 1, "Excelente");
        agregarComentario(p3.ObtenerId(), 2, "Lo mejor");
        agregarComentario(p3.ObtenerId(), 4, "Es verdad");
        agregarComentario(p3.ObtenerId(), 6, "Confirmo");

        agregarComentario(p4.ObtenerId(), 5, "Fuerza");
        agregarComentario(p4.ObtenerId(), 7, "Vamos arriba");

        agregarComentario(p6.ObtenerId(), 3, "A mí también");
        agregarComentario(p6.ObtenerId(), 8, "Buenísimo");

        agregarComentario(p7.ObtenerId(), 1, "Éxitos");
        agregarComentario(p7.ObtenerId(), 4, "Metale");

        agregarComentario(p8.ObtenerId(), 6, "Yo tampoco entiendo");
        agregarComentario(p8.ObtenerId(), 3, "Tranquila");

        agregarComentario(p11.ObtenerId(), 2, "Seguimos");
        agregarComentario(p11.ObtenerId(), 3, "Bien ahí");

        agregarComentario(p21.ObtenerId(), 6, "Java");
        agregarComentario(p21.ObtenerId(), 7, "Python");
        agregarComentario(p21.ObtenerId(), 8, "Java siempre");

        agregarComentario(p22.ObtenerId(), 9, "Complicado");
        agregarComentario(p22.ObtenerId(), 10, "Malísimo");

        agregarComentario(p23.ObtenerId(), 2, "Obvio");
        agregarComentario(p23.ObtenerId(), 4, "A meterle");
    }


    public static Publicacion[] top10PublicacionesMasComentadas() {

    int total = publicaciones.size();
    Publicacion[] arreglo = new Publicacion[total];

    int i = 0;
    for (Publicacion p : publicaciones.values()) {
        arreglo[i++] = p;
    }

    
    for (i = 0; i < total - 1; i++) {
        for (int j = i + 1; j < total; j++) {

            int cant1 = arreglo[i].ObtenerComentarios().cantidad();
            int cant2 = arreglo[j].ObtenerComentarios().cantidad();

            if (cant1 < cant2) {
                Publicacion aux = arreglo[i];
                arreglo[i] = arreglo[j];
                arreglo[j] = aux;
            }
        }
    }

  
    int limite = total < 10 ? total : 10;
    Publicacion[] top10 = new Publicacion[limite];

    for (i = 0; i < limite; i++) {
        top10[i] = arreglo[i];
    }

    return top10;
}

}


