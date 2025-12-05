package uy.edu.obligatorio;

import org.glassfish.grizzly.http.server.HttpServer;
import org.glassfish.jersey.grizzly2.httpserver.GrizzlyHttpServerFactory;
import org.glassfish.jersey.server.ResourceConfig;
import uy.edu.obligatorio.structures.GrafoUsuarios;
import uy.edu.obligatorio.services.PublicacionesService;

import uy.edu.obligatorio.services.UsuarioService;


import java.net.URI;

public class ServidorAplicacion {

    public static final String BASE_URL = "http://localhost:8080/api/";

    public static void main(String[] args) {
        ResourceConfig configuracion = new ResourceConfig().packages("uy.edu.obligatorio.controllers");
        
        UsuarioService.cargarUsuariosIniciales();
        GrafoUsuarios.cargarRelacionesIniciales();
        PublicacionesService.cargarPublicacionesIniciales();
       

        HttpServer servidor = GrizzlyHttpServerFactory.createHttpServer(
                URI.create(BASE_URL), configuracion
        );

        System.out.println("Servidor iniciado en: " + BASE_URL);
        System.out.println("Presione ENTER para detener el servidor...");

        try {
            System.in.read();
            servidor.shutdown();
        } catch (Exception error) {
            error.printStackTrace();
        }
    }
}
