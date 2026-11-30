
import app.Consola;
import app.MenuAudiolibros;
import app.MenuLibros;
import app.MenuPrestamos;
import app.MenuUsuarios;
import java.util.Scanner;

/**
 *
 * @author jtcaq
 */
public class SistemaBiblioteca {
    public static void main(String[] args){
        
       Scanner sc = new Scanner(System.in);
       
       int opcion;
       
       do{
           System.out.println("""
                                ===== SISTEMA DE BIBLIOTECA =====

                                1. Gestionar Usuarios
                                2. Gestionar Libros Fisicos
                                3. Gestionar Audiolibros
                                4. Gestionar Prestamos
                                5. Reportes

                                0. Salir

                                """);
           
           opcion = Consola.leerEntero(sc, "Selecciones una opcion: ");
           
           switch (opcion){
               
               case 1 -> MenuUsuarios.mostrar(sc);
               case 2 -> MenuLibros.mostrar(sc);
               case 3 -> MenuAudiolibros.mostrar(sc);
               case 4 -> MenuPrestamos.mostrar(sc);
               case 5 -> MenuReportes.mostrar(sc);
               case 0 -> System.out.println("\nPrograma finalizado");
               
               default -> System.out.println("\nOpcion invalida");
           }

       } while (opcion !=0);
       
       sc.close();
    
    }
    
    
}
