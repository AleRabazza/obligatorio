package uy.edu.obligatorio.controllers;

import uy.edu.obligatorio.services.UsuarioService;
import uy.edu.obligatorio.structures.GrafoUsuarios;
import uy.edu.obligatorio.structures.Lista;
import uy.edu.obligatorio.structures.NodoId;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.FormParam;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.PATCH;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import uy.edu.obligatorio.models.Usuario;
import java.util.Map;

@Path("/usuarios")
public class UsuarioController {

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String prueba() {
        return "API de Usuarios funcionando";
    }

    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    @Produces(MediaType.TEXT_PLAIN)
    public Response crearUsuario(
            @FormParam("nombre") String nombre,
            @FormParam("correo") String correo,
            @FormParam("genero") String genero,
            @FormParam("nacionalidad") String nacionalidad
    ) {
        if (nombre == null || correo == null || genero == null || nacionalidad == null) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Faltan datos obligatorios.")
                    .build();
        }

        if (UsuarioService.existeCorreo(correo)) {
            return Response.status(Response.Status.CONFLICT)
                    .entity("El correo ya está registrado.")
                    .build();
        }

        Usuario usuario = UsuarioService.crearUsuario(nombre, correo, genero, nacionalidad);
        return Response.status(Response.Status.CREATED)
                .entity("Usuario creado con ID: " + usuario.ObtenerId())
                .build();
    }

    @GET
    @Path("/{id}")
    @Produces(MediaType.TEXT_PLAIN)
    public Response obtenerUsuarioPorId(@PathParam("id") int id) {

        Usuario usuario = UsuarioService.obtenerUsuario(id);

        if (usuario == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Usuario no encontrado.")
                    .build();
        }

        String detalles = "";
        detalles += "ID: " + usuario.ObtenerId() + "\n";
        detalles += "Nombre: " + usuario.ObtenerNombre() + "\n";
        detalles += "Correo: " + usuario.ObtenerCorreo() + "\n";
        detalles += "Género: " + usuario.ObtenerGenero() + "\n";
        detalles += "Nacionalidad: " + usuario.ObtenerNacionalidad() + "\n";
        detalles += "Fecha de Registro: " + usuario.ObtenerFechaRegistro() + "\n";

        return Response.ok(detalles).build();
    }

    @GET
    @Path("/todos")
    @Produces(MediaType.TEXT_PLAIN)
    public Response obtenerTodosUsuarios() {

        Map<Integer, Usuario> usuarios = UsuarioService.obtenerTodosUsuarios();

        if (usuarios.isEmpty()) {
            return Response.ok("No hay usuarios registrados.").build();
        }

        String respuesta = "Usuarios registrados:\n";

        for (Usuario u : usuarios.values()) {
            respuesta += "ID: " + u.ObtenerId() +
                         " - " + u.ObtenerNombre() + "\n";
        }

        return Response.ok(respuesta).build();
    }

    

    @DELETE
    @Path("/{id}")
    @Produces(MediaType.TEXT_PLAIN)
    public Response eliminarUsuario(@PathParam("id") int id) {

        Usuario usuario = UsuarioService.obtenerUsuario(id);

        if (usuario == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Usuario no encontrado.")
                    .build();
        }

        UsuarioService.eliminarUsuario(id);
        return Response.ok("Usuario eliminado.").build();
    }

    
    @PATCH
    @Path("/{id}")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    @Produces(MediaType.TEXT_PLAIN)
    public Response actualizarUsuario(
            @PathParam("id") int id,
            @FormParam("nombre") String nombre,
            @FormParam("correo") String correo,
            @FormParam("genero") String genero,
            @FormParam("nacionalidad") String nacionalidad
    ) {

        Usuario usuario = UsuarioService.obtenerUsuario(id);

        if (usuario == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Usuario no encontrado.")
                    .build();
        }

        if (correo != null && !correo.equalsIgnoreCase(usuario.ObtenerCorreo())) {
            if (UsuarioService.existeCorreo(correo)) {
                return Response.status(Response.Status.CONFLICT)
                        .entity("Correo ya está en uso.")
                        .build();
            }
        }

        if (nombre != null) usuario.actualizarNombre(nombre);
        if (correo != null) usuario.actualizarCorreo(correo);
        if (genero != null) usuario.actualizarGenero(genero);
        if (nacionalidad != null) usuario.actualizarNacionalidad(nacionalidad);

        UsuarioService.actualizarUsuario(usuario);
        return Response.ok("Usuario actualizado.").build();
    }

    @POST
    @Path("/{idSeguidor}/seguir/{idSeguido}")
    @Produces(MediaType.TEXT_PLAIN)
    public Response seguirUsuario(@PathParam("idSeguidor") int idSeguidor,
                                  @PathParam("idSeguido") int idSeguido) {

        if (UsuarioService.obtenerUsuario(idSeguidor) == null ||
            UsuarioService.obtenerUsuario(idSeguido) == null) {

            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Uno o ambos usuarios no existen.")
                    .build();
        }

        if (idSeguidor == idSeguido) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("No puede seguirse a sí mismo.")
                    .build();
        }

        if (GrafoUsuarios.yaSigue(idSeguidor, idSeguido)) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Ya estaba siguiendo.")
                    .build();
        }

        GrafoUsuarios.seguirUsuario(idSeguidor, idSeguido);
        return Response.ok("Ahora sigue al usuario.").build();
    }

    

    @DELETE
    @Path("/{idSeguidor}/dejarDeSeguir/{idSeguido}")
    @Produces(MediaType.TEXT_PLAIN)
    public Response dejarDeSeguir(@PathParam("idSeguidor") int idSeguidor,
                                  @PathParam("idSeguido") int idSeguido) {

        if (UsuarioService.obtenerUsuario(idSeguidor) == null ||
            UsuarioService.obtenerUsuario(idSeguido) == null) {

            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Uno o ambos usuarios no existen.")
                    .build();
        }

        if (!GrafoUsuarios.yaSigue(idSeguidor, idSeguido)) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("No lo estaba siguiendo.")
                    .build();
        }

        GrafoUsuarios.dejarDeSeguir(idSeguidor, idSeguido);
        return Response.ok("Dejó de seguir al usuario.").build();
    }


    @GET
    @Path("/{id}/seguidos")
    @Produces(MediaType.TEXT_PLAIN)
    public Response obtenerSeguidos(@PathParam("id") int idUsuario) {

        if (UsuarioService.obtenerUsuario(idUsuario) == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Usuario no existe.")
                    .build();
        }

        Lista seguidos = GrafoUsuarios.obtenerSeguidos(idUsuario);

        if (seguidos.estaVacia()) {
            return Response.ok("No sigue a nadie.").build();
        }

        NodoId actual = seguidos.obtenerCabeza();
        String respuesta = "Sigue a:\n";

        while (actual != null) {
            respuesta += "ID: " + actual.id + "\n";
            actual = actual.siguiente;
        }

        return Response.ok(respuesta).build();
    }

    

    @GET
    @Path("/{id}/seguidores")
    @Produces(MediaType.TEXT_PLAIN)
    public Response obtenerSeguidores(@PathParam("id") int idUsuario) {

        if (UsuarioService.obtenerUsuario(idUsuario) == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Usuario no existe.")
                    .build();
        }

        Lista seguidores = GrafoUsuarios.obtenerSeguidores(idUsuario);

        if (seguidores.estaVacia()) {
            return Response.ok("No tiene seguidores.").build();
        }

        NodoId actual = seguidores.obtenerCabeza();
        String respuesta = "Lo siguen:\n";

        while (actual != null) {
            respuesta += "ID: " + actual.id + "\n";
            actual = actual.siguiente;
        }

        return Response.ok(respuesta).build();
    }

   

    @GET
    @Path("/{id}/sugeridos")
    @Produces(MediaType.TEXT_PLAIN)
    public Response sugerirUsuarios(@PathParam("id") int idUsuario) {

        if (UsuarioService.obtenerUsuario(idUsuario) == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Usuario no existe.")
                    .build();
        }

        Lista sugeridos = GrafoUsuarios.sugerirUsuarios(idUsuario);

        if (sugeridos.estaVacia()) {
            return Response.ok("No hay sugerencias.").build();
        }

        NodoId actual = sugeridos.obtenerCabeza();
        String respuesta = "Sugerencias:\n";

        while (actual != null) {
            Usuario usuario = UsuarioService.obtenerUsuario(actual.id);
            if (usuario != null) {
                respuesta += "ID: " + usuario.ObtenerId() +
                             " - " + usuario.ObtenerNombre() + "\n";
            }
            actual = actual.siguiente;
        }

        return Response.ok(respuesta).build();
    }

  

    @GET
    @Path("/{id1}/enComun/{id2}")
    @Produces(MediaType.TEXT_PLAIN)
    public Response amigosEnComun(@PathParam("id1") int id1,
                                @PathParam("id2") int id2) {

        if (UsuarioService.obtenerUsuario(id1) == null ||
            UsuarioService.obtenerUsuario(id2) == null) {

            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Uno o ambos usuarios no existen.")
                    .build();
        }
        if(id1 == id2){
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Los IDs deben ser diferentes, no podes buscar amigos en comun contigo mismo.")
                    .build();
        }
        Lista comunes = GrafoUsuarios.amigosEnComun(id1, id2);

        if (comunes.estaVacia()) {
            return Response.ok("No tienen amigos en común.").build();
        }

        NodoId actual = comunes.obtenerCabeza();
        String respuesta = "Amigos en común:\n";

        while (actual != null) {
            Usuario u = UsuarioService.obtenerUsuario(actual.id);
            respuesta += "ID: " + u.ObtenerId() + " - " + u.ObtenerNombre() + "\n";
            actual = actual.siguiente;
        }

        return Response.ok(respuesta).build();
    }


}

