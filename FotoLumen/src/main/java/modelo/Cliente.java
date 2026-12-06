package modelo;

public class Cliente {
    private final String codigo;
    private String nombre;
    private String correo;

    public Cliente(String codigo, String nombre, String correo) {
        if (codigo == null || !codigo.matches("ENT-[0-9]{4}")) {
            throw new IllegalArgumentException(
                    "Código de cliente inválido. Use ENT-0001");
        }

        this.codigo = codigo;
        setNombre(nombre);
        setCorreo(correo);
    }



    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Nombre inválido");
        }
        this.nombre = nombre.trim();
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        if (correo == null || correo.isBlank()) {
            throw new IllegalArgumentException("El correo es obligatorio");
        }

        correo = correo.trim();

        if (!correo.matches("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}")) {
            throw new IllegalArgumentException("Formato de correo invalido");
        }

        this.correo = correo;
    }
}
