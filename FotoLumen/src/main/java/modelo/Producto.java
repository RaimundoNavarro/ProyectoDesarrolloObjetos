package modelo;

public class Producto {
public class Producto extends ReservaFoto implements Resumible{
    private String escala;
    private String edicion;

    public String getEdicion() {
        return edicion;
    }

    public void setEdicion(String edicion) {
        this.edicion = edicion;
    }

    public String getEscala() {
        return escala;
    }

    public void setEscala(String escala) {
        this.escala = escala;
    }
}
