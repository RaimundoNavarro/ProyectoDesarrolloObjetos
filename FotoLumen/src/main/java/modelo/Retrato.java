package modelo;

public class Retrato extends ReservaFoto {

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
    public void calcularValor() {
        // Falta completar este metodo
    }
}
