package modelo;

public class Producto extends ReservaFoto implements Resumible{


    public static final String TIPO = "Producto";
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
        if (escala.equals("pequeña")) {
            if (edicion.equals("basica")) {
                valor = (getCantSesiones() * (2000));
            }
            if (edicion.equals("avanzada")) {
                valor = (getCantSesiones() * (2000 + 500));
            }
        }
        if (escala.equals("grande")) {
            if (edicion.equals("basica")) {
                valor = (getCantSesiones() * (3500));
            }
            if (edicion.equals("avanzada")) {
                valor = (getCantSesiones() * (3500 + 500));
            }
        }
        return valor;
    }

    @Override
    public String getTipo() {
        return TIPO;
    }

    @Override
    public String obtenerResumen() {
        return "Codigo: "+ getCodigo() + "\nDescripcion: "+ getDescripcion()
                + "\nCantidad de Sesiones: "+ getCantSesiones() + "\nEstado: "+ getEstado()
                + "\nReferencia Cliente: "+ getRefCliente()
                + "\nTipo: Producto \nEscala: "+ getEscala() + "\nEdicion: "+ getEdicion();
    }
}
