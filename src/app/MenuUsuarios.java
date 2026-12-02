//@author Jack Thom Cama Aquino

package app;

import dao.BibliotecarioDAO;
import dao.EstudianteDAO;
import dao.UsuarioDAO;
import java.util.Scanner;
import modelo.Bibliotecario;
import modelo.Estudiante;

public class MenuUsuarios {
    
    private static final UsuarioDAO usuarioDAO = new UsuarioDAO();
    private static final EstudianteDAO estudianteDAO = new EstudianteDAO();
    private static final BibliotecarioDAO bibliotecarioDAO = new BibliotecarioDAO();
    
    public static void mostrar(Scanner sc){
        
        int opcion;
        
        do{
            System.out.println("""

                            ===============================
                                   GESTIÓN USUARIOS
                            ===============================

                            1. Registrar Estudiante
                            2. Registrar Bibliotecario
                            3. Buscar Usuario
                            4. Listar Usuarios
                            5. Actualizar Usuario
                            6. Eliminar Usuario

                            0. Volver

                            """);
            
            opcion =Consola.leerEntero(sc, "Selecciones una opcion: ");
            
            switch(opcion){
                case 1 -> registrarEstudiante(sc);
                
                case 2 -> registrarBibliotecario(sc);
                
                case 3 -> buscarUsuario(sc);
                
                case 4 -> listarUsuarios();
                
                case 5 -> actualizarUsuario(sc);
                
                case 6 -> eliminarUsuario(sc);
                
                case 0 -> {}
                
                default -> System.out.println("\nOpción inválida.");
            }
        } while (opcion !=0);
    }
    
    private static void registrarEstudiante(Scanner sc){
        
        String nombre = Consola.leerTexto(sc, "Nombre: ");
        String correo = Consola.leerTexto(sc, "Correo: ");
        String carrera = Consola.leerTexto(sc, "Carrera: ");
        
        Estudiante estudiante = new Estudiante(0, nombre, correo, carrera);
        
        if(estudianteDAO.registrarEstudiante(estudiante)){
            
            System.out.println("Estudiante registrado correctamente.");
            
        }else {
            
            System.out.println("No se pudo registrar el estudiante.");
        }
    }
    
    private static void registrarBibliotecario(Scanner sc){
     
        String nombre = Consola.leerTexto(sc,"Nombre: ");
        String correo =Consola.leerTexto(sc,"Correo: ");
        String area =Consola.leerTexto(sc,"Área: ");

        Bibliotecario bibliotecario = new Bibliotecario(0,nombre,correo,area);

        if (bibliotecarioDAO.registrarBibliotecario(bibliotecario)) {

            System.out.println("Bibliotecario registrado correctamente.");
            
        } else {
            
            System.out.println("No se pudo registrar el bibliotecario.");
        }
    }
    
    private static void buscarUsuario(Scanner sc){
          
        int id = Consola.leerEnteroPositivo(sc, "Ingrese ID del usuario: ");
        
        String usuario = usuarioDAO.buscarUsuario(id);
        
        if (usuario !=null){
            
            System.out.println("\nUsuario encontrado: ");
            System.out.println(usuario);
            
        }else{
            
            System.out.println("\nusuario no encontrado. ");
        }
    }
    
    private static void listarUsuarios() {

        System.out.println("""
                
                          ===== LISTA DE USUARIOS =====
                
                           """);

        usuarioDAO.listarUsuarios().forEach(System.out::println);

    }
    
    private static void actualizarUsuario(Scanner sc) {

        int id =Consola.leerEnteroPositivo(sc,"ID del usuario: ");

        String nombre =Consola.leerTexto(sc,"Nuevo nombre: ");
        String correo =Consola.leerTexto(sc,"Nuevo correo: ");

        if (usuarioDAO.actualizarUsuario(id,nombre,correo)) {

            System.out.println("Usuario actualizado.");

        } else {

            System.out.println("No se pudo actualizar.");

        }
    }
    
    private static void eliminarUsuario(Scanner sc) {

        int id =Consola.leerEnteroPositivo(sc, "ID del usuario: ");

        if (usuarioDAO.eliminarUsuario(id)) {

            System.out.println("Usuario eliminado.");

        } else {

            System.out.println("No se pudo eliminar.");

        }
    }
        
}
