//@author Jack Thom Cama Aquino

package app;

import java.util.Scanner;
import dao.LibroFisicoDAO;
import java.util.List;
import modelo.LibroFisico;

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
        
        int id =Consola.leerEnteroPositivo(sc,"ID del libro: ");
        
        LibroFisico libro = libroDAO.buscar(id);
        
        if (libro != null) {

        System.out.println("===== LIBRO ENCONTRADO =====");

        System.out.println(libro);

    } else {

        System.out.println("Libro no encontrado.");
    }
           
    }
    
    private static void listarLibros() {
        
        List<LibroFisico> libros = libroDAO.listar();
        
        System.out.println("===== LISTA DE LIBROS =====");
        
        if(libros.isEmpty()){

        System.out.println("No existen libros registrados.");

        return;
    }
        libros.forEach(System.out::println);
    }
    
    private static void actualizarLibro(Scanner sc) {
        
        int id =Consola.leerEnteroPositivo(sc,"ID del libro: ");

        LibroFisico libro = libroDAO.buscar(id);
        
        if(libro == null){
            System.out.println("Libro no encontrado.");
            return;
        }  
        System.out.println("Libro encontrado: ");
        
        System.out.println(libro);
        
        String titulo = Consola.leerTexto(sc,"Nuevo título: ");
        String autor = Consola.leerTexto(sc,"Nuevo autor: ");
        String categoria = Consola.leerTexto(sc,"Nueva categoría: ");
        String isbn = Consola.leerTexto(sc,"Nuevo ISBN: ");
        int anio = Consola.leerEnteroPositivo(sc,"Nuevo año: ");
        int ejemplares = Consola.leerEnteroPositivo(sc,"Nueva cantidad: ");
        String ubicacion =Consola.leerTexto(sc,"Nueva ubicación: ");
        
        LibroFisico libroActualizado = new LibroFisico(
                    id,titulo,autor,categoria,isbn,
                    anio,true,ejemplares,ubicacion);
        
        if(libroDAO.actualizar(libroActualizado)){

        System.out.println("Libro actualizado");

        }else{

        System.out.println(" No se pudo actualizar."               );

    }

        
    }
    
    private static void eliminarLibro(Scanner sc) {
        
        int id = Consola.leerEnteroPositivo(sc,"ID del libro a eliminar: ");
        
        if(libroDAO.eliminar(id)){

        System.out.println("Libro eliminado.");

    }else{

        System.out.println("No se pudo eliminar.");
    }
    }
}
