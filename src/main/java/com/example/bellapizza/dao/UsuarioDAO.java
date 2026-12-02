package com.example.bellapizza.dao;

import com.example.bellapizza.entities.UsuarioEntity;
import com.example.bellapizza.util.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDAO {

    private final ConexionBD conexionBD;

    public UsuarioDAO(ConexionBD conexionBD) {
        this.conexionBD = conexionBD;
    }

    public boolean existeUsuario(UsuarioEntity ue) throws SQLException {

        boolean existe = false;

        String sql = "select usuario, password from tUsuarios where usuario = ? and password = ?";

        Connection con = conexionBD.abrirConexion();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, ue.getUsuario());
        ps.setString(2, ue.getContrasenha());

        ResultSet rs = ps.executeQuery();

        ps.close();

        return rs.next();
    }


    public boolean esPropietario(UsuarioEntity ue) throws SQLException {

        String sql = "select tipo from tUsuarios";

        Connection con = conexionBD.abrirConexion();

        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        ps.close();

        // Devuelve true si el usuario es propietario
        return rs.getString(1).equalsIgnoreCase("propietario");
    }
}
