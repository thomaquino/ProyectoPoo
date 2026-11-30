
package app;

import java.util.Scanner;

/**
 *
 * @author jtcaq
 */
public class MenuPrestamos {
    
    public static void mostrar(Scanner sc){

        int opcion;

        do {

            System.out.println("""

                            ===============================
                                 GESTIÓN PRÉSTAMOS
                            ===============================

                            1. Registrar Préstamo
                            2. Registrar Devolución
                            3. Buscar Préstamo
                            4. Listar Préstamos
                            5. Eliminar Préstamo

                            0. Volver

                            """);

            opcion = Consola.leerEntero(sc,"Seleccione una opción: ");

            switch(opcion){

                case 1 -> registrarPrestamo(sc);

                case 2 -> registrarDevolucion(sc);

                case 3 -> buscarPrestamo(sc);

                case 4 -> listarPrestamos();

                case 5 -> eliminarPrestamo(sc);
                
                case 0 -> {}

                default ->
                    System.out.println("\nOpción inválida.");
            }

        } while(opcion != 0);
    }
    
    private static void registrarPrestamo(Scanner sc) {
        System.out.println("\n[Registrar Préstamo]");
    }

    private static void registrarDevolucion(Scanner sc) {
        System.out.println("\n[Registrar Devolución]");
    }

    private static void buscarPrestamo(Scanner sc) {
        System.out.println("\n[Buscar Préstamo]");
    }

    private static void listarPrestamos() {
        System.out.println("\n[Listar Préstamos]");
    }

    private static void eliminarPrestamo(Scanner sc) {
        System.out.println("\n[Eliminar Préstamo]");
    }
        
}
