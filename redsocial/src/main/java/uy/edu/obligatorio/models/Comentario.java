package uy.edu.obligatorio.models;


public class Comentario {

    private int id;
    private int idUsuario;
    private String texto;
    
    public Comentario(int id, int idUsuario, String texto) {
        this.id = id;
        this.idUsuario = idUsuario;
        this.texto = texto;
    }

    public int ObtenerId() {
        return id;
    }

    public int ObtenerIdUsuario() {
        return idUsuario;
    }

    public String ObtenerTexto() {
        return texto;
    }

}
