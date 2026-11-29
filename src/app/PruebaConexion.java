/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;
import conexion.ConexionBD;
import dao.BibliotecarioDAO;
import java.sql.Connection;
import dao.EstudianteDAO;
import dao.LibroFisicoDAO;
import modelo.Bibliotecario;
import modelo.Estudiante;
import modelo.LibroFisico;

/**
 *
 * @author jtcaq
 */
public class PruebaConexion {
    public static void main(String[] args){
        
        try {
            Connection conexion = ConexionBD.conectar();
            System.out.println("Conexion exitosa");
        } catch(Exception e){
            System.out.println("error: "+e.getMessage());
        }
    
   
    LibroFisicoDAO dao = new LibroFisicoDAO();

    LibroFisico libro = new LibroFisico(
                0,
                "Clean Code",
                "Robert Martin",
                "Programación",
                "9780132350884",
                2008,
                true,
                5,
                "A-12"
        );

    dao.registrarLibroFisico(libro);
    
    
    }
    
    
}
