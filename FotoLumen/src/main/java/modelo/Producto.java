package modelo;

public class Producto extends ReservaFoto implements Resumible{


    private String escala;
    private String edicion;

    public Producto(String codigo, String descripcion, int cantSesiones, String estado, String refCliente, String escala, String edicion) {
        super(codigo, descripcion, cantSesiones, estado, refCliente);
        this.escala = escala;
        this.edicion = edicion;
    }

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

    @Override
    public int calcularValor() {
        int valor = 0;
        if (escala == "pequeña") {
            if (edicion == "basica") {
                valor = (getCantSesiones() * (2000));
            }
            if (edicion == "avanzada") {
                valor = (getCantSesiones() * (2000 + 500));
            }
        }
        if (escala == "grande") {
            if (edicion == "basica") {
                valor = (getCantSesiones() * (3500));
            }
            if (edicion == "avanzada") {
                valor = (getCantSesiones() * (3500 + 500));
            }
        }
        return valor;
    }

    @Override
    public String obtenerResumen() {
        return "Codigo: "+ getCodigo() + "\nDescripcion: "+ getDescripcion()
                + "\nCantidad de Sesiones: "+ getCantSesiones() + "\nEstado: "+ getEstado()
                + "\nReferencia Cliente: "+ getRefCliente()
                + "\nTipo: Producto \nEscala: "+ getEscala() + "\nEdicion: "+ getEdicion();
    }
}
