package uy.edu.obligatorio.services;

import uy.edu.obligatorio.models.Usuario;
import uy.edu.obligatorio.structures.GrafoUsuarios;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class UsuarioService {

    private static Map<Integer, Usuario> usuarios = new HashMap<>();
    private static int contador = 1;

    public static Usuario crearUsuario(String nombre, String correo, String genero, String nacionalidad) {

        Usuario nuevoUsuario = new Usuario(
            contador, 
            nombre, 
            correo, 
            genero, 
            nacionalidad
        );

        usuarios.put(nuevoUsuario.ObtenerId(), nuevoUsuario);
        GrafoUsuarios.agregarUsuario(nuevoUsuario.ObtenerId());  

        contador++;
        return nuevoUsuario;
    }

    

public static void cargarUsuariosIniciales() {

    crearUsuario("Ana", "ana@gmail.com", "F", "Uruguay");
    crearUsuario("Luis", "luis@gmail.com", "M", "Argentina");
    crearUsuario("Sofía", "sofia@gmail.com", "F", "Chile");
    crearUsuario("Martín", "martin@gmail.com", "M", "Uruguay");
    crearUsuario("Pedro", "pedro@gmail.com", "M", "Brasil");
    crearUsuario("Lucía", "lucia@gmail.com", "F", "Argentina");
    crearUsuario("Juan", "juan@gmail.com", "M", "Uruguay");
    crearUsuario("Valentina", "vale@gmail.com", "F", "Chile");
    crearUsuario("Diego", "diego@gmail.com", "M", "Paraguay");
    crearUsuario("Carla", "carla@gmail.com", "F", "Uruguay");

}


    public static void agregarUsuario(Usuario usuario) {
        usuarios.put(usuario.ObtenerId(), usuario);
        GrafoUsuarios.agregarUsuario(usuario.ObtenerId()); 
    }

    public static Usuario obtenerUsuario(int id) {
        return usuarios.get(id);
    }

    public static Map<Integer, Usuario> obtenerTodosUsuarios() {
        return usuarios;
    }

    public static void eliminarUsuario(int id) {
        usuarios.remove(id);
    }

    public static boolean existeCorreo(String correo) {
        for (Usuario usuario : usuarios.values()) {
            if (usuario.ObtenerCorreo() != null &&
                usuario.ObtenerCorreo().equalsIgnoreCase(correo)) {
                return true;
            }
        }
        return false;
    }

    public static void actualizarUsuario(Usuario usuario) {
        usuarios.put(usuario.ObtenerId(), usuario);
    }

    public static Usuario[] reporteUsuariosPorFecha(LocalDate desde, LocalDate hasta) {

            Map<Integer, Usuario> usuarios = obtenerTodosUsuarios();
            Usuario[] aux = new Usuario[usuarios.size()];
            int total = 0;

        for (Usuario u : usuarios.values()) {
            LocalDate fecha = u.ObtenerFechaRegistro();

            if ((fecha.isEqual(desde) || fecha.isAfter(desde)) &&
                (fecha.isEqual(hasta) || fecha.isBefore(hasta))) {

                aux[total++] = u;
            }
        }

        for (int i = 0; i < total - 1; i++) {
            for (int j = i + 1; j < total; j++) {
                if (aux[i].ObtenerFechaRegistro()
                        .isAfter(aux[j].ObtenerFechaRegistro())) {

                    Usuario temp = aux[i];
                    aux[i] = aux[j];
                    aux[j] = temp;
                }
            }
        }

        Usuario[] resultado = new Usuario[total];
        for (int i = 0; i < total; i++) {
            resultado[i] = aux[i];
        }

        return resultado;
    }

}
