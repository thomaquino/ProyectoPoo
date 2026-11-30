package app;

import java.util.Scanner;

/**
 *
 * @author jtcaq
 */
public class Consola {
    
    public static int leerEntero(Scanner sc, String mensaje){
        while(true){
            System.out.println(mensaje);
            try{
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Error: Ingrese un numero valido.");
            }
        }
    }
    
}
