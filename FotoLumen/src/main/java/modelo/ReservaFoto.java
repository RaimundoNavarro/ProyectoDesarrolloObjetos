package modelo;

public abstract class ReservaFoto {

    private String codigo;
    private String descripcion;
    private int cantSesiones;
    private String estado;
    private String refCliente;

    public ReservaFoto(String codigo, String descripcion, int cantSesiones, String estado, String refCliente) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.cantSesiones = cantSesiones;
        this.estado = estado;
        this.refCliente = refCliente;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getCantSesiones() {
        return cantSesiones;
    }

    public void setCantSesiones(int cantSesiones) {
        this.cantSesiones = cantSesiones;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getRefCliente() {
        return refCliente;
    }

    public void setRefCliente(String refCliente) {
        this.refCliente = refCliente;
    }

    // Metodo toString no usado

//    @Override
//    public String toString() {
//        return "ReservaFoto{" +
//                "codigo='" + codigo + '\'' +
//                ", descripcion='" + descripcion + '\'' +
//                ", cantSesiones=" + cantSesiones +
//                ", estado='" + estado + '\'' +
//                ", refCliente='" + refCliente + '\'' +
//                '}';
//    }

    // Metodo Abstracto
    public abstract int calcularValor();

    public abstract String getTipo();
}
