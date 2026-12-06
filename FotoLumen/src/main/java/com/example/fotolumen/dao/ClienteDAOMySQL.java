package com.example.fotolumen.dao;

import com.example.fotolumen.database.ConexionMySQL;
import modelo.Cliente;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAOMySQL implements ClienteDAO {

    @Override
    public boolean insertar(Cliente cliente)
            throws SQLException {

        String sql = """
                INSERT INTO cliente (codigo, nombre, correo)
                VALUES (?, ?, ?)
                """;

        try (Connection con = ConexionMySQL.abrir();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, cliente.getCodigo());
            ps.setString(2, cliente.getNombre());
            ps.setString(3, cliente.getCorreo());

            return ps.executeUpdate() == 1;
        }
    }

    @Override
    public Cliente buscarPorCodigo(String codigo)
            throws SQLException {

        String sql = """
                SELECT codigo, nombre, correo
                FROM cliente
                WHERE codigo = ?
                """;

        try (Connection con = ConexionMySQL.abrir();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, codigo);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapear(rs);
                }

                return null;
            }
        }
    }

    @Override
    public List<Cliente> listar()
            throws SQLException {

        List<Cliente> clientes = new ArrayList<>();

        String sql = """
                SELECT codigo, nombre, correo
                FROM cliente
                ORDER BY codigo
                """;

        try (Connection con = ConexionMySQL.abrir();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                clientes.add(mapear(rs));
            }
        }

        return clientes;
    }

    private Cliente mapear(ResultSet rs)
            throws SQLException {

        return new Cliente(
                rs.getString("codigo"),
                rs.getString("nombre"),
                rs.getString("correo")
        );
    }
}