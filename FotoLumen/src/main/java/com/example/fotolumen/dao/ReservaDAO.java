package com.example.fotolumen.dao;

import modelo.ReservaFoto;
import java.sql.SQLException;
import java.util.List;

public interface ReservaDAO {

    boolean insertar(ReservaFoto reserva)
        throws SQLException;

    ReservaFoto buscarPorCodigo(String codigo)
        throws SQLException;

    List<ReservaFoto> listar()
        throws SQLException;

    boolean actualizar(ReservaFoto resserva)
        throws SQLException;

    boolean eliminar(String codigo)
            throws SQLException;

    int contarPorCliente(String codigoCliente)
        throws SQLException;

}
