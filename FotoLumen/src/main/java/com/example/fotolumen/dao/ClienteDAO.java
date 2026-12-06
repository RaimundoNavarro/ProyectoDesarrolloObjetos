package com.example.fotolumen.dao;

import modelo.Cliente;
import java.sql.SQLException;
import java.util.List;

public interface ClienteDAO {

    boolean insertar(Cliente cliente) throws SQLException;

    Cliente buscarPorCodigo(String codigo) throws SQLException;

    List<Cliente> listar() throws SQLException;
}