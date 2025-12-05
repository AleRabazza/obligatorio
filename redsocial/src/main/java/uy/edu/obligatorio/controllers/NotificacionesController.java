package uy.edu.obligatorio.controllers;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.core.Response;
import uy.edu.obligatorio.models.Usuario;
import uy.edu.obligatorio.services.UsuarioService;
import uy.edu.obligatorio.structures.ColaNotificaciones;
import uy.edu.obligatorio.structures.NodoNotificacion;

@Path("/notificaciones")
public class NotificacionesController {

    @GET
    @Path("/{idUsuario}")
    public Response obtenerNotificaciones(@PathParam("idUsuario") int idUsuario) {

        Usuario usuario = UsuarioService.obtenerUsuario(idUsuario);
        if (usuario == null) {
            return Response.status(404)
                    .entity("El usuario no existe.")
                    .build();
        }

        ColaNotificaciones cola = usuario.ObtenerNotificaciones();

        if (cola.estaVacia()) {
            return Response.ok("No tenés notificaciones.").build();
        }

        String res = "Notificaciones:\n";
        NodoNotificacion actual = cola.obtenerPrimero();

        while (actual != null) {
            res += "- " + actual.notificacion.ObtenerMensaje() + "\n";
            actual = actual.siguiente;
        }

        return Response.ok(res).build();
    }
}
