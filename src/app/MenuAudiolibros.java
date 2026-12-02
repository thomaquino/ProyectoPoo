//@author Jack Thom Cama Aquino

package app;

import java.util.Scanner;
import dao.AudioLibroDAO;
import java.util.List;
import java.util.Scanner;
import modelo.AudioLibro;

public class MenuAudiolibros {
    
    private static final AudioLibroDAO audioDAO = new AudioLibroDAO();
    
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
        
        String titulo = Consola.leerTexto(sc, "Título: ");
        String autor = Consola.leerTexto(sc,"Autor: ");
        String categoria = Consola.leerTexto(sc,"Categoría: ");
        String isbn =Consola.leerTexto(sc,"ISBN: ");
        int anio =Consola.leerEnteroPositivo(sc,"Año de publicación: ");
        int duracion =Consola.leerEnteroPositivo(sc,"Duración (minutos): ");
        String narrador =Consola.leerTexto(sc,"Narrador: ");
        String formato = Consola.leerTexto(sc,"Formato de audio: ");
        
        AudioLibro audio =
            new AudioLibro(0,titulo,autor,categoria,isbn,anio,
                    true,duracion,narrador,formato);
        
        if(audioDAO.registrar(audio)){

        System.out.println("Audiolibro registrado correctamente.");

        }else{

        System.out.println("No se pudo registrar el audiolibro.");
        
        }      
    }    

    private static void buscarAudiolibro(Scanner sc) {

        int id =Consola.leerEnteroPositivo(sc,"ID del audiolibro: ");

        AudioLibro audio =audioDAO.buscar(id);

        if(audio != null){

            System.out.println("===== AUDIOLIBRO ENCONTRADO =====");

            System.out.println(audio);

        }else{

            System.out.println("Audiolibro no encontrado.");

        }
    }

    private static void listarAudiolibros() {

        List<AudioLibro> audiolibros =audioDAO.listar();

        System.out.println("===== LISTA DE AUDIOLIBROS =====");

        if(audiolibros.isEmpty()){

            System.out.println("No existen audiolibros registrados.");
            return;
        }
        audiolibros.forEach(System.out::println);
    }

    private static void actualizarAudiolibro(Scanner sc) {

        int id = Consola.leerEnteroPositivo(sc,"ID del audiolibro: ");

        AudioLibro audio = audioDAO.buscar(id);

        if(audio == null){

            System.out.println("Audiolibro no encontrado.");
            return;
        }

        System.out.println(audio);

        String titulo = Consola.leerTexto(sc,"Nuevo título: ");
        String autor = Consola.leerTexto(sc,"Nuevo autor: ");
        String categoria = Consola.leerTexto(sc,"Nueva categoría: ");
        String isbn = Consola.leerTexto(sc,"Nuevo ISBN: ");
        int anio = Consola.leerEnteroPositivo(sc,"Nuevo año: ");
        int duracion = Consola.leerEnteroPositivo(sc,"Nueva duración: ");
        String narrador = Consola.leerTexto(sc,"Nuevo narrador: ");
        String formato = Consola.leerTexto(sc,"Nuevo formato: ");

        AudioLibro actualizado = new AudioLibro(id,titulo,autor,categoria,isbn,
                anio,true,duracion,narrador,formato);

        if(audioDAO.actualizar(actualizado)){

            System.out.println("Audiolibro actualizado.");

        }else{

            System.out.println("No se pudo actualizar.");

        }

    }

    private static void eliminarAudiolibro(Scanner sc) {

        int id = Consola.leerEnteroPositivo(sc,"ID del audiolibro a eliminar: ");

        if(audioDAO.eliminar(id)){

            System.out.println("Audiolibro eliminado.");

        }else{

            System.out.println("No se pudo eliminar.");

        }

    }
    
}
