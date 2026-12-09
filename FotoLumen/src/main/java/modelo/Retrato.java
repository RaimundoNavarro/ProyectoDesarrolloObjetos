package modelo;

public class Retrato extends ReservaFoto implements Resumible {

    public static final String TIPO = "Retrato";
    private int personas;
    private String fondo;

    public Retrato(String codigo, String descripcion, int cantSesiones, String estado, String refCliente, int personas, String fondo) {
        super(codigo, descripcion, cantSesiones, estado, refCliente);
        this.personas = personas;
        this.fondo = fondo;
    }

    public int getPersonas() {
        return personas;
    }

    public void setPersonas(int personas) {
        this.personas = personas;
    }

    public String getFondo() {
        return fondo;
    }

    public void setFondo(String fondo) {
        this.fondo = fondo;
    }

    //Metodo toString no usado

//    @Override
//    public String toString() {
//        return "Retrato{" +
//                "personas=" + personas +
//                ", fondo='" + fondo + '\'' +
//                '}';
//    }

    @Override
    public int calcularValor() {
        int valor = 0;
        if (fondo.equals("simple")) {
            valor = (getCantSesiones() * getPersonas() * 50);
        }
        if (fondo.equals("especial")) {
            valor = (getCantSesiones() * getPersonas() * 150);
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
                + "\nTipo: Retrato \nPersonas: "+ getPersonas() + "\nFondo: "+ getFondo();
    }
}
