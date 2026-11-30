
package app;

import java.util.Scanner;
import dao.LibroFisicoDAO;
import modelo.LibroFisico;

/*
 *
 * @author jtcaq
 */
public class MenuLibros {
    
    private static final LibroFisicoDAO libroDAO = new LibroFisicoDAO();
    
    public static void mostrar(Scanner sc){
    
    
        int opcion;

        do {

            System.out.println("""

                                ===============================
                                    GESTIÓN LIBROS FÍSICOS
                                ===============================

                                1. Registrar Libro
                                2. Buscar Libro
                                3. Listar Libros
                                4. Actualizar Libro
                                5. Eliminar Libro

                                0. Volver

                                """);

            opcion = Consola.leerEntero(sc, "Seleccione una opción: ");

            switch(opcion){

                case 1 -> registrarLibro(sc);

                case 2 -> buscarLibro(sc);

                case 3 -> listarLibros();

                case 4 -> actualizarLibro(sc);

                case 5 -> eliminarLibro(sc);

                case 0 -> {}

                default ->
                    System.out.println(
                            "\nOpción inválida.");
            }

        } while(opcion != 0);

    }
    
    private static void registrarLibro(Scanner sc){
        
        String titulo =Consola.leerTexto(sc,"Título: ");
        String autor =Consola.leerTexto(sc,"Autor: ");
        String categoria =Consola.leerTexto(sc,"Categoría: ");
        String isbn =Consola.leerTexto(sc,"ISBN: ");
        int anio =Consola.leerEnteroPositivo(sc,"Año de publicación: ");
        int ejemplares = Consola.leerEnteroPositivo(sc,"Cantidad de ejemplares: ");
        String ubicacion =Consola.leerTexto(sc,"Ubicación del estante: ");
        
        LibroFisico libro = new LibroFisico(0,titulo,autor,categoria,isbn,anio,
                    true,ejemplares,ubicacion);

    if (libroDAO.registrar(libro)) {

        System.out.println("Libro registrado correctamente.");

    } else {

        System.out.println("No se pudo registrar el libro.");                       
    }
    
    }
    
    private static void buscarLibro(Scanner sc){
        int id = Consola.leerEnteroPositivo(sc,"ID del libro: ");
    }
    
    private static void listarLibros() {
        System.out.println("\n[Listar Libros]");
    }
    
    private static void actualizarLibro(Scanner sc) {
        System.out.println("\n[Actualizar Libro]");
    }
    
    private static void eliminarLibro(Scanner sc) {
        System.out.println("\n[Eliminar Libro]");
    }
}
