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
import modelo.Bibliotecario;

/**
 *
 * @author jtcaq
 */
public class BibliotecarioDAO {
    
    public boolean registrarBibliotecario(Bibliotecario bibliotecario){
        
        String sqlUsuario = "INSERT INTO usuario(nombre, correo) "+"VALUES (?, ?)";
        String sqlBibliotecario = "INSERT INTO bibliotecario(usuario_id_usuario, area) "
                + "VALUES (?, ?)";
        
        try (Connection con = ConexionBD.conectar()){
            con.setAutoCommit(false);
            
            int idUsuario;
            try(PreparedStatement psUsuario = con.prepareStatement(sqlUsuario, Statement.RETURN_GENERATED_KEYS)){
                psUsuario.setString(1, bibliotecario.getNombre());
                psUsuario.setString(2, bibliotecario.getCorreo());
                psUsuario.executeUpdate();
                ResultSet rs = psUsuario.getGeneratedKeys();
                if(rs.next()){
                    idUsuario = rs.getInt(1);
                }else{
                    throw new SQLException("No se pudo obtener el ID generado");
                }
            }try(PreparedStatement psBibliotecario = con.prepareStatement(sqlBibliotecario)){
                psBibliotecario.setInt(1, idUsuario);
                psBibliotecario.setString(2, bibliotecario.getArea());
                psBibliotecario.executeUpdate();
            }
            con.commit();
            return true;
        }catch (SQLException e){
            System.out.println("Error al registrar bibliotecario: "+e.getMessage());
            return false;
        }
    }
    
}
