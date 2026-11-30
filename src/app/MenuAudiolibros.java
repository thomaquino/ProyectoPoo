
package app;

import java.util.Scanner;

/**
 *
 * @author jtcaq
 */
public class MenuAudiolibros {
    
    public static void mostrar(Scanner sc){

        int opcion;

        do {

            System.out.println("""

                            ===============================
                                GESTIÓN AUDIOLIBROS
                            ===============================

                            1. Registrar Audiolibro
                            2. Buscar Audiolibro
                            3. Listar Audiolibros
                            4. Actualizar Audiolibro
                            5. Eliminar Audiolibro

                            0. Volver

                            """);

            opcion = Consola.leerEntero(sc,"Seleccione una opción: ");

            switch(opcion){

                case 1 -> registrarAudiolibro(sc);

                case 2 -> buscarAudiolibro(sc);

                case 3 -> listarAudiolibros();
                
                case 4 -> actualizarAudiolibro(sc);

                case 5 -> eliminarAudiolibro(sc);

                case 0 -> {}

                default ->
                    System.out.println(
                            "\nOpción inválida.");
            }

        } while(opcion != 0);
    }
    
    private static void registrarAudiolibro(Scanner sc) {
        System.out.println("\n[Registrar Audiolibro]");
    }

    private static void buscarAudiolibro(Scanner sc) {
        System.out.println("\n[Buscar Audiolibro]");
    }

    private static void listarAudiolibros() {
        System.out.println("\n[Listar Audiolibros]");
    }

    private static void actualizarAudiolibro(Scanner sc) {
        System.out.println("\n[Actualizar Audiolibro]");
    }

    private static void eliminarAudiolibro(Scanner sc) {
        System.out.println("\n[Eliminar Audiolibro]");
    }
    
}
