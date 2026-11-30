
package app;

import java.util.Scanner;

/**
 *
 * @author jtcaq
 */
public class MenuReportes {
    
     public static void mostrar(Scanner sc){

        int opcion;

        do {

            System.out.println("""

                            ===============================
                                      REPORTES
                            ===============================

                            1. Contar Libros Disponibles
                            2. Contar Préstamos Activos
                            3. Mostrar Libros Disponibles
                            4. Ordenar Libros por Título

                            0. Volver

                            """);

            opcion = Consola.leerEntero(sc,"Seleccione una opción: ");

            switch(opcion){

                case 1 -> contarLibrosDisponibles();

                case 2 -> contarPrestamosActivos();

                case 3 -> mostrarLibrosDisponibles();

                case 4 -> ordenarLibrosPorTitulo();

                case 0 -> {}

                default ->
                    System.out.println(
                            "\nOpción inválida.");
            }

        } while(opcion != 0);

    }
     
     private static void contarLibrosDisponibles(){
        System.out.println("\n[Contar Libros Disponibles]");
    }

    private static void contarPrestamosActivos(){
        System.out.println("\n[Contar Préstamos Activos]");
    }

    private static void mostrarLibrosDisponibles(){
        System.out.println("\n[Mostrar Libros Disponibles]");
    }

    private static void ordenarLibrosPorTitulo(){
        System.out.println("\n[Ordenar Libros por Título]");
    }
    
}
