package com.example.fotolumen.dao;

import com.example.fotolumen.database.ConexionMySQL;
import modelo.ReservaFoto;
import modelo.Retrato;
import modelo.Producto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReservaDAOMySQL implements ReservaDAO{


    public void cargarParametros(
            PreparedStatement ps, ReservaFoto reserva)
        throws SQLException{

        ps.setString(1, reserva.getDescripcion());
        ps.setInt(2, reserva.getCantSesiones());
        ps.setString(3, reserva.getEstado());
        ps.setString(4, reserva.getRefCliente());

        if (reserva instanceof Retrato retrato) {

            ps.setString(5, "Retrato");
            ps.setInt(6, retrato.getPersonas());
            ps.setString(7, retrato.getFondo());
            ps.setNull(8, Types.VARCHAR);
            ps.setNull(9, Types.VARCHAR);

        } else if (reserva instanceof Producto producto) {

            ps.setString(5, "Producto");
            ps.setNull(6, Types.INTEGER);
            ps.setNull(7, Types.VARCHAR);
            ps.setString(8, producto.getEscala());
            ps.setString(9, producto.getEdicion());

        } else {

            throw new IllegalArgumentException(
                    "Tipo de reserva no soportado");
        }

        ps.setString(10, reserva.getCodigo());
    }

    private ReservaFoto mapear(ResultSet rs)
        throws SQLException{

        String codigo = rs.getString("codigo");
        String descripcion = rs.getString("descripcion");
        int sesiones = rs.getInt("cant_sesiones");
        String estado = rs.getString("estado");
        String cliente = rs.getString("codigo_cliente");
        String tipo = rs.getString("tipo");

        if ("Retrato".equals(tipo)){

            return new Retrato(
                    codigo,
                    descripcion,
                    sesiones,
                    estado,
                    cliente,
                    rs.getInt("Personas"),
                    rs.getString("fondo")
            );
        }

        if ("Producto".equals(tipo)) {
            return new Producto(
                    codigo,
                    descripcion,
                    sesiones,
                    estado,
                    cliente,
                    rs.getString("escala"),
                    rs.getString("edicion")
            );
        }

        throw new SQLException(
                "Tipo de reserva desconocido: "+ tipo
        );
    }

    @Override
    public ReservaFoto buscarPorCodigo(String codigo) throws SQLException {

        String sql = """
        SELECT * FROM reserva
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
    public List<ReservaFoto> listar() throws SQLException {

        List<ReservaFoto> reservas = new ArrayList<>();

        String sql = """
            SELECT * FROM reserva
            ORDER BY codigo
            """;

        try (Connection con = ConexionMySQL.abrir();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                reservas.add(mapear(rs));
            }
        }

        return reservas;
    }

    @Override
    public boolean actualizar(ReservaFoto reserva) throws SQLException {

        String sql = """
            UPDATE reserva SET
                descripcion = ?,
                cant_sesiones = ?,
                estado = ?,
                codigo_cliente = ?,
                tipo = ?,
                personas = ?,
                fondo = ?,
                escala = ?,
                edicion = ?
            WHERE codigo = ?
            """;

        try (Connection con = ConexionMySQL.abrir();
             PreparedStatement ps = con.prepareStatement(sql)) {

            cargarParametros(ps, reserva);

            return ps.executeUpdate() == 1;
        }
    }

    @Override
    public boolean eliminar(String codigo) throws SQLException {

        String sql = """
            DELETE FROM reserva
            WHERE codigo = ?
            """;

        try (Connection con = ConexionMySQL.abrir();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, codigo);

            return ps.executeUpdate() == 1;
        }
    }

    @Override
    public int contarPorCliente(String codigoCliente) throws SQLException {

        String sql = """
            SELECT COUNT(*)
            FROM reserva
            WHERE codigo_cliente = ?
            """;

        try (Connection con = ConexionMySQL.abrir();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, codigoCliente);

            try (ResultSet rs = ps.executeQuery()) {

                rs.next();

                return rs.getInt(1);
            }
        }
    }

    @Override
    public boolean insertar(ReservaFoto reserva) throws SQLException{
        String sql = """
                INSERT INTO reserva(
                descripcion, cant_sesiones, estado,
                codigo_cliente, tipo, personas,
                fondo, escala, edicion, codigo
                )
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try(Connection con = ConexionMySQL.abrir();
            PreparedStatement ps = con.prepareStatement(sql)){

            cargarParametros(ps, reserva);

            return ps.executeUpdate() == 1;
        }
    }




}
