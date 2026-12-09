
package repository;

import dao.ReservaDAO;
import dao.ClienteDAO;
import modelo.ReservaFoto;
import modelo.Retrato;
import modelo.Producto;
import modelo.Cliente;

import java.sql.SQLException;
import java.util.List;
import java.util.Locale;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class ReservaRepository {

    private final ReservaDAO dao;
    private final ClienteDAO clientes;

    // CONSTRUCTOR
    public ReservaRepository(ReservaDAO dao, ClienteDAO clientes) {
        this.dao = dao;
        this.clientes = clientes;
    }

    // REGISTRAR
    public boolean registrar(ReservaFoto reserva) throws SQLException {

        validar(reserva);

        if (dao.buscarPorCodigo(reserva.getCodigo()) != null) {
            throw new IllegalArgumentException(
                    "El código de reserva ya existe");
        }

        validarLimite(reserva.getRefCliente());

        reserva.setEstado("Pendiente");

        return dao.insertar(reserva);
    }

    // BUSCAR POR CODIGO
    public ReservaFoto buscarPorCodigo(String codigo)
            throws SQLException {

        validarCodigo(codigo);

        return dao.buscarPorCodigo(codigo);
    }

    // LISTAR
    public List<ReservaFoto> listar() throws SQLException {

        return dao.listar();
    }

    // ACTUALIZAR
    public boolean actualizar(String codigoOriginal, ReservaFoto reserva)
            throws SQLException {

        validarCodigo(codigoOriginal);
        validar(reserva);
        validarEstado(reserva.getEstado());

        if (!codigoOriginal.equals(reserva.getCodigo())) {
            throw new IllegalArgumentException(
                    "El codigo no puede modificarse");
        }

        ReservaFoto anterior = dao.buscarPorCodigo(codigoOriginal);

        if (anterior == null) {
            return false;
        }

        if (!anterior.getRefCliente().equals(reserva.getRefCliente())) {
            validarLimite(reserva.getRefCliente());
        }

        return dao.actualizar(reserva);
    }

    // ELIMINAR
    public boolean eliminar(String codigo) throws SQLException {

        validarCodigo(codigo);

        return dao.eliminar(codigo);
    }

    // CONTAR RESERVAS POR CLIENTE
    public int contarPorCliente(String codigoCliente)
            throws SQLException {

        if (codigoCliente == null ||
                !codigoCliente.matches("ENT-[0-9]{4}")) {

            throw new IllegalArgumentException(
                    "Codigo de cliente inválido");
        }

        return dao.contarPorCliente(codigoCliente);
    }

    // BÚSQUEDA POR TEXTO (RF3)
    public List<ReservaFoto> buscar(String filtro)
            throws SQLException {

        if (filtro == null || filtro.isBlank()) {
            return listar();
        }

        String texto = filtro.trim().toLowerCase(Locale.ROOT);

        Map<String, String> nombres = new HashMap<>();

        for (Cliente cliente : clientes.listar()) {
            nombres.put(cliente.getCodigo(), cliente.getNombre());
        }

        List<ReservaFoto> resultado = new ArrayList<>();

        for (ReservaFoto reserva : listar()) {

            String nombre = nombres.getOrDefault(
                    reserva.getRefCliente(), "");

            if (reserva.getCodigo()
                    .toLowerCase(Locale.ROOT).contains(texto)
                    ||
                    nombre.toLowerCase(Locale.ROOT).contains(texto)) {

                resultado.add(reserva);
            }
        }

        return resultado;
    }

    // SOBRECARGA: BUSCAR POR CLIENTE
    public List<ReservaFoto> buscar(Cliente cliente)
            throws SQLException {

        if (cliente == null) {
            throw new IllegalArgumentException(
                    "Cliente obligatorio");
        }

        return listar().stream()
                .filter(r -> cliente.getCodigo()
                        .equals(r.getRefCliente()))
                .toList();
    }

    // VALIDACION R2: MAXIMO CINCO RESERVAS
    private void validarLimite(String codigoCliente)
            throws SQLException {

        if (contarPorCliente(codigoCliente) >= 5) {

            throw new IllegalArgumentException(
                    "El cliente ya tiene cinco reservas");
        }
    }

    // VALIDAR CODIGO
    private void validarCodigo(String codigo) {

        if (codigo == null ||
                !codigo.matches("FOT-[0-9]{4}")) {

            throw new IllegalArgumentException(
                    "Codigo inválido. Use FOT-0001");
        }
    }

    // VALIDAR ESTADO
    private void validarEstado(String estado) {

        if (!"Pendiente".equals(estado) &&
                !"En proceso".equals(estado) &&
                !"Finalizada".equals(estado)) {

            throw new IllegalArgumentException(
                    "Estado inválido");
        }
    }

    // VALIDAR ATRIBUTOS Y CLIENTE
    private void validar(ReservaFoto reserva)
            throws SQLException {

        if (reserva == null) {

            throw new IllegalArgumentException(
                    "La reserva es obligatoria");
        }

        validarCodigo(reserva.getCodigo());

        // VALIDAR DESCRIPCIÓN
        if (reserva.getDescripcion() == null ||
                reserva.getDescripcion().isBlank()) {

            throw new IllegalArgumentException(
                    "La descripción es obligatoria");
        }

        // VALIDAR SESIONES
        if (reserva.getCantSesiones() < 1 ||
                reserva.getCantSesiones() > 100) {

            throw new IllegalArgumentException(
                    "Las sesiones deben estar entre 1 y 100");
        }

        // VALIDAR CLIENTE
        String cliente = reserva.getRefCliente();

        if (cliente == null ||
                !cliente.matches("ENT-[0-9]{4}") ||
                clientes.buscarPorCodigo(cliente) == null) {

            throw new IllegalArgumentException(
                    "El cliente no existe o su código es inválido");
        }

        // VALIDAR RETRATO
        if (reserva instanceof Retrato r) {

            if (r.getPersonas() < 1 || r.getPersonas() > 500) {

                throw new IllegalArgumentException(
                        "Las personas deben estar entre 1 y 500");
            }

            if (!"simple".equals(r.getFondo()) &&
                    !"especial".equals(r.getFondo())) {

                throw new IllegalArgumentException(
                        "Fondo inválido");
            }

            // VALIDAR PRODUCTO
        } else if (reserva instanceof Producto p) {

            if (!"pequeña".equals(p.getEscala()) &&
                    !"grande".equals(p.getEscala())) {

                throw new IllegalArgumentException(
                        "Escala inválida");
            }

            if (!"basica".equals(p.getEdicion()) &&
                    !"avanzada".equals(p.getEdicion())) {

                throw new IllegalArgumentException(
                        "Edición inválida");
            }

        } else {

            throw new IllegalArgumentException(
                    "Tipo de reserva inválido");
        }
    }
}
