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
import java.util.ArrayList;
import java.util.List;
import modelo.AudioLibro;

/**
 *
 * @author jtcaq
 */
public class AudioLibroDAO implements CrudDAO<AudioLibro> {
    
    @Override
    public boolean registrar(AudioLibro audioLibro) {

    String sqlMaterial =
            "INSERT INTO material (titulo, autor, tipo_material, isbn, "
            + "categoria, anio_publicacion, disponible) VALUES (?, ?, ?, ?, ?, ?, ?)";

    String sqlAudio ="INSERT INTO audiolibro (material_id_material, duracion_minutos, "
            + "narrador, formato_audio) VALUES (?, ?, ?, ?)";

    try (Connection con = ConexionBD.conectar()) {

        con.setAutoCommit(false);

        int idMaterial;

        try (PreparedStatement psMaterial =con.prepareStatement
            (sqlMaterial,Statement.RETURN_GENERATED_KEYS)) {

            psMaterial.setString(1, audioLibro.getTitulo());
            psMaterial.setString(2,audioLibro.getAutor());
            psMaterial.setString(3,audioLibro.getTipoMaterial());
            psMaterial.setString(4,audioLibro.getIsbn());
            psMaterial.setString(5,audioLibro.getCategoria());
            psMaterial.setInt(6,audioLibro.getAnioPublicacion());
            psMaterial.setBoolean(7,audioLibro.isDisponible());
            psMaterial.executeUpdate();

            ResultSet rs = psMaterial.getGeneratedKeys();

            if (rs.next()) {

                idMaterial = rs.getInt(1);

            } else {

                throw new SQLException("No se pudo obtener el ID generado");
            }
        }try (PreparedStatement psAudio =con.prepareStatement(sqlAudio)) {

            psAudio.setInt(1,idMaterial);
            psAudio.setInt(2,audioLibro.getDuracionMinutos());
            psAudio.setString(3,audioLibro.getNarrador());
            psAudio.setString(4,audioLibro.getFormatoAudio());

            psAudio.executeUpdate();

        }

        con.commit();

        return true;

    } catch (SQLException e) {

        System.out.println("Error al registrar audiolibro: "+ e.getMessage());

        return false;
    }
  
    }
    
    @Override
    public AudioLibro buscar(int id) {

    String sql ="SELECT *FROM material m "
            + "INNER JOIN audiolibro a "
            + "ON m.id_material = a.material_id_material "
            + "WHERE m.id_material = ?";

    try (Connection con = ConexionBD.conectar();
        PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            return new AudioLibro(
                    rs.getInt("id_material"),
                    rs.getString("titulo"),
                    rs.getString("autor"),
                    rs.getString("categoria"),
                    rs.getString("isbn"),
                    rs.getInt("anio_publicacion"),
                    rs.getBoolean("disponible"),
                    rs.getInt("duracion_minutos"),
                    rs.getString("narrador"),
                    rs.getString("formato_audio")
            );
        }
    } catch (SQLException e) {

        System.out.println("Error al buscar audiolibro: "+ e.getMessage());
    }
    return null;
    }
    
    @Override
    public List<AudioLibro> listar() {

    List<AudioLibro> audiolibros = new ArrayList<>();

    String sql = "SELECT * FROM material m "
            + "INNER JOIN audiolibro a "
            + "ON m.id_material = a.material_id_material";

    try (Connection con = ConexionBD.conectar();
        PreparedStatement ps =con.prepareStatement(sql);
            
        ResultSet rs =ps.executeQuery()) {

        while (rs.next()) {

            AudioLibro audio = new AudioLibro(
                                rs.getInt("id_material"),
                                rs.getString("titulo"),
                                rs.getString("autor"),
                                rs.getString("categoria"),
                                rs.getString("isbn"),
                                rs.getInt("anio_publicacion"),
                                rs.getBoolean("disponible"),
                                rs.getInt("duracion_minutos"),
                                rs.getString("narrador"),
                                rs.getString("formato_audio")
                        );

            audiolibros.add(audio);
        }

    } catch (SQLException e) {

        System.out.println("Error al listar audiolibros: "+ e.getMessage());
    }
    return audiolibros;
    }
    
    @Override
    public boolean actualizar(AudioLibro audioLibro) {

    String sqlMaterial ="UPDATE material "
                        + "SET titulo = ?, "
                        + "autor = ?, "
                        + "tipo_material = ?, "
                        + "isbn = ?, "
                        + "categoria = ?, "
                        + "anio_publicacion = ?, "
                        + "disponible = ? "
                        + "WHERE id_material = ?";

    String sqlAudio = "UPDATE audiolibro "
                    + "SET duracion_minutos = ?, "
                    + "narrador = ?, "
                    + "formato_audio = ? "
                    + "WHERE material_id_material = ?";

    try (Connection con = ConexionBD.conectar()) {

        con.setAutoCommit(false);

        try (PreparedStatement psMaterial =con.prepareStatement(sqlMaterial)) {

            psMaterial.setString(1,audioLibro.getTitulo());
            psMaterial.setString(2,audioLibro.getAutor());
            psMaterial.setString(3,audioLibro.getTipoMaterial());
            psMaterial.setString(4,audioLibro.getIsbn());
            psMaterial.setString(5,audioLibro.getCategoria());
            psMaterial.setInt(6,audioLibro.getAnioPublicacion());
            psMaterial.setBoolean(7,audioLibro.isDisponible());
            psMaterial.setInt(8,audioLibro.getId());
            psMaterial.executeUpdate();

        }try (PreparedStatement psAudio =con.prepareStatement(sqlAudio)) {

            psAudio.setInt(1, audioLibro.getDuracionMinutos());
            psAudio.setString(2,audioLibro.getNarrador());
            psAudio.setString(3,audioLibro.getFormatoAudio());
            psAudio.setInt(4,audioLibro.getId());

            psAudio.executeUpdate();

        }

        con.commit();

        return true;

    } catch (SQLException e) {

        System.out.println("Error al actualizar audiolibro: "+ e.getMessage());

        return false;
    }
    }
    
    @Override
    public boolean eliminar(int id) {

    String sqlAudio = "DELETE FROM audiolibro WHERE material_id_material = ?";

    String sqlMaterial = "DELETE FROM material WHERE id_material = ?";

    try (Connection con = ConexionBD.conectar()) {

        con.setAutoCommit(false);

        try (PreparedStatement psAudio =con.prepareStatement(sqlAudio)){

            psAudio.setInt(1, id);
            psAudio.executeUpdate();

        }try (PreparedStatement psMaterial =con.prepareStatement(sqlMaterial)) {

            psMaterial.setInt(1, id);
            psMaterial.executeUpdate();

        }

        con.commit();

        return true;

    } catch (SQLException e) {

        System.out.println("Error al eliminar audiolibro: "+ e.getMessage());

        return false;

    }
    }
}
