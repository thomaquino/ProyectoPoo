/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import conexion.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import modelo.LibroFisico;

/**
 *
 * @author jtcaq
 */
public class LibroFisicoDAO {
    
    public boolean registrarLibroFisico(LibroFisico libro){
        
        String sqlMaterial = "INSERT INTO material "+"(titulo, autor, tipo_material, isbn, "
        + "categoria, anio_publicacion, disponible) "+"VALUES (?, ?, ?, ?, ?, ?, ?)";
        String sqlLibro = "INSERT INTO libro_fisico " + "(material_id_material, stock, ubicacion) "
        + "VALUES (?, ?, ?)";

    try (Connection con = ConexionBD.conectar()) {

        con.setAutoCommit(false);

        int idMaterial;

        try (PreparedStatement psMaterial =con.prepareStatement(sqlMaterial,Statement.RETURN_GENERATED_KEYS)){

            psMaterial.setString(1,libro.getTitulo());
            psMaterial.setString(2,libro.getAutor());
            psMaterial.setString(3,libro.getTipoMaterial());
            psMaterial.setString(4,libro.getIsbn());
            psMaterial.setString(5,libro.getCategoria());
            psMaterial.setInt(6,libro.getAnioPublicacion());
            psMaterial.setBoolean(7,libro.isDisponible());

            psMaterial.executeUpdate();

            ResultSet rs = psMaterial.getGeneratedKeys();

            if (rs.next()) {
                idMaterial = rs.getInt(1);

            } else {

                throw new SQLException("No se pudo obtener el ID del material.");
            }

        } try (PreparedStatement psLibro = con.prepareStatement(sqlLibro)) {

            psLibro.setInt(1,idMaterial);
            psLibro.setInt(2,libro.getCantidadEjemplares());
            psLibro.setString(3,libro.getUbicacionEstante());
            psLibro.executeUpdate();

        }
        con.commit();
        return true;

    } catch (SQLException e) {

        System.out.println("Error al registrar libro físico: "+ e.getMessage());

        return false;
    }   
    }
    
    public LibroFisico buscarLibroFisico(int id) {

    String sql =
            "SELECT * " +
            "FROM material m " +
            "INNER JOIN libro_fisico l " +
            "ON m.id_material = l.material_id_material " +
            "WHERE m.id_material = ?";

    try (
            Connection con = ConexionBD.conectar();
            PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            return new LibroFisico(
                    rs.getInt("id_material"),
                    rs.getString("titulo"),
                    rs.getString("autor"),
                    rs.getString("categoria"),
                    rs.getString("isbn"),
                    rs.getInt("anio_publicacion"),
                    rs.getBoolean("disponible"),
                    rs.getInt("stock"),
                    rs.getString("ubicacion")
            );
        }

    } catch (SQLException e) {

        System.out.println("Error al buscar libro: "+ e.getMessage());
    }

    return null;
  }
    
}
