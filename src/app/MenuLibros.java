
package app;

import java.util.Scanner;

/**
 *
 * @author jtcaq
 */
public class MenuLibros {
    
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
        System.out.println("\n[Registrar Libro]");
    }
    
    private static void buscarLibro(Scanner sc){
        System.out.println("\n[Buscar Libro]");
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
