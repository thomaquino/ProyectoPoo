
package app;

import java.util.Scanner;
import dao.LibroFisicoDAO;
import dao.PrestamoDAO;
import java.util.List;
import java.util.Scanner;
import modelo.LibroFisico;
import modelo.Prestamo;
import servicio.BibliotecaService;

/**
 *
 * @author jtcaq
 */
public class MenuReportes {
    
    private static final BibliotecaService servicio = new BibliotecaService();

    private static final LibroFisicoDAO libroDAO = new LibroFisicoDAO();

    private static final PrestamoDAO prestamoDAO = new PrestamoDAO();
    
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
     
    private static void contarLibrosDisponibles() {

        List<LibroFisico> libros = libroDAO.listar();

        long cantidad = servicio.contarLibrosDisponibles(libros);

        System.out.println("\nLibros disponibles: "+ cantidad);

    }

    private static void contarPrestamosActivos() {

        List<Prestamo> prestamos = prestamoDAO.listar();

        long cantidad = servicio.contarPrestamosActivos(prestamos);

        System.out.println("\nPrestamos activos: "+ cantidad);

    }

    private static void mostrarLibrosDisponibles() {

        List<LibroFisico> libros = libroDAO.listar();

        List<LibroFisico> disponibles = servicio.obtenerLibrosDisponibles(libros);

        System.out.println("===== LIBROS DISPONIBLES =====");

        if(disponibles.isEmpty()){

            System.out.println("No existen libros disponibles.");

            return;
        }

        disponibles.forEach(System.out::println);
    }

    private static void ordenarLibrosPorTitulo() {

        List<LibroFisico> libros = libroDAO.listar();

        List<LibroFisico> ordenados = servicio.ordenarPorTitulo(libros);

        System.out.println("===== LIBROS ORDENADOS =====");

        ordenados.forEach(System.out::println);
    }
    
}
