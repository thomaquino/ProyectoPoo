
import app.Consola;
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
                                2. Gestionar Libros Físicos
                                3. Gestionar Audiolibros
                                4. Gestionar Préstamos
                                5. Reportes

                                0. Salir

                                """);
           
           System.out.println("Selecciones una opcion: ");
           opcion = Consola.leerEntero(sc, "Selecciones una opcion: ");

       }
    
    }
    
    
}
