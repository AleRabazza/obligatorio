package uy.edu.obligatorio.controllers;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import uy.edu.obligatorio.models.Publicacion;
import uy.edu.obligatorio.models.Usuario;
import uy.edu.obligatorio.services.PublicacionesService;
import uy.edu.obligatorio.services.UsuarioService;

@Path("/reportes")
public class ReportesController {

    @GET
    @Path("/usuariosPorGeneroYNacionalidad")
    @Produces(MediaType.TEXT_PLAIN)
    public Response resumenUsuarios() {

        Map<Integer, Usuario> usuarios = UsuarioService.obtenerTodosUsuarios();

        if (usuarios.isEmpty()) {
            return Response.ok("No hay usuarios registrados.").build();
        }

        // CONTADORES
        HashMap<String, Integer> porGenero = new HashMap<>();
        HashMap<String, Integer> porNacionalidad = new HashMap<>();

        // CONTAR
        for (Usuario u : usuarios.values()) {

            String genero = u.ObtenerGenero();
            String nacionalidad = u.ObtenerNacionalidad();

            // Genero
            if (!porGenero.containsKey(genero)) {
                porGenero.put(genero, 1);
            } else {
                porGenero.put(genero, porGenero.get(genero) + 1);
            }

            // Nacionalidad
            if (!porNacionalidad.containsKey(nacionalidad)) {
                porNacionalidad.put(nacionalidad, 1);
            } else {
                porNacionalidad.put(nacionalidad, porNacionalidad.get(nacionalidad) + 1);
            }
        }

        // ARMAR RESPUESTA
        String respuesta = "RESUMEN DE USUARIOS\n\n";

        respuesta += "Por género:\n";
        for (String genero : porGenero.keySet()) {
            respuesta += genero + ": " + porGenero.get(genero) + "\n";
        }

        respuesta += "\nPor nacionalidad:\n";
        for (String nac : porNacionalidad.keySet()) {
            respuesta += nac + ": " + porNacionalidad.get(nac) + "\n";
        }

        return Response.ok(respuesta).build();
    }

    @GET
    @Path("/reportePorFecha")
    @Produces(MediaType.TEXT_PLAIN)
    public Response reporteUsuarios(
            @QueryParam("desde") String desdeStr,
            @QueryParam("hasta") String hastaStr) {

        if (desdeStr == null || hastaStr == null) {
            return Response.status(400)
                    .entity("Debe pasar desde y hasta (YYYY-MM-DD).")
                    .build();
        }

        LocalDate desde;
        LocalDate hasta;

        try {
            desde = LocalDate.parse(desdeStr);
            hasta = LocalDate.parse(hastaStr);
        } catch (Exception e) {
            return Response.status(400)
                    .entity("Formato inválido. Use YYYY-MM-DD.")
                    .build();
        }

        // ✅ CONTROL DE RANGO INVÁLIDO
        if (desde.isAfter(hasta)) {
            return Response.status(400)
                    .entity("La fecha DESDE no puede ser mayor que HASTA.")
                    .build();
        }

        Usuario[] resultado = UsuarioService.reporteUsuariosPorFecha(desde, hasta);

        if (resultado.length == 0) {
            return Response.ok("No hay usuarios en ese período").build();
        }

        String res = "Usuarios registrados:\n\n";

        for (Usuario u : resultado) {
            res += u.ObtenerNombre() + " - " + u.ObtenerFechaRegistro() + "\n";
        }

        res += "\nTotal: " + resultado.length;

        return Response.ok(res).build();
    }

    @GET
    @Path("/top10")
    @Produces(MediaType.TEXT_PLAIN)
    public Response top10Publicaciones() {

        Publicacion[] top = PublicacionesService.top10PublicacionesMasComentadas();

        if (top.length == 0) {
            return Response.ok("No hay publicaciones registradas.").build();
        }

        String respuesta = "TOP 10 PUBLICACIONES MÁS COMENTADAS\n\n";

        for (int i = 0; i < top.length; i++) {

            Publicacion p = top[i];
            int cantidad = p.ObtenerComentarios().cantidad();

            respuesta += (i + 1) + ") ";
            respuesta += "ID: " + p.ObtenerId();
            respuesta += " | Usuario: " + p.ObtenerIdUsuario();
            respuesta += " | Comentarios: " + cantidad + "\n";
            respuesta += "   \"" + p.ObtenerContenido() + "\"\n\n";
        }

        return Response.ok(respuesta).build();
    }

    
}
