//@author Jack Thom Cama Aquino

package app;

import java.util.Scanner;

import dao.LibroFisicoDAO;
import dao.PrestamoDAO;
import dao.UsuarioDAO;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;
import modelo.LibroFisico;
import modelo.Prestamo;
import modelo.Usuario;

public class MenuPrestamos {
    
    private static final PrestamoDAO prestamoDAO = new PrestamoDAO();

    private static final UsuarioDAO usuarioDAO = new UsuarioDAO();

    private static final LibroFisicoDAO libroDAO = new LibroFisicoDAO();
    
    public static void mostrar(Scanner sc){

        int opcion;

        do {

            System.out.println("""

                            ===============================
                                 GESTIÓN PRESTAMOS
                            ===============================

                            1. Registrar Prestamo
                            2. Registrar Devolucion
                            3. Buscar Prestamo
                            4. Listar Prestamos
                            5. Eliminar Prestamo

                            0. Volver

                            """);

            opcion = Consola.leerEntero(sc,"Seleccione una opcion: ");

            switch(opcion){

                case 1 -> registrarPrestamo(sc);

                case 2 -> registrarDevolucion(sc);

                case 3 -> buscarPrestamo(sc);

                case 4 -> listarPrestamos();

                case 5 -> eliminarPrestamo(sc);
                
                case 0 -> {}

                default ->
                    System.out.println("\nOpcion inválida.");
            }

        } while(opcion != 0);
    }
    
    private static void registrarPrestamo(Scanner sc) {

        int idUsuario = Consola.leerEnteroPositivo(sc,"ID del usuario: ");

        Usuario usuario = usuarioDAO.obtenerUsuario(idUsuario);

        if (usuario == null) {

            System.out.println("Usuario no encontrado.");

            return;
        }

        int idLibro = Consola.leerEnteroPositivo(sc,"ID del libro: ");

        LibroFisico libro = libroDAO.buscar(idLibro);

        if (libro == null) {

            System.out.println("Libro no encontrado.");

            return;
        }

        System.out.print("Días de prestamo: ");

        int diasPrestamo = Consola.leerEnteroPositivo( sc,"");

        LocalDate fechaPrestamo = LocalDate.now();

        LocalDate fechaDevolucion = fechaPrestamo.plusDays(diasPrestamo);

        Prestamo prestamo = new Prestamo(0,usuario,libro,fechaPrestamo,
                        fechaDevolucion,false);

        if (prestamoDAO.registrar(prestamo)) {

            System.out.println("Prestamo registrado correctamente.");

        } else {

            System.out.println("No se pudo registrar el prestamo.");

        }

    }

    private static void registrarDevolucion(Scanner sc) {

        int idPrestamo =Consola.leerEnteroPositivo(sc,"ID del prestamo: ");

        if (prestamoDAO.registrarDevolucion(idPrestamo)) {

            System.out.println("Devolucion registrada correctamente.");

        } else {

            System.out.println("No se pudo registrar la devolucion.");

        }
    }

    private static void buscarPrestamo(Scanner sc) {

        int id =Consola.leerEnteroPositivo(sc,"ID del prestamo: ");

        Prestamo prestamo = prestamoDAO.buscar(id);

        if (prestamo != null) {

            System.out.println("===== PRESTAMO ENCONTRADO =====");

            System.out.println(prestamo);

        } else {

            System.out.println("Prestamo no encontrado.");
        }

    }

    private static void listarPrestamos() {

        List<Prestamo> prestamos = prestamoDAO.listar();

        System.out.println("===== LISTA DE PRESTAMOS =====");

        if (prestamos.isEmpty()) {

            System.out.println("No existen prestamos registrados.");
            return;
        }

        prestamos.forEach(System.out::println);
    }

    private static void eliminarPrestamo(Scanner sc) {

        int id = Consola.leerEnteroPositivo(sc,"ID del prestamo a eliminar: ");

        if (prestamoDAO.eliminar(id)) {

            System.out.println("Prestamo eliminado.");

        } else {

            System.out.println("No se pudo eliminar el prestamo.");

        }

    }
        
}
