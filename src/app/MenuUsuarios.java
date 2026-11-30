
package app;

import dao.BibliotecarioDAO;
import dao.EstudianteDAO;
import java.util.Scanner;
import modelo.Bibliotecario;
import modelo.Estudiante;

/**
 *
 * @author jtcaq
 */
public class MenuUsuarios {
    
    
    public static void mostrar(Scanner sc){
        
        int opcion;
        
        do{
            System.out.println("""

                            ===============================
                                   GESTIÓN USUARIOS
                            ===============================

                            1. Registrar Estudiante
                            2. Registrar Bibliotecario

                            0. Volver

                            """);
            
            opcion =Consola.leerEntero(sc, "Selecciones una opcion: ");
            
            switch(opcion){
                case 1 -> registrarEstudiante(sc);
                case 2 -> registrarBibliotecario(sc);
                case 0 -> {}
                
                default -> System.out.println("\nOpción inválida.");
            }
        } while (opcion !=0);
    }
    
    private static void registrarEstudiante(Scanner sc){
        
        EstudianteDAO dao = new EstudianteDAO();
        String nombre = Consola.leerTexto(sc, "Nombre: ");
        String correo = Consola.leerTexto(sc, "Correo: ");
        String carrera = Consola.leerTexto(sc, "Carrera: ");
        
        Estudiante estudiante = new Estudiante(0, nombre, correo, carrera);
        
        if(dao.registrarEstudiante(estudiante)){
            System.out.println("""
                               
                               Estudiante registrado correctamente.
                               
                               """);
        }else {
            System.out.println("""
                
                               No se pudo registrar el estudiante.
                
                                """);
        }
    }
    
    private static void registrarBibliotecario(Scanner sc){

        BibliotecarioDAO dao = new BibliotecarioDAO();
        
        String nombre = Consola.leerTexto(sc,"Nombre: ");
        String correo =Consola.leerTexto(sc,"Correo: ");
        String area =Consola.leerTexto(sc,"Área: ");

        Bibliotecario bibliotecario = new Bibliotecario(0,nombre,correo,area);

        if (dao.registrarBibliotecario(bibliotecario)) {

            System.out.println("""

                               Bibliotecario registrado correctamente.

                               """);
        } else {
            System.out.println("""

                               No se pudo registrar el bibliotecario.

                               """);
        }
    }
    
    
    
    
}
