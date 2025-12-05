package uy.edu.obligatorio.controllers;

import java.util.Map;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.FormParam;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import uy.edu.obligatorio.services.UsuarioService;
import uy.edu.obligatorio.structures.NodoComentario;
import uy.edu.obligatorio.services.PublicacionesService;
import uy.edu.obligatorio.models.Comentario;
import uy.edu.obligatorio.models.Publicacion;

@Path("/publicaciones")
public class PublicacionesController {

@POST
@Consumes(MediaType.APPLICATION_FORM_URLENCODED)
public Response crear(
        @FormParam("idUsuario") int idUsuario,
        @FormParam("contenido") String contenido) {

    if (UsuarioService.obtenerUsuario(idUsuario) == null) {
        return Response.status(404)
                .entity("El usuario no existe.")
                .build();
    }

    if (contenido == null || contenido.trim().isEmpty()) {
        return Response.status(400)
                .entity("El contenido no puede estar vacío.")
                .build();
    }

    Publicacion publicacion = PublicacionesService.crearPublicacion(idUsuario, contenido);

    return Response.status(Response.Status.CREATED)
            .entity("Publicación creada con ID: " + publicacion.ObtenerId())
            .build();
}

    @POST
    @Path("/{idPublicacion}/comentarios")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    public Response agregarComentario(@jakarta.ws.rs.PathParam("idPublicacion") int idPublicacion,
                                 @FormParam("idUsuario") int idUsuario,
                                 @FormParam("texto") String texto) {

        if (UsuarioService.obtenerUsuario(idUsuario) == null) {
            return Response.status(404)
                    .entity("El usuario no existe.")
                    .build();
        }

        if (texto == null || texto.trim().isEmpty()) {
            return Response.status(400)
                    .entity("El texto del comentario no puede estar vacío.")
                    .build();
        }

        boolean exito = PublicacionesService.agregarComentario(idPublicacion, idUsuario, texto);

        if (!exito) {
            return Response.status(404)
                    .entity("La publicación no existe.")
                    .build();
        }

        return Response.status(Response.Status.CREATED)
                .entity("Comentario agregado exitosamente.")
                .build();
    }

    @GET
    public Response obtenerTodasPublicaciones() {

        Map<Integer, Publicacion> publicaciones = PublicacionesService.obtenerTodas();

        if (publicaciones.isEmpty()) {
            return Response.status(404)
                    .entity("No hay publicaciones disponibles.")
                    .build();
        }

        String res = "";

        for (Publicacion p : publicaciones.values()) {

            res += "ID: " + p.ObtenerId() + "\n";
            res += "Usuario: " + p.ObtenerIdUsuario() + "\n";
            res += "Texto: " + p.ObtenerContenido() + "\n";
            res += "Comentarios:\n";

            NodoComentario actual = p.ObtenerComentarios().obtenerCabeza();

            if (actual == null) {
                res += " (sin comentarios)\n";
            } else {
                while (actual != null) {
                    Comentario comentario = PublicacionesService.obtenerComentario(actual.idComentario);
                    if (comentario != null) {
                        res += " - " + comentario.ObtenerTexto() + "\n";
                    }
                    actual = actual.siguiente;
                }
            }

            res += "\n";
        }

        return Response.ok(res).build();
    }

}
