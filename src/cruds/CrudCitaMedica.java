/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cruds;

import conexion.conexion;
import pojo.CitaMedica;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.sql.*;

/**
 *
 * @author maceh
 */
public class CrudCitaMedica {
  
public void guardar(CitaMedica c) {
    try {
        Connection con = conexion.getConexion();
        String sql = "INSERT INTO cita_medica_53 (ESTADO_53, NOMBRE_53, DIRECCION_53, PUESTO_53) VALUES (?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setBoolean(1, c.isESTADO_53());
        ps.setString(2, c.getNOMBRE_53());
        ps.setString(3, c.getDIRECCION_53());
        ps.setString(4, c.getPUESTO_53());

        ps.executeUpdate();

    } catch (SQLException e) {
        System.out.println(e);
    }
    }
public void modificar(CitaMedica c) {
    try {
        Connection con = conexion.getConexion();
        String sql = "UPDATE cita_medica_53 SET ESTADO_53=?, NOMBRE_53=?, DIRECCION_53=?, PUESTO_53=? WHERE ID_CITA_MEDICA_53=?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setBoolean(1, c.isESTADO_53());
        ps.setString(2, c.getNOMBRE_53());
        ps.setString(3, c.getDIRECCION_53());
        ps.setString(4, c.getPUESTO_53());
        ps.setInt(5, c.getID_CITA_MEDICA_53());

        ps.executeUpdate();

    } catch (SQLException e) {
        System.out.println(e);
    }
    }
public void anular(int id) {
    try {
        Connection con = conexion.getConexion();
        String sql = "UPDATE cita_medica_53 SET ESTADO_53=0 WHERE ID_CITA_MEDICA_53=?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);
        ps.executeUpdate();

    } catch (SQLException e) {
        System.out.println(e);
    }
    }
public void eliminar(int id) {
    try {
        Connection con = conexion.getConexion();
        String sql = "DELETE FROM cita_medica_53 WHERE ID_CITA_MEDICA_53=?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);
        ps.executeUpdate();

    } catch (SQLException e) {
        System.out.println(e);
    }
    }
public ArrayList<CitaMedica> mostrar() {
    ArrayList<CitaMedica> lista = new ArrayList<>();

    try {
        Connection con = conexion.getConexion();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM cita_medica_53");

        while (rs.next()) {
            CitaMedica c = new CitaMedica();

            c.setID_CITA_MEDICA_53(rs.getInt("ID_CITA_MEDICA_53"));
            c.setESTADO_53(rs.getBoolean("ESTADO_53"));
            c.setNOMBRE_53(rs.getString("NOMBRE_53"));
            c.setDIRECCION_53(rs.getString("DIRECCION_53"));
            c.setPUESTO_53(rs.getString("PUESTO_53"));

            lista.add(c);
        }

    } catch (SQLException e) {
        System.out.println(e);
    }

    return lista;
}    
}     
