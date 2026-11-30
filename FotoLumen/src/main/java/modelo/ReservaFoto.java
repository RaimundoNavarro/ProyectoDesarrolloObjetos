package modelo;

public abstract class ReservaFoto {

    private String codigo;
    private String descripcion;
    private int cantSesiones;
    private String estado;
    private String refCliente;

    // Metodo Abstracto
    public abstract void calcularValor();
}
