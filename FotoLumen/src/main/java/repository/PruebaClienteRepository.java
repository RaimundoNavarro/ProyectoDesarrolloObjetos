package repository;

import dao.ClienteDAO;
import dao.ClienteDAOMySQL;
import modelo.Cliente;

import java.sql.SQLException;

public class PruebaClienteRepository {
    public static void main(String[] args) throws SQLException {

        ClienteDAO dao = new ClienteDAOMySQL();
        ClienteRepository repository = new ClienteRepository(dao);

        probar(repository);

    }

    public static void probar(ClienteRepository repository) throws SQLException {

        String codigo = "9998";

        //REGISTRAR
        if (repository.buscarPorCodigo(codigo) == null) {

            Cliente cliente = new Cliente(
                    codigo, "Cliente de prueba", "prueba.example.com"
            );

            if (!repository.registrar(cliente)) {
                throw new IllegalArgumentException(
                        "No se registro el cliente");
            }

            System.out.println("Registrar: OK");

        } else {
            System.out.println("Codigo existente: Registro omitido");
        }

        //BUSCAR
        Cliente cliente = repository.buscarPorCodigo(codigo);

        if (cliente == null || !codigo.equals(cliente.getCodigo())) {
            throw new IllegalArgumentException("No se recupero el cliente");
        }

        //LISTAR
        if (repository.listar().stream().noneMatch(c -> codigo.equals(c.getCodigo()))) {
            throw new IllegalArgumentException("Cliente ausente del listado");
        }
        System.out.println("Listar: OK");

        //DUPLICADOS
        try {
            repository.registrar(cliente);

            throw new IllegalArgumentException("Se permitio un clinete duplicado");
        } catch (IllegalArgumentException e) {
            System.out.println("Dublicados: OK");
        }
    }
}
