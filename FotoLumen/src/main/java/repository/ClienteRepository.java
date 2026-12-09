package repository;

import dao.ClienteDAO;
import modelo.Cliente;
import java.sql.SQLException;
import java.util.List;

public class ClienteRepository {

    private final ClienteDAO dao;

    public ClienteRepository(ClienteDAO dao) {
        this.dao = dao;
    }

    public boolean registrar(Cliente cliente) throws SQLException{

        if (cliente == null) {
            throw new IllegalArgumentException("El cliente es obligatorio");

        }

        if (dao.buscarPorCodigo(cliente.getCodigo()) != null) {
            throw new IllegalArgumentException("El codigo del cliente ya existe");
        }
        return dao.insertar(cliente);

    }


    public Cliente buscarPorCodigo(String codigo) throws SQLException {

        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException(
                    "El código es obligatorio");
        }

        return dao.buscarPorCodigo(codigo.trim());
    }

    public List<Cliente> listar() throws SQLException {
        return dao.listar();
    }

}
