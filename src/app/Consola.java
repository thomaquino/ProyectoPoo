//@author Jack Thom Cama Aquino

package app;

import java.util.Scanner;

public class Consola {
    
    public static int leerEntero(Scanner sc, String mensaje){
        
        while(true){
            System.out.println(mensaje);
            
            try{
                int numero = Integer.parseInt(sc.nextLine());
                
                if(numero<0){
                    System.out.println("Error: No se permiten numeros negativos.");
                    continue;
                }
                return numero;
                
            } catch (NumberFormatException e) {
                
                System.out.println("Error: Ingrese un numero valido.");
            }
        }
    }
    
    public static int leerEnteroPositivo(Scanner sc, String mensaje){
        
        while(true){
            int numero = leerEntero(sc, mensaje);
            
            if (numero>0){
                return numero;
            }
            System.out.println("Debe ingresar un valor mayor que cero.");
        }
    }
    
    public static String leerTexto(Scanner sc, String mensaje){
        
        while(true){
            System.out.println(mensaje);
            
            String texto = sc.nextLine().trim();
            
            if(!texto.isBlank()){
                return texto;
            }
            System.out.println("El texto no puede estar vacio.");
        }
    }
    
}
